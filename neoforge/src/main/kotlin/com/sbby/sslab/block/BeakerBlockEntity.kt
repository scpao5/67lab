package com.sbby.sslab.block

import com.sbby.sslab.chemistry.ContainerState
import com.sbby.sslab.chemistry.ContainerStateCodec
import net.minecraft.core.BlockPos
import net.minecraft.nbt.CompoundTag
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
//? if <1.21 {
/*import software.bernie.geckolib.animatable.GeoBlockEntity
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache
import software.bernie.geckolib.core.animatable.instance.InstancedAnimatableInstanceCache
import software.bernie.geckolib.core.animation.AnimatableManager
import software.bernie.geckolib.core.animation.AnimationController
import software.bernie.geckolib.core.animation.RawAnimation
import software.bernie.geckolib.core.`object`.PlayState
*///?} elif <26.4 {
import software.bernie.geckolib.animatable.GeoBlockEntity
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache
import software.bernie.geckolib.animatable.instance.InstancedAnimatableInstanceCache
import software.bernie.geckolib.animation.AnimatableManager
import software.bernie.geckolib.animation.AnimationController
import software.bernie.geckolib.animation.PlayState
import software.bernie.geckolib.animation.RawAnimation
//?} else {
/*import com.geckolib.animatable.GeoBlockEntity
import com.geckolib.animatable.instance.AnimatableInstanceCache
import com.geckolib.animatable.instance.InstancedAnimatableInstanceCache
import com.geckolib.animatable.manager.AnimatableManager
import com.geckolib.animation.AnimationController
import com.geckolib.animation.`object`.PlayState
import com.geckolib.animation.RawAnimation
*///?}

/**
 * Block entity holding the liquid state of a beaker block.
 */
//? if >=26.4 {
/*import net.minecraft.world.level.storage.ValueInput
import net.minecraft.world.level.storage.ValueOutput
*///?} elif >=1.21 {
import net.minecraft.core.HolderLookup
//?}

class BeakerBlockEntity(
    pos: BlockPos,
    state: BlockState,
) : BlockEntity(com.sbby.sslab.registry.CommonRegistry.blockEntities.beaker, pos, state), GeoBlockEntity {

    private val animatableCache: AnimatableInstanceCache = InstancedAnimatableInstanceCache(this)

    override fun registerControllers(registrar: AnimatableManager.ControllerRegistrar) {
        //? if <26.4 {
        registrar.add(
            AnimationController(this, "controller", 0) { state ->
                state.setAndContinue(RawAnimation.begin().thenLoop("idle"))
                PlayState.CONTINUE
            },
        )
        //?} else {
        /*registrar.add(
            AnimationController<BeakerBlockEntity>("controller", 0) { state ->
                state.setAndContinue(RawAnimation.begin().thenLoop("idle"))
                PlayState.CONTINUE
            },
        )
        *///?}
    }

    override fun getAnimatableInstanceCache(): AnimatableInstanceCache = animatableCache

    var container: ContainerState = ContainerState(capacity = DEFAULT_CAPACITY)
        set(value) {
            field = value
            setChanged()
        }

    //? if >=26.4 {
    /*override fun loadAdditional(input: ValueInput) {
        super.loadAdditional(input)
        container = ContainerStateCodec.decode(input.getStringOr(KEY, ""), DEFAULT_CAPACITY)
    }
    override fun saveAdditional(output: ValueOutput) {
        super.saveAdditional(output)
        output.putString(KEY, ContainerStateCodec.encode(container))
    }
    *///?} elif >=1.21 {
    override fun loadAdditional(tag: CompoundTag, registries: HolderLookup.Provider) {
        super.loadAdditional(tag, registries)
        container = ContainerStateCodec.decode(tag.getString(KEY), DEFAULT_CAPACITY)
    }
    override fun saveAdditional(tag: CompoundTag, registries: HolderLookup.Provider) {
        super.saveAdditional(tag, registries)
        tag.putString(KEY, ContainerStateCodec.encode(container))
    }
    //?} else {
    /*override fun load(tag: CompoundTag) {
        super.load(tag)
        container = ContainerStateCodec.decode(tag.getString(KEY), DEFAULT_CAPACITY)
    }

    override fun saveAdditional(tag: CompoundTag) {
        super.saveAdditional(tag)
        tag.putString(KEY, ContainerStateCodec.encode(container))
    }
    *///?}

    companion object {
        const val KEY = "sslab_container"
        const val DEFAULT_CAPACITY = 250
    }
}
