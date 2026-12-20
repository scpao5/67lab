package com.sbby.sslab.chemistry

/**
 * A chemical element from the periodic table.
 *
 * @property symbol the element symbol, e.g. "K", "Mn", "O"
 * @property chineseName the Chinese name, e.g. "钾"
 * @property atomicMass the relative atomic mass
 */
data class ChemElement(
    val symbol: String,
    val chineseName: String,
    val atomicMass: Double,
)
