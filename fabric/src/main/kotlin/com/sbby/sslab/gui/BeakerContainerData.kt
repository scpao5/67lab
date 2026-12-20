package com.sbby.sslab.gui

import com.sbby.sslab.block.BeakerBlockEntity
import net.minecraft.world.inventory.ContainerData

/**
 * Bridges a [BeakerBlockEntity]'s container state to a [ContainerData] so the
 * amount / capacity can be synced to the client.
 */
class BeakerContainerData(private val beaker: BeakerBlockEntity) : ContainerData {
    override fun get(index: Int): Int = when (index) {
        0 -> beaker.container.amount
        1 -> beaker.container.capacity
        else -> 0
    }

    override fun set(index: Int, value: Int) {
        // Server is authoritative; ignore client writes.
    }

    override fun getCount(): Int = 2
}
