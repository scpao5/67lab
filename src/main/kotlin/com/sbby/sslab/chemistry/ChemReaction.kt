package com.sbby.sslab.chemistry

/**
 * A chemical reaction: the reactants consumed and the products produced.
 *
 * Example: `2 KMnO4 -> K2MnO4 + MnO2 + O2`
 */
data class ChemReaction(
    val id: String,
    val chineseName: String,
    val reactants: Map<String, Int>,   // substance id -> coefficient
    val products: Map<String, Int>,    // substance id -> coefficient
    val condition: String? = null,     // e.g. "加热"
) {
    /** True when this reaction consumes the given substance id. */
    fun consumes(substanceId: String): Boolean = reactants.containsKey(substanceId)
}
