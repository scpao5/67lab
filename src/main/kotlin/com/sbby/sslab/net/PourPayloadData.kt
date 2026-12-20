package com.sbby.sslab.net

/**
 * Shared data shape for the client -> server "pour" request.
 */
data class PourPayloadData(
    val sourceSlot: Int,
    val amount: Int,
)
