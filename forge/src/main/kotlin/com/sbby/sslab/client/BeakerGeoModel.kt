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

    // 1.20.1 has a public ResourceLocation ctor; 1.21+ needs fromNamespaceAndPath
    //? if <1.21 {
    /*private fun id(path: String): ResourceLocation = ResourceLocation("sslab", path)

    override fun getModelResource(animatable: BeakerBlockEntity): ResourceLocation = id("geo/beaker.geo.json")
    override fun getTextureResource(animatable: BeakerBlockEntity): ResourceLocation = id("textures/entity/beaker.png")
    override fun getAnimationResource(animatable: BeakerBlockEntity): ResourceLocation = id("animations/beaker.animation.json")
    *///?} elif <26.4 {
    private fun id(path: String): ResourceLocation = ResourceLocation.fromNamespaceAndPath("sslab", path)

    override fun getModelResource(animatable: BeakerBlockEntity): ResourceLocation = id("geo/beaker.geo.json")
    override fun getTextureResource(animatable: BeakerBlockEntity): ResourceLocation = id("textures/entity/beaker.png")
    override fun getAnimationResource(animatable: BeakerBlockEntity): ResourceLocation = id("animations/beaker.animation.json")
    //?} else {
    /*override fun getModelResource(state: com.geckolib.renderer.base.GeoRenderState): Identifier =
        Identifier.fromNamespaceAndPath("sslab", "geo/beaker.geo.json")

    override fun getTextureResource(state: com.geckolib.renderer.base.GeoRenderState): Identifier =
        Identifier.fromNamespaceAndPath("sslab", "textures/entity/beaker.png")

    override fun getAnimationResource(animatable: BeakerBlockEntity): Identifier =
        Identifier.fromNamespaceAndPath("sslab", "animations/beaker.animation.json")
    *///?}
}
