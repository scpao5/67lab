package com.sbby.sslab.client

import com.sbby.sslab.gui.BeakerMenu
import com.sbby.sslab.gui.BeakerScreen
import com.sbby.sslab.net.SslabFabricNet
import com.sbby.sslab.registry.CommonRegistry
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking
//? if >=26.4 {
/*import net.minecraft.client.gui.screens.MenuScreens
import net.minecraft.core.Registry
import net.minecraft.client.core.registries.BuiltInClientRegistries
import net.minecraft.resources.Identifier
*///?} else {
import net.minecraft.client.gui.screens.MenuScreens
//?}
//? if <1.20.5 {
import net.minecraft.network.FriendlyByteBuf
import io.netty.buffer.Unpooled
//?}

/**
 * Fabric client entry point. Registers the beaker screen and wires the pour
 * request to a client -> server packet.
 */
object SslabClient : ClientModInitializer {
    override fun onInitializeClient() {
        //? if >=26.4 {
        /*Registry.register(
            BuiltInClientRegistries.MENU_SCREEN,
            Identifier.fromNamespaceAndPath("sslab", "beaker"),
            MenuScreens.ScreenConstructor { menu: BeakerMenu, inv, title ->
                val screen = BeakerScreen(menu, inv, title)
                screen.onPourRequested = { amount ->
                    val slot = menu.selectedSourceSlot
                    ClientPlayNetworking.send(SslabFabricNet.PourPayload(slot, amount))
                }
                screen
            }
        )
        *///?} else {
        MenuScreens.register(CommonRegistry.menus.beaker) { menu, inv, title ->
            val screen = BeakerScreen(menu as BeakerMenu, inv, title)
            screen.onPourRequested = { amount ->
                val slot = (menu as BeakerMenu).selectedSourceSlot
                //? if >=1.20.5 {
                /*ClientPlayNetworking.send(SslabFabricNet.PourPayload(slot, amount))
                *///?} else {
                val buf = FriendlyByteBuf(Unpooled.buffer())
                buf.writeInt(slot); buf.writeInt(amount)
                ClientPlayNetworking.send(SslabFabricNet.POUR_ID, buf)
                //?}
            }
            screen
        }
        //?}
    }
}
