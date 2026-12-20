package com.sbby.sslab.item

import com.sbby.sslab.chemistry.ContainerState
import com.sbby.sslab.chemistry.ContainerStateCodec
import net.minecraft.world.item.ItemStack
//? if <1.20.5 {
import net.minecraft.nbt.CompoundTag
//?} else {
import net.minecraft.core.component.DataComponents
import net.minecraft.world.item.component.CustomData
//?}

/**
 * Reads and writes the [ContainerState] carried by a container item stack.
 *
 * The state is stored as a plain string (see [ContainerStateCodec]) so it does
 * not depend on any version-specific NBT shape.
 */
object ItemLiquidData {

    private const val KEY = "sslab_container"

    /** Default capacity used when an item has no state yet. */
    const val DEFAULT_CAPACITY: Int = 250

    fun read(stack: ItemStack): ContainerState {
        val text = readRaw(stack)
        return ContainerStateCodec.decode(text, DEFAULT_CAPACITY)
    }

    fun write(stack: ItemStack, state: ContainerState) {
        writeRaw(stack, ContainerStateCodec.encode(state))
    }

    // ---- version-specific storage ----------------------------------------

    //? if <1.20.5 {
    private fun readRaw(stack: ItemStack): String? {
        val tag: CompoundTag = stack.tag ?: return null
        return if (tag.contains(KEY)) tag.getString(KEY) else null
    }
    private fun writeRaw(stack: ItemStack, text: String) {
        val tag = stack.getOrCreateTag()
        tag.putString(KEY, text)
    }
    //?} else {
    private fun readRaw(stack: ItemStack): String? {
        val data = stack.get(DataComponents.CUSTOM_DATA) ?: return null
        val tag = data.copyTag()
        //? if >=26.4 {
        /*return if (tag.contains(KEY)) tag.getStringOr(KEY, "") else null
        *///?} else {
        return if (tag.contains(KEY)) tag.getString(KEY) else null
        //?}
    }
    private fun writeRaw(stack: ItemStack, text: String) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack) { tag -> tag.putString(KEY, text) }
    }
    //?}
}
