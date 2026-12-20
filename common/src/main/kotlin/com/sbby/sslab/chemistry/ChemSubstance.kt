package com.sbby.sslab.chemistry

/** The physical state of a substance. */
enum class Phase { SOLID, LIQUID, GAS }

/**
 * A substance that exists in the chemistry lab.
 *
 * @property id stable identifier (the source data id, e.g. "92")
 * @property chineseName display name, e.g. "高锰酸钾"
 * @property formula chemical formula, e.g. "KMnO4" (ASCII; render with subscripts)
 * @property phase physical state
 * @property molarMass relative molecular mass
 * @property color ARGB color as int (0 when unknown)
 * @property meltingPoint melting point in Celsius (null if unknown)
 * @property boilingPoint boiling point in Celsius (null if unknown)
 * @property solubility solubility value (null if unknown)
 */
data class ChemSubstance(
    val id: String,
    val chineseName: String,
    val formula: String,
    val phase: Phase,
    val molarMass: Double? = null,
    val color: Int? = null,
    val meltingPoint: Double? = null,
    val boilingPoint: Double? = null,
    val solubility: Double? = null,
)
