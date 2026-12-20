package com.sbby.sslab.gui

import com.sbby.sslab.block.BeakerBlockEntity
import com.sbby.sslab.chemistry.ChemicalEngine
import net.minecraft.world.inventory.ContainerData

/**
 * Bridges a [BeakerBlockEntity]'s container state to a [ContainerData] so the
 * amount / capacity can be synced to the client.
 */
class BeakerContainerData(private val beaker: BeakerBlockEntity) : ContainerData {
    override fun get(index: Int): Int = when (index) {
        0 -> beaker.container.amount
        1 -> beaker.container.capacity
        // 2 = index of the liquid substance (+1) in a stable list, 0 = empty
        2 -> substanceIndex(beaker.container.liquidId)
        else -> 0
    }

    private fun substanceIndex(id: String?): Int {
        if (id == null) return 0
        val list = ChemicalEngine.allSubstances().toList()
        val i = list.indexOfFirst { it.id == id }
        return if (i < 0) 0 else i + 1
    }

    /** Client helper: substance for a synced index (0 = empty). */
    companion object {
        fun substanceForIndex(index: Int): com.sbby.sslab.chemistry.ChemSubstance? {
            if (index <= 0) return null
            return ChemicalEngine.allSubstances().toList().getOrNull(index - 1)
        }
    }

    override fun set(index: Int, value: Int) {
        // Server is authoritative; ignore client writes.
    }

    override fun getCount(): Int = 3
}
