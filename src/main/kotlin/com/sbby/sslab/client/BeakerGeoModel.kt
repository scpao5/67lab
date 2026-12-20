package com.sbby.sslab.client

import com.sbby.sslab.block.BeakerBlockEntity
//? if <26.4 {
import software.bernie.geckolib.model.GeoModel
import net.minecraft.resources.ResourceLocation
//?} else {
/*import com.geckolib.model.GeoModel
import net.minecraft.resources.Identifier
*///?}

/**
 * 3D model for the beaker block (GeckoLib).
 *
 * Assets:
 *  - geo/beaker.geo.json
 *  - textures/entity/beaker.png
 *  - animations/beaker.animation.json
 */
class BeakerGeoModel : GeoModel<BeakerBlockEntity>() {

    //? if <26.4 {
    override fun getModelResource(animatable: BeakerBlockEntity): ResourceLocation =
        ResourceLocation.fromNamespaceAndPath("sslab", "geo/beaker.geo.json")

    override fun getTextureResource(animatable: BeakerBlockEntity): ResourceLocation =
        ResourceLocation.fromNamespaceAndPath("sslab", "textures/entity/beaker.png")

    override fun getAnimationResource(animatable: BeakerBlockEntity): ResourceLocation =
        ResourceLocation.fromNamespaceAndPath("sslab", "animations/beaker.animation.json")
    //?} else {
    /*override fun getModelResource(state: com.geckolib.renderer.base.GeoRenderState): Identifier =
        Identifier.fromNamespaceAndPath("sslab", "geo/beaker.geo.json")

    override fun getTextureResource(state: com.geckolib.renderer.base.GeoRenderState): Identifier =
        Identifier.fromNamespaceAndPath("sslab", "textures/entity/beaker.png")

    override fun getAnimationResource(animatable: BeakerBlockEntity): Identifier =
        Identifier.fromNamespaceAndPath("sslab", "animations/beaker.animation.json")
    *///?}
}
