package com.sbby.sslab.chemistry

/** The physical state of a substance. */
enum class Phase { SOLID, LIQUID, GAS }

/**
 * A substance that exists in the chemistry lab.
 *
 * @property id the stable identifier, e.g. "kmno4"
 * @property chineseName the display name, e.g. "高锰酸钾"
 * @property formula the chemical formula, e.g. "KMnO4"
 * @property phase the physical state
 */
data class ChemSubstance(
    val id: String,
    val chineseName: String,
    val formula: String,
    val phase: Phase,
)
