package com.sbby.sslab.gui

import net.minecraft.core.BlockPos
import net.minecraft.world.entity.player.Inventory
import net.minecraft.world.entity.player.Player
import net.minecraft.world.inventory.AbstractContainerMenu
import net.minecraft.world.inventory.ContainerData
import net.minecraft.world.inventory.SimpleContainerData
import net.minecraft.world.item.ItemStack
import com.sbby.sslab.registry.CommonRegistry

/**
 * The pouring menu for a beaker block.
 *
 * @property pos block position of the beaker (server side only; null on client)
 */
class BeakerMenu(
    containerId: Int,
    inventory: Inventory,
    val pos: BlockPos? = null,
) : AbstractContainerMenu(CommonRegistry.menus.beaker, containerId) {

    /** Synced liquid state: [0] = amount, [1] = capacity. */
    var data: ContainerData = SimpleContainerData(2)

    init {
        // Player inventory slots (9x3 + hotbar). Slot positions are placeholder
        // until the screen layout is finalised.
        for (row in 0 until 3) {
            for (col in 0 until 9) {
                addSlot(net.minecraft.world.inventory.Slot(inventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18))
            }
        }
        for (col in 0 until 9) {
            addSlot(net.minecraft.world.inventory.Slot(inventory, col, 8 + col * 18, 142))
        }
    }

    override fun quickMoveStack(player: Player, index: Int): ItemStack {
        // Minimal implementation: no shift-click transfer yet.
        return ItemStack.EMPTY
    }

    override fun stillValid(player: Player): Boolean = true
}
