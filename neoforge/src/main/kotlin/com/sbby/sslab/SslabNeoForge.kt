package com.sbby.sslab

import com.sbby.sslab.block.BeakerBlock
import com.sbby.sslab.block.BeakerBlockEntity
import com.sbby.sslab.gui.BeakerMenu
import com.sbby.sslab.registry.CommonRegistry
import net.minecraft.core.registries.Registries
import net.minecraft.world.inventory.MenuType
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.SoundType
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.block.state.BlockBehaviour
import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.common.Mod
import net.neoforged.neoforge.registries.DeferredRegister
import java.util.function.Supplier

/**
 * NeoForge entry point.
 */
@Mod("sslab")
class SslabNeoForge(modBus: IEventBus) {

    init {
        Blocks.REGISTRY.register(modBus)
        Items.REGISTRY.register(modBus)
        BlockEntities.REGISTRY.register(modBus)
        Menus.REGISTRY.register(modBus)

        // Fill in the common registry references.
        CommonRegistry.items.beaker = Items.BEAKER.get()
        CommonRegistry.blockEntities.beaker = BlockEntities.BEAKER.get()
        CommonRegistry.menus.beaker = Menus.BEAKER.get()
    }

    object Blocks {
        val REGISTRY = DeferredRegister.create(Registries.BLOCK, "sslab")
        val BEAKER = REGISTRY.register("beaker", Supplier {
            BeakerBlock(BlockBehaviour.Properties.of().strength(0.3f).sound(SoundType.GLASS).noOcclusion())
        })
    }

    object Items {
        val REGISTRY = DeferredRegister.create(Registries.ITEM, "sslab")
        val BEAKER = REGISTRY.register("beaker", Supplier { BlockItem(Blocks.BEAKER.get(), Item.Properties()) })
    }

    object BlockEntities {
        val REGISTRY = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, "sslab")
        val BEAKER = REGISTRY.register("beaker", Supplier {
            BlockEntityType.Builder.of(
                { pos, state -> BeakerBlockEntity(pos, state) },
                Blocks.BEAKER.get(),
            ).build(null)
        })
    }

    object Menus {
        val REGISTRY = DeferredRegister.create(Registries.MENU, "sslab")
        val BEAKER = REGISTRY.register("beaker", Supplier {
            MenuType({ id, inv -> BeakerMenu(id, inv) }, net.minecraft.world.flag.FeatureFlags.DEFAULT_FLAGS)
        })
    }
}
