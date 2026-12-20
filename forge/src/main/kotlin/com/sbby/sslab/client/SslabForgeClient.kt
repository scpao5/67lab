package com.sbby.sslab.client

import com.sbby.sslab.gui.BeakerMenu
import com.sbby.sslab.gui.BeakerScreen
import com.sbby.sslab.SslabForge
import net.minecraft.client.gui.screens.MenuScreens
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent

/**
 * Forge client-side registration: the beaker screen.
 */
@Mod.EventBusSubscriber(modid = "sslab", bus = Mod.EventBusSubscriber.Bus.MOD, value = [Dist.CLIENT])
object SslabForgeClient {

    @JvmStatic
    @SubscribeEvent
    fun onClientSetup(event: FMLClientSetupEvent) {
        event.enqueueWork {
            MenuScreens.register(SslabForge.Menus.BEAKER.get()) { menu, inv, title ->
                BeakerScreen(menu as BeakerMenu, inv, title)
            }
        }
    }
}
