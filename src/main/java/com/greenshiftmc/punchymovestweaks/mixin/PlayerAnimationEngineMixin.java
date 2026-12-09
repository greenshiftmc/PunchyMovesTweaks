package com.greenshiftmc.punchymovestweaks.mixin;

import com.greenshiftmc.punchymovestweaks.config.PunchyMovesTweaksConfig;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import punchymoves.client.PlayerAnimationEngine;

@Mixin(value = PlayerAnimationEngine.class, remap = false)
public abstract class PlayerAnimationEngineMixin {
    @Inject(
        method = "applyPoseBase(Lnet/minecraft/client/player/AbstractClientPlayer;Lnet/minecraft/client/model/player/PlayerModel;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void pmt$skipApplyPoseBase(AbstractClientPlayer player, PlayerModel model, AvatarRenderState state, CallbackInfo ci) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableBodyAnimations()) {
            ci.cancel();
        }
    }

    @Inject(
        method = "finishExternalPose(Lnet/minecraft/client/player/AbstractClientPlayer;Lnet/minecraft/client/model/player/PlayerModel;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void pmt$skipFinishExternalPose(AbstractClientPlayer player, PlayerModel model, AvatarRenderState state, CallbackInfo ci) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableBodyAnimations()) {
            ci.cancel();
        }
    }

    @Inject(
        method = "apply(Lnet/minecraft/client/player/AbstractClientPlayer;Lnet/minecraft/client/model/player/PlayerModel;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void pmt$skipApply(AbstractClientPlayer player, PlayerModel model, AvatarRenderState state, CallbackInfo ci) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableBodyAnimations()) {
            ci.cancel();
        }
    }

    @Inject(
        method = "finishOuterPose(Lnet/minecraft/client/player/AbstractClientPlayer;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lpunchymoves/client/render/OuterPoseOwnershipBlend$Input;)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void pmt$skipFinishOuterPose(AbstractClientPlayer player, Object owner, PoseStack poseStack, @Coerce Object input, CallbackInfo ci) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableBodyAnimations()) {
            ci.cancel();
        }
    }

    @Inject(
        method = "prepareStationaryTurning(Lnet/minecraft/client/player/AbstractClientPlayer;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void pmt$skipStationaryTurning(AbstractClientPlayer player, AvatarRenderState state, float partialTick, CallbackInfo ci) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableBodyAnimations()) {
            ci.cancel();
        }
    }

    @Inject(method = "hasPlayerAnimations()Z", at = @At("HEAD"), cancellable = true)
    private static void pmt$noPlayerAnimations(CallbackInfoReturnable<Boolean> cir) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableBodyAnimations()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "posesModel(Lnet/minecraft/client/player/AbstractClientPlayer;)Z", at = @At("HEAD"), cancellable = true)
    private static void pmt$noPosesModel(AbstractClientPlayer player, CallbackInfoReturnable<Boolean> cir) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableBodyAnimations()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "prefersBaseMovement(Lnet/minecraft/client/player/AbstractClientPlayer;)Z", at = @At("HEAD"), cancellable = true)
    private static void pmt$noPrefersBaseMovement(AbstractClientPlayer player, CallbackInfoReturnable<Boolean> cir) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableBodyAnimations()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "hasCustomSwimming()Z", at = @At("HEAD"), cancellable = true)
    private static void pmt$noCustomSwimming(CallbackInfoReturnable<Boolean> cir) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableBodyAnimations()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "isCustomSwimmingActive(Lnet/minecraft/client/player/AbstractClientPlayer;)Z", at = @At("HEAD"), cancellable = true)
    private static void pmt$noCustomSwimmingActive(AbstractClientPlayer player, CallbackInfoReturnable<Boolean> cir) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableBodyAnimations()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "hasCustomElytra()Z", at = @At("HEAD"), cancellable = true)
    private static void pmt$noCustomElytra(CallbackInfoReturnable<Boolean> cir) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableBodyAnimations()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "isCustomElytraActive(Lnet/minecraft/client/player/AbstractClientPlayer;)Z", at = @At("HEAD"), cancellable = true)
    private static void pmt$noCustomElytraActive(AbstractClientPlayer player, CallbackInfoReturnable<Boolean> cir) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableBodyAnimations()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "triggerEmote(Ljava/lang/String;)V", at = @At("HEAD"), cancellable = true)
    private static void pmt$skipTriggerEmote(String emote, CallbackInfo ci) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableBodyAnimations()) {
            ci.cancel();
        }
    }

    @Inject(method = "emoteFace(Lnet/minecraft/client/player/AbstractClientPlayer;)Ljava/lang/String;", at = @At("HEAD"), cancellable = true)
    private static void pmt$noEmoteFace(AbstractClientPlayer player, CallbackInfoReturnable<String> cir) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableBodyAnimations()) {
            cir.setReturnValue(null);
        }
    }
}