package com.sbby.sslab.gui

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
import net.minecraft.network.chat.Component
import net.minecraft.world.entity.player.Inventory

//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor
*///?} else {
import net.minecraft.client.gui.GuiGraphics
//?}

/**
 * Client-side screen for [BeakerMenu].
 *
 * Draws a liquid level readout. The GUI drawing class name differs between
 * 26.1+ ([GuiGraphicsExtractor]) and earlier ([GuiGraphics]), so the render
 * methods are split by a version condition.
 */
class BeakerScreen(
    menu: BeakerMenu,
    inventory: Inventory,
    title: Component,
) : AbstractContainerScreen<BeakerMenu>(menu, inventory, title) {

    //? if >=26.1 {
    /*override fun extractRenderState(graphics: GuiGraphicsExtractor, mouseX: Int, mouseY: Int, delta: Float) {
        super.extractRenderState(graphics, mouseX, mouseY, delta)
        val amount = menu.data.get(0)
        val capacity = menu.data.get(1)
        graphics.text(font, "Amount: $amount / $capacity", leftPos, topPos - 12, 0xFFFFFF)
    }

    override fun renderBg(graphics: GuiGraphicsExtractor, mouseX: Int, mouseY: Int, delta: Float) {
        // Background drawing is left empty for now.
    }
    *///?} else {
    override fun render(graphics: GuiGraphics, mouseX: Int, mouseY: Int, delta: Float) {
        super.render(graphics, mouseX, mouseY, delta)
        val amount = menu.data.get(0)
        val capacity = menu.data.get(1)
        graphics.drawString(font, "Amount: $amount / $capacity", leftPos, topPos - 12, 0xFFFFFF)
    }

    override fun renderBg(graphics: GuiGraphics, mouseX: Int, mouseY: Int, delta: Float) {
        // Background drawing is left empty for now.
    }
    //?}
}
