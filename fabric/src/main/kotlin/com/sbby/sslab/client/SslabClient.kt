package com.sbby.sslab.client

import com.sbby.sslab.gui.BeakerMenu
import com.sbby.sslab.gui.BeakerScreen
import com.sbby.sslab.net.SslabFabricNet
import com.sbby.sslab.registry.CommonRegistry
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking
import net.minecraft.client.gui.screens.MenuScreens

/**
 * Fabric client entry point. Registers the beaker screen and wires the pour
 * request to a client -> server packet.
 */
object SslabClient : ClientModInitializer {
    override fun onInitializeClient() {
        MenuScreens.register(CommonRegistry.menus.beaker) { menu, inv, title ->
            val screen = BeakerScreen(menu as BeakerMenu, inv, title)
            screen.onPourRequested = { amount ->
                val slot = (menu as BeakerMenu).selectedSourceSlot
                ClientPlayNetworking.send(SslabFabricNet.PourPayload(slot, amount))
            }
            screen
        }
    }
}
