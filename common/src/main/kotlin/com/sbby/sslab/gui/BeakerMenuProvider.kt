package com.sbby.sslab.gui

import net.minecraft.core.BlockPos
import net.minecraft.network.chat.Component
import net.minecraft.world.MenuProvider
import net.minecraft.world.SimpleMenuProvider
import net.minecraft.world.inventory.ContainerLevelAccess

/**
 * Creates the [BeakerMenu] / menu provider for a beaker at [pos].
 */
object BeakerMenuProvider {
    /** Builds a SimpleMenuProvider that opens a BeakerMenu bound to [pos]. */
    fun of(pos: BlockPos): MenuProvider = SimpleMenuProvider(
        { containerId, inventory, _ ->
            BeakerMenu(containerId, inventory, pos)
        },
        Component.translatable("menu.sslab.beaker.title"),
    )
}
