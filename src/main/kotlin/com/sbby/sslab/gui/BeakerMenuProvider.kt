package com.sbby.sslab.gui

import net.minecraft.core.BlockPos
import net.minecraft.network.chat.Component
import net.minecraft.world.MenuProvider
import net.minecraft.world.SimpleMenuProvider

/**
 * Creates the [BeakerMenu] menu provider for a beaker at [pos].
 */
object BeakerMenuProvider {

    fun of(pos: BlockPos): MenuProvider = SimpleMenuProvider(
        { containerId, inventory, player ->
            val menu = BeakerMenu(containerId, inventory, pos)
            // Server side: bind to the block entity for data sync.
            menu.bind(player.level(), pos)
            menu
        },
        Component.translatable("menu.sslab.beaker.title"),
    )
}
