package com.greenshiftmc.punchymovestweaks.mixin;

import com.greenshiftmc.punchymovestweaks.config.PunchyMovesTweaksConfig;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import punchymoves.client.render.AvatarRenderStateTracker;

@Mixin(value = AvatarRenderStateTracker.class, remap = false)
public abstract class AvatarRenderStateTrackerMixin {
    @Inject(
        method = "isLocalAvatar(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)Z",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void pmt$ignoreGuiDoll(AvatarRenderState state, CallbackInfoReturnable<Boolean> cir) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableBodyRotationAndCrouchOffset()
                && AvatarRenderStateTracker.isGuiDoll(state)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(
        method = "applyBodyRotationBlend(Lnet/minecraft/client/player/AbstractClientPlayer;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void pmt$skipBodyRotationBlend(AbstractClientPlayer player, AvatarRenderState state, float partialTick, CallbackInfo ci) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableBodyRotationAndCrouchOffset()) {
            ci.cancel();
        }
    }

    @Inject(
        method = "crouchRenderOffset(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void pmt$skipCrouchRenderOffset(AvatarRenderState state, Vec3 baseOffset, CallbackInfoReturnable<Vec3> cir) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableBodyRotationAndCrouchOffset()) {
            cir.setReturnValue(baseOffset);
        }
    }
}