package com.sbby.sslab.net

import com.sbby.sslab.gui.BeakerMenu

//? if <1.21 {
/*import net.minecraft.resources.ResourceLocation
import net.minecraftforge.network.NetworkDirection
import net.minecraftforge.network.NetworkRegistry
import net.minecraftforge.network.simple.SimpleChannel
*///?}

/**
 * Forge networking: client -> server pour request.
 *
 * 1.20.1 uses SimpleChannel; 1.21.x needs PayloadChannel (not yet implemented).
 */
object SslabForgeNet {

    private const val PROTOCOL = "1"

    //? if <1.21 {
    /*val CHANNEL: SimpleChannel = NetworkRegistry.ChannelBuilder
        .named(ResourceLocation.fromNamespaceAndPath("sslab", "main"))
        .clientAcceptedVersions { PROTOCOL == it }
        .serverAcceptedVersions { PROTOCOL == it }
        .networkProtocolVersion { PROTOCOL }
        .simpleChannel()

    /** Payload: pour [amount] mL from inventory slot [sourceSlot]. */
    data class PourMsg(val sourceSlot: Int, val amount: Int)

    fun register() {
        CHANNEL.messageBuilder(PourMsg::class.java, 0, NetworkDirection.PLAY_TO_SERVER)
            .encoder { msg, buf -> buf.writeInt(msg.sourceSlot); buf.writeInt(msg.amount) }
            .decoder { buf -> PourMsg(buf.readInt(), buf.readInt()) }
            .consumerMainThread { msg, ctx ->
                val player = ctx.get()!!.sender!!
                val menu = player.containerMenu
                if (menu is BeakerMenu) {
                    menu.handlePour(player.level(), msg.sourceSlot, msg.amount)
                }
            }
            .add()
    }

    /** Client -> server send. */
    fun sendPour(sourceSlot: Int, amount: Int) {
        CHANNEL.sendToServer(PourMsg(sourceSlot, amount))
    }
    *///?} else {
    fun register() {
        // TODO(forge 1.21): Forge dropped SimpleChannel; port to PayloadChannel.
    }

    fun sendPour(sourceSlot: Int, amount: Int) {
        // TODO(forge 1.21): send via PayloadChannel.
    }
    //?}
}
