package com.sbby.sslab.gui

import net.minecraft.client.gui.components.AbstractSliderButton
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

        // Slider for the amount, bounded by the beaker capacity.
        val cap = menu.data.get(1).coerceAtLeast(1)
        addRenderableWidget(AmountSlider(leftPos + 10, topPos + 34, 180, 20, amount, cap) { v ->
            amount = v
        })
    }

    /**
     * Called when the player confirms a pour. Subclasses (or the loader entry)
     * send the network packet; the default does nothing.
     */
    var onPourRequested: (Int) -> Unit = {}

    /** A slider choosing an amount in [0, max]. */
    private class AmountSlider(
        x: Int, y: Int, w: Int, h: Int,
        value: Int, val max: Int,
        val onChange: (Int) -> Unit,
    ) : AbstractSliderButton(x, y, w, h, Component.empty(), (value.toDouble() / max).coerceIn(0.0, 1.0)) {
        override fun updateMessage() {
            message = Component.literal("Amount: ${value()}")
        }
        fun value(): Int = (this.value * max).toInt().coerceIn(0, max)
        override fun applyValue() {
            onChange(value())
            updateMessage()
        }
        init { updateMessage() }
    }

    //? if >=26.1 {
    /*override fun extractRenderState(graphics: net.minecraft.client.gui.GuiGraphicsExtractor) {
        super.extractRenderState(graphics)
        val cur = menu.data.get(0)
        val cap = menu.data.get(1)
        graphics.text(font, "Beaker: $cur / $cap mL", leftPos, topPos - 12, 0xFFFFFF)
        val sub = BeakerContainerData.substanceForIndex(menu.data.get(2))
        if (sub != null) FormulaPainter.draw(graphics, font, sub.formula, leftPos + 130, topPos - 12, 0x55FF55)
    }

    *///?} else {
    override fun render(graphics: net.minecraft.client.gui.GuiGraphics, mouseX: Int, mouseY: Int, delta: Float) {
        super.render(graphics, mouseX, mouseY, delta)
        val cur = menu.data.get(0)
        val cap = menu.data.get(1)
        graphics.drawString(font, "Beaker: $cur / $cap mL", leftPos, topPos - 12, 0xFFFFFF)
        val sub = BeakerContainerData.substanceForIndex(menu.data.get(2))
        if (sub != null) FormulaPainter.draw(graphics, font, sub.formula, leftPos + 130, topPos - 12, 0x55FF55)
    }

    override fun renderBg(graphics: net.minecraft.client.gui.GuiGraphics, partialTick: Float, mouseX: Int, mouseY: Int) {
        // No background texture yet.
    }
    //?}
}
