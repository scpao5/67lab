package com.sbby.sslab.chemistry

/**
 * Pure logic for pouring liquid between containers.
 *
 * All operations return a new [ContainerState] and never mutate the input.
 */
object ContainerLogic {

    /**
     * Pour [requested] millilitres of [liquidId] into [target].
     *
     * The amount actually poured is clamped to the target's free space.
     * Returns the updated state; if nothing can be poured the same state is returned.
     */
    fun pourInto(target: ContainerState, liquidId: String, requested: Int): ContainerState {
        if (requested <= 0) return target
        val pour = requested.coerceAtMost(target.freeSpace)
        if (pour <= 0) return target
        // A container holding a different liquid cannot accept more.
        if (!target.isEmpty && target.liquidId != liquidId) return target
        return target.copy(
            liquidId = liquidId,
            amount = target.amount + pour,
        )
    }

    /**
     * Transfer liquid from [source] into [target], as much as fits.
     *
     * Returns the pair (newSource, newTarget). Different liquids do not mix here;
     * the caller is expected to decide whether a reaction occurs.
     */
    fun transfer(source: ContainerState, target: ContainerState): Pair<ContainerState, ContainerState> {
        val lid = source.liquidId
        if (source.isEmpty || lid == null) return source to target
        if (!target.isEmpty && target.liquidId != lid) return source to target

        val pour = source.amount.coerceAtMost(target.freeSpace)
        if (pour <= 0) return source to target

        val newSource = source.copy(
            liquidId = if (source.amount - pour <= 0) null else lid,
            amount = source.amount - pour,
        )
        val newTarget = target.copy(liquidId = lid, amount = target.amount + pour)
        return newSource to newTarget
    }

    /** Empty a container completely. */
    fun empty(state: ContainerState): ContainerState =
        state.copy(liquidId = null, amount = 0)
}
