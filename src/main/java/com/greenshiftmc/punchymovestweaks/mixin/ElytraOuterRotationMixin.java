package com.greenshiftmc.punchymovestweaks.mixin;

import com.greenshiftmc.punchymovestweaks.config.PunchyMovesTweaksConfig;
import com.mojang.blaze3d.vertex.PoseStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import punchymoves.client.render.ElytraOuterRotation;

@Mixin(value = ElytraOuterRotation.class, remap = false)
public abstract class ElytraOuterRotationMixin {
    @Inject(
        method = "apply(Lcom/mojang/blaze3d/vertex/PoseStack;ZZZF)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void pmt$skipElytraOuterRotation(PoseStack poseStack, boolean customElytra, boolean fallFlying, boolean spinAttack, float scale, CallbackInfo ci) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableVehicleAndElytraPoses()) {
            ci.cancel();
        }
    }
}