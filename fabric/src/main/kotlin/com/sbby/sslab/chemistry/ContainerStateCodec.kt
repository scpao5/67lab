package com.sbby.sslab.chemistry

/**
 * Plain-text codec for [ContainerState] so a state can be stored in an
 * item's data without depending on version-specific NBT / DataComponent APIs.
 *
 * Format: `<liquidId>|<amount>|<capacity>`   (an empty container uses `-`)
 * Example: `h2o|100|250`, `-|0|250`
 */
object ContainerStateCodec {

    fun encode(state: ContainerState): String {
        val liquid = state.liquidId ?: "-"
        return "$liquid|${state.amount}|${state.capacity}"
    }

    fun decode(text: String?, defaultCapacity: Int): ContainerState {
        if (text.isNullOrBlank()) return ContainerState(capacity = defaultCapacity)
        val parts = text.split('|')
        if (parts.size < 3) return ContainerState(capacity = defaultCapacity)
        val liquid = parts[0].takeIf { it != "-" && it.isNotEmpty() }
        val amount = parts[1].toIntOrNull() ?: 0
        val capacity = parts[2].toIntOrNull() ?: defaultCapacity
        return ContainerState(
            capacity = capacity,
            liquidId = liquid.takeIf { amount > 0 },
            amount = if (liquid != null) amount else 0,
        )
    }
}
