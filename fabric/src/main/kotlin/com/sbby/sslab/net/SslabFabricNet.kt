package com.sbby.sslab.net

import com.sbby.sslab.SslabMod
import com.sbby.sslab.gui.BeakerMenu
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking

//? if >=1.20.5 {
/*import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.network.protocol.common.custom.CustomPacketPayload
import net.minecraft.network.codec.ByteBufCodecs
*///?} else {
import net.minecraft.network.FriendlyByteBuf
//?}

/**
 * Fabric networking: client -> server pour request.
 */
object SslabFabricNet {

    //? if >=1.20.5 {
    /*/** Client -> server: pour [amount] mL from inventory slot [sourceSlot]. */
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
        //? if >=26.1 {
        /*PayloadTypeRegistry.serverboundPlay().register(PourPayload.TYPE, PourPayload.CODEC)
        *///?} else {
        PayloadTypeRegistry.playC2S().register(PourPayload.TYPE, PourPayload.CODEC)
        //?}
        ServerPlayNetworking.registerGlobalReceiver(PourPayload.TYPE) { payload, context ->
            val player = context.player()
            if (player.containerMenu is BeakerMenu) {
                val menu = player.containerMenu as BeakerMenu
                menu.handlePour(player.level(), payload.sourceSlot, payload.amount)
            }
        }
    }
    *///?} else {
    /** 1.20.1: legacy channel-based networking. */
    val POUR_ID = SslabMod.id("pour")

    fun registerCommon() {
        ServerPlayNetworking.registerGlobalReceiver(POUR_ID) { _server, player, _handler, buf, _sender ->
            val sourceSlot = buf.readInt()
            val amount = buf.readInt()
            val menu = player.containerMenu
            if (menu is BeakerMenu) {
                menu.handlePour(player.level(), sourceSlot, amount)
            }
        }
    }
    //?}
}
