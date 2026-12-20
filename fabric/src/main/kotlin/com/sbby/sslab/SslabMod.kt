package com.sbby.sslab

import com.sbby.sslab.block.BeakerBlock
import com.sbby.sslab.block.BeakerBlockEntity
import com.sbby.sslab.gui.BeakerMenu
import com.sbby.sslab.registry.CommonRegistry
import net.fabricmc.api.ModInitializer
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
//? if >=1.21.11 {
/*import net.minecraft.resources.Identifier
*///?} else {
import net.minecraft.resources.ResourceLocation
//?}
import net.minecraft.world.flag.FeatureFlags
import net.minecraft.world.inventory.MenuType
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Block
//? if <26.4 {
import net.minecraft.world.level.block.SoundType
//?}
import net.minecraft.world.level.block.state.BlockBehaviour

/**
 * Fabric entry point. Registers the mod's blocks, items, block entities and
 * menus using Fabric's registry API.
 */
object SslabMod : ModInitializer {

    const val MOD_ID = "sslab"

    //? if >=1.21.11 {
    /*fun id(path: String): Identifier = Identifier.fromNamespaceAndPath(MOD_ID, path)
    *///?} elif >=1.21 {
    fun id(path: String): ResourceLocation = ResourceLocation.fromNamespaceAndPath(MOD_ID, path)
    //?} else {
    /*fun id(path: String): ResourceLocation = ResourceLocation(MOD_ID, path)
    *///?}

    override fun onInitialize() {
        registerContent()
        com.sbby.sslab.net.SslabFabricNet.registerCommon()
    }

    private fun registerContent() {
        // Blocks
        val beakerBlock = BeakerBlock(
            BlockBehaviour.Properties.of()
                .strength(0.3f)
                //? if <26.4
                .sound(SoundType.GLASS)
                .noOcclusion()
        )
        Registry.register(BuiltInRegistries.BLOCK, id("beaker"), beakerBlock)

        // Items
        val beakerItem = BlockItem(beakerBlock, Item.Properties())
        Registry.register(BuiltInRegistries.ITEM, id("beaker"), beakerItem)
        CommonRegistry.items.beaker = beakerItem

        // Block entities
        //? if >=26.4 {
        /*val beakerBe = BlockEntityType(
            { pos: net.minecraft.core.BlockPos, state: net.minecraft.world.level.block.state.BlockState -> BeakerBlockEntity(pos, state) },
            setOf(beakerBlock),
        )
        *///?} else if >=26.1 {
        /*val beakerBe = net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder.create(
            { pos, state -> BeakerBlockEntity(pos, state) },
            beakerBlock,
        ).build()
        *///?} else {
        val beakerBe = BlockEntityType.Builder.of(
            { pos, state -> BeakerBlockEntity(pos, state) },
            beakerBlock,
        ).build(null)
        //?}
        Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id("beaker"), beakerBe)
        CommonRegistry.blockEntities.beaker = beakerBe

        // Menus
        val beakerMenu = MenuType(
            { id, inv -> BeakerMenu(id, inv) },
            FeatureFlags.DEFAULT_FLAGS,
        )
        Registry.register(BuiltInRegistries.MENU, id("beaker"), beakerMenu)
        CommonRegistry.menus.beaker = beakerMenu
    }
}
