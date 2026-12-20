package com.sbby.sslab.net

import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.common.EventBusSubscriber
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent

/**
 * Registers the pour payload on the NeoForge mod event bus.
 */
@EventBusSubscriber(modid = "sslab", bus = EventBusSubscriber.Bus.MOD)
object SslabNeoForgeNetEvents {

    @JvmStatic
    @SubscribeEvent
    fun registerPayloads(event: RegisterPayloadHandlersEvent) {
        SslabNeoForgeNet.onRegister(event)
    }
}
