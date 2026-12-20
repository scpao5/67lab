package com.sbby.sslab.gui

import com.sbby.sslab.chemistry.FormulaFormat
//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.Font
*///?} else {
import net.minecraft.client.gui.Font
import net.minecraft.client.gui.GuiGraphics
//?}

/**
 * Draws a chemical formula with proper subscripts (KMnO₄) by manually
 * shrinking and lowering the digit runs — Unicode subscript glyphs are not
 * available in every font, so we never rely on them.
 *
 * Digits are drawn 75% size? MC's BitmapFont only supports fixed scaling via
 * pose stack; we just lower the digits by 1-2 px and draw them smaller by
 * using a scaled pose stack.
 */
object FormulaPainter {

    /** Width in pixels of the painted formula. */
    fun width(font: Font, formula: String): Int {
        var w = 0f
        for (seg in FormulaFormat.segments(formula)) {
            val sw = font.width(seg.text)
            w += if (seg.subscript) sw * SUB_SCALE else sw.toFloat()
        }
        return w.toInt()
    }

    /** Paint [formula] at (x, y), with subscripts shrunk and lowered. */
    //? if >=26.1 {
    /*fun draw(graphics: GuiGraphicsExtractor, font: Font, formula: String, x: Int, y: Int, color: Int, shadow: Boolean = false) {
        var cx = x
        for (seg in FormulaFormat.segments(formula)) {
            if (seg.subscript) {
                val sw = font.width(seg.text)
                val m = graphics.pose()
                m.pushMatrix()
                m.translate(cx.toFloat(), (y + SUB_DROP).toFloat())
                m.scale(SUB_SCALE, SUB_SCALE)
                graphics.text(font, seg.text, 0, 0, color, shadow)
                m.popMatrix()
                cx += (sw * SUB_SCALE).toInt()
            } else {
                graphics.text(font, seg.text, cx, y, color, shadow)
                cx += font.width(seg.text)
            }
        }
    }
    *///?} else {
    fun draw(graphics: GuiGraphics, font: Font, formula: String, x: Int, y: Int, color: Int, shadow: Boolean = false) {
        var cx = x
        for (seg in FormulaFormat.segments(formula)) {
            if (seg.subscript) {
                val sw = font.width(seg.text)
                val m = graphics.pose()
                m.pushPose()
                m.translate(cx.toFloat(), (y + SUB_DROP).toFloat(), 0f)
                m.scale(SUB_SCALE, SUB_SCALE, 1f)
                graphics.drawString(font, seg.text, 0, 0, color, shadow)
                m.popPose()
                cx += (sw * SUB_SCALE).toInt()
            } else {
                graphics.drawString(font, seg.text, cx, y, color, shadow)
                cx += font.width(seg.text)
            }
        }
    }
    //?}

    private const val SUB_SCALE = 0.75f
    private const val SUB_DROP = 2f
}
