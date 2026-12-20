package com.sbby.sslab

import com.sbby.sslab.block.BeakerBlock
import com.sbby.sslab.block.BeakerBlockEntity
import com.sbby.sslab.gui.BeakerMenu
import com.sbby.sslab.registry.CommonRegistry
import net.minecraft.world.inventory.MenuType
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.SoundType
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraftforge.common.MinecraftForge
import net.minecraftforge.eventbus.api.IEventBus
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext
import net.minecraftforge.registries.DeferredRegister
import net.minecraftforge.registries.ForgeRegistries

/**
 * Forge entry point.
 */
@Mod("sslab")
class SslabForge {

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

    object Blocks {
        val REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, "sslab")
        val BEAKER = REGISTRY.register("beaker") { BeakerBlock(
            BlockBehaviour.Properties.of().strength(0.3f).sound(SoundType.GLASS).noOcclusion()
        ) }
    }

    object Items {
        val REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, "sslab")
        val BEAKER = REGISTRY.register("beaker") { BlockItem(Blocks.BEAKER.get(), Item.Properties()) }
    }

    object BlockEntities {
        val REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, "sslab")
        val BEAKER = REGISTRY.register("beaker") {
            BlockEntityType.Builder.of(
                { pos, state -> BeakerBlockEntity(pos, state) },
                Blocks.BEAKER.get(),
            ).build(null)
        }
    }

    object Menus {
        val REGISTRY = DeferredRegister.create(ForgeRegistries.MENU_TYPES, "sslab")
        val BEAKER = REGISTRY.register("beaker") {
            MenuType({ id, inv -> BeakerMenu(id, inv) }, net.minecraft.world.flag.FeatureFlags.DEFAULT_FLAGS)
        }
    }
}
