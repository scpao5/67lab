package com.sbby.sslab.chemistry

/**
 * The liquid contents of a laboratory container (beaker, flask, etc.).
 *
 * Pure data with no Minecraft API dependency, so it is shared across all MC
 * versions and loaders.
 *
 * @property capacity maximum volume in millilitres
 * @property liquidId id of the contained [ChemSubstance], or null when empty
 * @property amount current volume in millilitres (0 when empty)
 */
data class ContainerState(
    val capacity: Int,
    val liquidId: String? = null,
    val amount: Int = 0,
) {
    /** True when nothing is inside. */
    val isEmpty: Boolean get() = liquidId == null || amount <= 0

    /** Volume still available. */
    val freeSpace: Int get() = (capacity - amount).coerceAtLeast(0)

    /** How much can actually be known-filled until the container is full. */
    val filledFraction: Float
        get() = if (capacity <= 0) 0f else (amount.toFloat() / capacity).coerceIn(0f, 1f)
}
