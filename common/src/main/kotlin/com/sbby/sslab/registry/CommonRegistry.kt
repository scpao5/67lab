package com.sbby.sslab.registry

import net.minecraft.world.inventory.MenuType
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.entity.BlockEntityType

/**
 * References to the mod's registered content. Each loader's entry point fills
 * these in after its own registration API has run.
 */
object CommonRegistry {
    val blockEntities = BlockEntities()
    val items = Items()
    val menus = Menus()

    class BlockEntities {
        lateinit var beaker: BlockEntityType<com.sbby.sslab.block.BeakerBlockEntity>
    }

    class Items {
        lateinit var beaker: Item
    }

    class Menus {
        lateinit var beaker: MenuType<com.sbby.sslab.gui.BeakerMenu>
    }
}
