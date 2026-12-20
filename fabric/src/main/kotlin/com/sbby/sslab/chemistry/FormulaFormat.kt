package com.sbby.sslab.chemistry

/**
 * Splits an ASCII chemical formula (e.g. "KMnO4", "H2SO4") into render
 * segments so that the numeric parts can be drawn as subscripts.
 *
 * Rules:
 *  - Digits (0-9) directly following an atom/group are subscripts.
 *  - A leading digit (coefficient, e.g. "2H2O" -> "2" + "H2O") is *not* a
 *    subscript.
 *  - Characters like '(' ')' '[' ']' '+' '·' '.' are rendered as-is.
 */
object FormulaFormat {

    data class Segment(val text: String, val subscript: Boolean)

    /** Convert the ASCII formula into sub/superscript segments. */
    fun segments(formula: String): List<Segment> {
        if (formula.isEmpty()) return emptyList()
        val out = ArrayList<Segment>()
        val cur = StringBuilder()
        var curSub = false
        var i = 0
        // A coefficient at the very start is normal text.
        while (i < formula.length && formula[i].isDigit()) {
            cur.append(formula[i]); i++
        }
        if (cur.isNotEmpty()) {
            out.add(Segment(cur.toString(), false)); cur.clear()
        }
        while (i < formula.length) {
            val c = formula[i]
            val sub = c in '0'..'9'
            if (sub != curSub && cur.isNotEmpty()) {
                out.add(Segment(cur.toString(), curSub)); cur.clear()
            }
            curSub = sub
            cur.append(c)
            i++
        }
        if (cur.isNotEmpty()) out.add(Segment(cur.toString(), curSub))
        return out
    }

    /** Plain-text version with Unicode subscripts (for logs / chat). */
    fun subscriptText(formula: String): String {
        val map = "0123456789".toCharArray()
        val sub = charArrayOf('₀','₁','₂','₃','₄','₅','₆','₇','₈','₉')
        val sb = StringBuilder()
        segments(formula).forEach { seg ->
            if (seg.subscript) {
                seg.text.forEach { ch ->
                    val idx = map.indexOf(ch)
                    sb.append(if (idx >= 0) sub[idx] else ch)
                }
            } else sb.append(seg.text)
        }
        return sb.toString()
    }
}
