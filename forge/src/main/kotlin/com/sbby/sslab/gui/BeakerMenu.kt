package com.sbby.sslab.gui

import com.sbby.sslab.block.BeakerBlockEntity
import com.sbby.sslab.chemistry.ContainerLogic
import com.sbby.sslab.chemistry.ContainerState
import com.sbby.sslab.item.ItemLiquidData
import com.sbby.sslab.registry.CommonRegistry
import net.minecraft.core.BlockPos
import net.minecraft.world.entity.player.Inventory
import net.minecraft.world.entity.player.Player
import net.minecraft.world.inventory.AbstractContainerMenu
import net.minecraft.world.inventory.ContainerData
import net.minecraft.world.inventory.SimpleContainerData
import net.minecraft.world.inventory.Slot
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level

/**
 * The pouring menu for a beaker block.
 *
 * On the server the menu binds to the beaker's block entity and exposes its
 * state through [data]; on the client [pos] is null and [data] is filled by
 * server sync.
 */
class BeakerMenu(
    containerId: Int,
    inventory: Inventory,
    val pos: BlockPos? = null,
) : AbstractContainerMenu(CommonRegistry.menus.beaker, containerId) {

    /** Synced liquid state: [0] = amount, [1] = capacity. */
    var data: ContainerData = SimpleContainerData(2)

    private val playerInventory: Inventory = inventory

    /** The player inventory slot chosen as the pour source. */
    var selectedSourceSlot: Int = 0

    /** Server-side only: bind to the beaker block entity and add its data. */
    fun bind(level: net.minecraft.world.level.Level, pos: BlockPos) {
        val beaker = level.getBlockEntity(pos) as? BeakerBlockEntity ?: return
        data = BeakerContainerData(beaker)
        addDataSlots(data)
    }

    init {
        // Same layout as the player's inventory (9x3 main + hotbar).
        // 26.4 requires a Slot.Section parameter.
        //? if >=26.4 {
        /*for (row in 0 until 3) {
            for (col in 0 until 9) {
                addSlot(Slot(inventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18, Slot.Section.values()[0]))
            }
        }
        for (col in 0 until 9) {
            addSlot(Slot(inventory, col, 8 + col * 18, 142, Slot.Section.values()[0]))
        }
        *///?} else {
        for (row in 0 until 3) {
            for (col in 0 until 9) {
                addSlot(Slot(inventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18))
            }
        }
        for (col in 0 until 9) {
            addSlot(Slot(inventory, col, 8 + col * 18, 142))
        }
        //?}
    }

    override fun quickMoveStack(player: Player, index: Int): ItemStack = ItemStack.EMPTY

    override fun stillValid(player: Player): Boolean = true

    // ---- server-side pouring ---------------------------------------------

    /**
     * Pour [amount] mL from the container sitting in the player's inventory
     * slot [sourceSlot] into this beaker.
     *
     * Runs on the server only.
     */
    fun handlePour(level: Level, sourceSlot: Int, amount: Int) {
        val bp = pos ?: return
        if (sourceSlot !in 0 until playerInventory.containerSize) return

        val stack = playerInventory.getItem(sourceSlot)
        if (stack.isEmpty) return

        val source = ItemLiquidData.read(stack)
        if (source.isEmpty || source.liquidId == null) return

        val beaker = level.getBlockEntity(bp) as? BeakerBlockEntity ?: return
        val target = beaker.container

        val updatedTarget = ContainerLogic.pourInto(target, source.liquidId, amount)
        if (updatedTarget == target) return

        // Figure out how much was actually moved.
        val moved = updatedTarget.amount - target.amount
        val updatedSource = source.copy(
            liquidId = if (source.amount - moved <= 0) null else source.liquidId,
            amount = source.amount - moved,
        )

        beaker.container = updatedTarget
        ItemLiquidData.write(stack, updatedSource)
        playerInventory.setItem(sourceSlot, stack)

        // Push the new state into the synced data slots.
        if (data is net.minecraft.world.inventory.SimpleContainerData) {
            // SimpleContainerData has no setter for values; relied on BE sync.
        }
    }
}
