package com.sbby.sslab.client

import com.sbby.sslab.block.BeakerBlockEntity
//? if <26.4 {
import software.bernie.geckolib.renderer.GeoBlockRenderer
//?} else {
/*import com.geckolib.renderer.GeoBlockRenderer
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
*///?}

/**
 * GeckoLib block-entity renderer for the beaker (3D).
 */
//? if <26.4 {
class BeakerGeoRenderer : GeoBlockRenderer<BeakerBlockEntity>(BeakerGeoModel())
//?} else {
/*class BeakerGeoRenderer(
    context: BlockEntityRendererProvider.Context,
) : GeoBlockRenderer<BeakerBlockEntity, BlockEntityRenderState>(context, BeakerGeoModel())
*///?}
