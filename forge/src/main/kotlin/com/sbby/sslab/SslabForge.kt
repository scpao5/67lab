package com.sbby.sslab

import com.sbby.sslab.block.BeakerBlock
import com.sbby.sslab.block.BeakerBlockEntity
import com.sbby.sslab.gui.BeakerMenu
import com.sbby.sslab.registry.CommonRegistry
import net.minecraft.world.inventory.MenuType
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.Item
//? if <26.4 {
import net.minecraft.world.level.block.SoundType
//?} else {
/*import net.minecraft.world.level.block.sounds.BlockSoundSets
*///?}
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.block.state.BlockBehaviour
//? if <26.4 {
import net.minecraftforge.eventbus.api.IEventBus
//?} else {
/*import net.minecraftforge.eventbus.api.bus.BusGroup
*///?}
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext
import net.minecraftforge.registries.DeferredRegister
import net.minecraftforge.registries.ForgeRegistries

/**
 * Forge entry point.
 */
@Mod("sslab")
class SslabForge {

    //? if <26.4 {
    init {
        val modBus: IEventBus = FMLJavaModLoadingContext.get().modEventBus

        Blocks.REGISTRY.register(modBus)
        Items.REGISTRY.register(modBus)
        BlockEntities.REGISTRY.register(modBus)
        Menus.REGISTRY.register(modBus)

        CommonRegistry.items.beaker = Items.BEAKER.get()
        CommonRegistry.blockEntities.beaker = BlockEntities.BEAKER.get()
        CommonRegistry.menus.beaker = Menus.BEAKER.get()

        com.sbby.sslab.net.SslabForgeNet.register()
    }
    //?} else {
    /*constructor(context: FMLJavaModLoadingContext) {
        val busGroup: BusGroup = context.modBusGroup

        Blocks.REGISTRY.register(busGroup)
        Items.REGISTRY.register(busGroup)
        BlockEntities.REGISTRY.register(busGroup)
        Menus.REGISTRY.register(busGroup)

        CommonRegistry.items.beaker = Items.BEAKER.get()
        CommonRegistry.blockEntities.beaker = BlockEntities.BEAKER.get()
        CommonRegistry.menus.beaker = Menus.BEAKER.get()

        com.sbby.sslab.net.SslabForgeNet.register()

        // 26.4+: client-only registries are filled once during mod init.
        if (net.minecraftforge.fml.loading.FMLEnvironment.dist == net.minecraftforge.api.distmarker.Dist.CLIENT) {
            com.sbby.sslab.client.SslabForgeClient.registerScreen()
        }
    }
    *///?}

    object Blocks {
        val REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, "sslab")
        val BEAKER = REGISTRY.register("beaker") { BeakerBlock(
            //? if <26.4 {
            BlockBehaviour.Properties.of().strength(0.3f).sound(SoundType.GLASS).noOcclusion()
            //?} else {
            /*BlockBehaviour.Properties.of().strength(0.3f).sound(BlockSoundSets.GLASS).noOcclusion()
            *///?}
        ) }
    }

    object Items {
        val REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, "sslab")
        val BEAKER = REGISTRY.register("beaker") { BlockItem(Blocks.BEAKER.get(), Item.Properties()) }
    }

    object BlockEntities {
        val REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, "sslab")
        val BEAKER = REGISTRY.register("beaker") {
            //? if <26.4 {
            BlockEntityType.Builder.of(
                { pos, state -> BeakerBlockEntity(pos, state) },
                Blocks.BEAKER.get(),
            ).build(null)
            //?} else {
            /*BlockEntityType(
                { pos: net.minecraft.core.BlockPos, state: net.minecraft.world.level.block.state.BlockState -> BeakerBlockEntity(pos, state) },
                setOf(Blocks.BEAKER.get()),
            )
            *///?}
        }
    }

    object Menus {
        val REGISTRY = DeferredRegister.create(ForgeRegistries.MENU_TYPES, "sslab")
        val BEAKER = REGISTRY.register("beaker") {
            MenuType({ id, inv -> BeakerMenu(id, inv) }, net.minecraft.world.flag.FeatureFlags.DEFAULT_FLAGS)
        }
    }
}
