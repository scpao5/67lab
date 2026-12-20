package com.sbby.sslab.gui

import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.components.EditBox
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
import net.minecraft.network.chat.Component
import net.minecraft.world.entity.player.Inventory

/**
 * Client-side screen for [BeakerMenu].
 *
 * Has a slider (amount), +/- buttons and a text box for the pour amount.
 */
class BeakerScreen(
    menu: BeakerMenu,
    inventory: Inventory,
    title: Component,
) : AbstractContainerScreen<BeakerMenu>(menu, inventory, title) {

    private var amount = 0

    override fun init() {
        super.init()

        // +/- buttons
        addRenderableWidget(Button.builder(Component.literal("-10")) { amount = (amount - 10).coerceAtLeast(0) }
            .bounds(leftPos + 10, topPos + 10, 30, 20).build())
        addRenderableWidget(Button.builder(Component.literal("+10")) { amount += 10 }
            .bounds(leftPos + 44, topPos + 10, 30, 20).build())

        // Text box showing the amount (editable)
        val box = EditBox(font, leftPos + 84, topPos + 10, 50, 20, Component.literal("amount"))
        box.value = amount.toString()
        box.setResponder { amount = it.toIntOrNull()?.coerceAtLeast(0) ?: 0 }
        addRenderableWidget(box)

        // Confirm / pour button — sends the request (loader-specific sender).
        addRenderableWidget(Button.builder(Component.literal("Pour")) {
            onPourRequested(amount)
        }.bounds(leftPos + 140, topPos + 10, 50, 20).build())
    }

    /**
     * Called when the player confirms a pour. Subclasses (or the loader entry)
     * send the network packet; the default does nothing.
     */
    var onPourRequested: (Int) -> Unit = {}

    //? if >=26.1 {
    /*override fun extractRenderState(graphics: net.minecraft.client.gui.GuiGraphicsExtractor, mouseX: Int, mouseY: Int, delta: Float) {
        super.extractRenderState(graphics, mouseX, mouseY, delta)
        val cur = menu.data.get(0)
        val cap = menu.data.get(1)
        graphics.text(font, "Beaker: $cur / $cap mL", leftPos, topPos - 12, 0xFFFFFF)
    }

    override fun renderBg(graphics: net.minecraft.client.gui.GuiGraphicsExtractor, mouseX: Int, mouseY: Int, delta: Float) {
        // No background texture yet.
    }
    *///?} else {
    override fun render(graphics: net.minecraft.client.gui.GuiGraphics, mouseX: Int, mouseY: Int, delta: Float) {
        super.render(graphics, mouseX, mouseY, delta)
        val cur = menu.data.get(0)
        val cap = menu.data.get(1)
        graphics.drawString(font, "Beaker: $cur / $cap mL", leftPos, topPos - 12, 0xFFFFFF)
    }

    override fun renderBg(graphics: net.minecraft.client.gui.GuiGraphics, mouseX: Int, mouseY: Int, delta: Float) {
        // No background texture yet.
    }
    //?}
}
