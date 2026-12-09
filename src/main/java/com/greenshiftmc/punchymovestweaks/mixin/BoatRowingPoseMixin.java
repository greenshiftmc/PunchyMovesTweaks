package com.greenshiftmc.punchymovestweaks.mixin;

import com.greenshiftmc.punchymovestweaks.config.PunchyMovesTweaksConfig;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.BoatRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import punchymoves.client.render.BoatRowingPose;

@Mixin(value = BoatRowingPose.class, remap = false)
public abstract class BoatRowingPoseMixin {
    @Inject(
        method = "carry(Lnet/minecraft/client/model/player/PlayerModel;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)Z",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void pmt$noCarry(PlayerModel model, AvatarRenderState state, CallbackInfoReturnable<Boolean> cir) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableVehicleAndElytraPoses()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(
        method = "isRower(Lnet/minecraft/client/player/AbstractClientPlayer;)Z",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void pmt$noRower(AbstractClientPlayer player, CallbackInfoReturnable<Boolean> cir) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableVehicleAndElytraPoses()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(
        method = "apply(Lnet/minecraft/client/player/AbstractClientPlayer;Lnet/minecraft/client/model/player/PlayerModel;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void pmt$skipApply(AbstractClientPlayer player, PlayerModel model, AvatarRenderState state, float partialTick, CallbackInfo ci) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableVehicleAndElytraPoses()) {
            ci.cancel();
        }
    }

    @Inject(
        method = "orientHull(Lnet/minecraft/client/renderer/entity/state/BoatRenderState;Z)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void pmt$skipOrientHull(BoatRenderState state, boolean flip, CallbackInfo ci) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableVehicleAndElytraPoses()) {
            ci.cancel();
        }
    }
}