package com.sbby.sslab.net

import com.sbby.sslab.gui.BeakerMenu
import net.minecraft.network.FriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.network.protocol.common.custom.CustomPacketPayload
import net.minecraft.resources.ResourceLocation
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent
import net.neoforged.neoforge.network.handling.IPayloadContext

/**
 * NeoForge networking: client -> server pour request.
 */
object SslabNeoForgeNet {

    data class PourPayload(val sourceSlot: Int, val amount: Int) : CustomPacketPayload {
        override fun type(): CustomPacketPayload.Type<out CustomPacketPayload> = TYPE
        companion object {
            val TYPE = CustomPacketPayload.Type<PourPayload>(
                ResourceLocation.fromNamespaceAndPath("sslab", "pour"))
            val CODEC: StreamCodec<FriendlyByteBuf, PourPayload> = StreamCodec.of(
                { buf, p -> buf.writeInt(p.sourceSlot); buf.writeInt(p.amount) },
                { buf -> PourPayload(buf.readInt(), buf.readInt()) },
            )
        }
    }

    /** Called from a RegisterPayloadHandlersEvent subscriber. */
    @JvmStatic
    fun onRegister(event: RegisterPayloadHandlersEvent) {
        event.registrar("1").playToServer(
            PourPayload.TYPE, PourPayload.CODEC,
            ::handlePour,
        )
    }

    private fun handlePour(payload: PourPayload, context: IPayloadContext) {
        context.enqueueWork {
            val player = context.player()
            val menu = player.containerMenu
            if (menu is BeakerMenu) {
                menu.handlePour(player.level(), payload.sourceSlot, payload.amount)
            }
        }
    }
}
