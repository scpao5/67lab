package com.sbby.sslab.net

import com.sbby.sslab.SslabMod
import com.sbby.sslab.gui.BeakerMenu
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.network.protocol.common.custom.CustomPacketPayload
import net.minecraft.network.codec.ByteBufCodecs

/**
 * Fabric networking: client -> server pour request.
 */
object SslabFabricNet {

    /** Client -> server: pour [amount] mL from inventory slot [sourceSlot]. */
    data class PourPayload(
        val sourceSlot: Int,
        val amount: Int,
    ) : CustomPacketPayload {
        override fun type(): CustomPacketPayload.Type<out CustomPacketPayload> = TYPE

        companion object {
            val TYPE = CustomPacketPayload.Type<PourPayload>(SslabMod.id("pour"))
            val CODEC: StreamCodec<RegistryFriendlyByteBuf, PourPayload> =
                StreamCodec.composite(
                    ByteBufCodecs.VAR_INT, PourPayload::sourceSlot,
                    ByteBufCodecs.VAR_INT, PourPayload::amount,
                    ::PourPayload,
                )
        }
    }

    /** Call from the common initializer. */
    fun registerCommon() {
        PayloadTypeRegistry.playC2S().register(PourPayload.TYPE, PourPayload.CODEC)
        ServerPlayNetworking.registerGlobalReceiver(PourPayload.TYPE) { payload, context ->
            val player = context.player()
            if (player.containerMenu is BeakerMenu) {
                val menu = player.containerMenu as BeakerMenu
                menu.handlePour(player.level(), payload.sourceSlot, payload.amount)
            }
        }
    }
}
