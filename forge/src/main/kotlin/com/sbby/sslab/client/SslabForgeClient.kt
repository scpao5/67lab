package com.sbby.sslab.client

import com.sbby.sslab.gui.BeakerMenu
import com.sbby.sslab.gui.BeakerScreen
import com.sbby.sslab.SslabForge
//? if <26.4 {
import net.minecraft.client.gui.screens.MenuScreens
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent
//?} else {
/*import net.minecraft.client.core.registries.BuiltInClientRegistries
import net.minecraft.client.gui.screens.MenuScreens
import net.minecraft.core.Registry
import net.minecraft.resources.Identifier
*///?}
import net.minecraftforge.api.distmarker.Dist

/**
 * Forge client-side registration: the beaker screen.
 */
//? if <26.4 {
@Mod.EventBusSubscriber(modid = "sslab", bus = Mod.EventBusSubscriber.Bus.MOD, value = [Dist.CLIENT])
object SslabForgeClient {

    @JvmStatic
    @SubscribeEvent
    fun registerRenderers(event: net.minecraftforge.client.event.EntityRenderersEvent.RegisterRenderers) {
        event.registerBlockEntityRenderer(SslabForge.BlockEntities.BEAKER.get()) { BeakerGeoRenderer() }
    }

    @JvmStatic
    @SubscribeEvent
    fun onClientSetup(event: FMLClientSetupEvent) {
        event.enqueueWork {
            MenuScreens.register(SslabForge.Menus.BEAKER.get()) { menu, inv, title ->
                val screen = BeakerScreen(menu as BeakerMenu, inv, title)
                screen.onPourRequested = { amount ->
                    val slot = (menu as BeakerMenu).selectedSourceSlot
                    com.sbby.sslab.net.SslabForgeNet.sendPour(slot, amount)
                }
                screen
            }
        }
    }
}
//?} else {
/*object SslabForgeClient {

    /** 26.4: client-only registries are filled once, during mod init. */
    @JvmStatic
    fun registerScreen() {
        Registry.register(
            BuiltInClientRegistries.MENU_SCREEN,
            Identifier.fromNamespaceAndPath("sslab", "beaker"),
            MenuScreens.ScreenConstructor { menu: BeakerMenu, inv, title ->
                val screen = BeakerScreen(menu, inv, title)
                screen.onPourRequested = { amount ->
                    val slot = menu.selectedSourceSlot
                    com.sbby.sslab.net.SslabForgeNet.sendPour(slot, amount)
                }
                screen
            }
        )
        Registry.register(
            BuiltInClientRegistries.BLOCK_ENTITY_RENDERER,
            Identifier.fromNamespaceAndPath("sslab", "beaker"),
            net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider<
                com.sbby.sslab.block.BeakerBlockEntity,
                net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState> { ctx ->
                BeakerGeoRenderer(ctx)
            }
        )
    }
}
*///?}
