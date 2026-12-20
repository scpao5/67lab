package com.sbby.sslab.client

import com.sbby.sslab.gui.BeakerMenu
import com.sbby.sslab.gui.BeakerScreen
import com.sbby.sslab.SslabNeoForge
import net.minecraft.client.gui.screens.MenuScreens
import net.neoforged.api.distmarker.Dist
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.common.EventBusSubscriber
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent

/**
 * NeoForge client-side registration: the beaker screen.
 */
@EventBusSubscriber(modid = "sslab", bus = EventBusSubscriber.Bus.MOD, value = [Dist.CLIENT])
object SslabNeoForgeClient {

    @JvmStatic
    @SubscribeEvent
    fun registerScreens(event: RegisterMenuScreensEvent) {
        event.register(SslabNeoForge.Menus.BEAKER.get()) { menu, inv, title ->
            BeakerScreen(menu as BeakerMenu, inv, title)
        }
    }
}
