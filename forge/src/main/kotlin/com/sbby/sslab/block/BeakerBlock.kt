package com.sbby.sslab.block

import com.sbby.sslab.gui.BeakerMenuProvider
import net.minecraft.core.BlockPos
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.player.Player
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.EntityBlock
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.phys.BlockHitResult

/**
 * The beaker block. Right-clicking it opens the pouring GUI.
 */
class BeakerBlock(properties: Properties) : Block(properties), EntityBlock {

    override fun newBlockEntity(pos: BlockPos, state: BlockState): BlockEntity =
        BeakerBlockEntity(pos, state)

    //? if >=1.21 {
    override fun useWithoutItem(
        state: BlockState,
        level: Level,
        pos: BlockPos,
        player: Player,
        hit: BlockHitResult,
    ): InteractionResult {
        if (!level.isClientSide) {
            player.openMenu(BeakerMenuProvider.of(pos))
        }
        return InteractionResult.SUCCESS
    }
    //?} else {
    /*override fun use(
        state: BlockState,
        level: Level,
        pos: BlockPos,
        player: Player,
        hand: net.minecraft.world.InteractionHand,
        hit: BlockHitResult,
    ): InteractionResult {
        if (!level.isClientSide) {
            player.openMenu(BeakerMenuProvider.of(pos))
        }
        return InteractionResult.SUCCESS
    }
    *///?}
}
