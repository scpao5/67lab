package com.sbby.sslab.client

import com.sbby.sslab.gui.BeakerMenu
import com.sbby.sslab.gui.BeakerScreen
import com.sbby.sslab.registry.CommonRegistry
import net.fabricmc.api.ClientModInitializer
import net.minecraft.client.gui.screens.MenuScreens

/**
 * Fabric client entry point. Registers the beaker screen.
 */
object SslabClient : ClientModInitializer {
    override onInitializeClient() {
        MenuScreens.register(CommonRegistry.menus.beaker) { menu, inv, title ->
            BeakerScreen(menu as BeakerMenu, inv, title)
        }
    }
}
