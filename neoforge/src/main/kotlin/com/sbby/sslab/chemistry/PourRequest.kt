package com.sbby.sslab.chemistry

/**
 * What the player asked for in the pouring GUI: pour [amount] mL of the liquid
 * from the container found in [sourceSlot] (player inventory index) into the
 * beaker.
 *
 * @property sourceSlot player inventory slot holding the source container item
 * @property amount millilitres to pour
 */
data class PourRequest(
    val sourceSlot: Int,
    val amount: Int,
)
