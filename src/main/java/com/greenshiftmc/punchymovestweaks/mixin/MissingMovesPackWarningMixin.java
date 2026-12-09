package com.greenshiftmc.punchymovestweaks.mixin;

import com.greenshiftmc.punchymovestweaks.config.PunchyMovesTweaksConfig;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import punchymoves.client.ui.MissingMovesPackWarning;

@Mixin(value = MissingMovesPackWarning.class, remap = false)
public abstract class MissingMovesPackWarningMixin {
    @Inject(method = "recordAction()V", at = @At("HEAD"), cancellable = true)
    private static void pmt$skipRecordAction(CallbackInfo ci) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldSuppressMissingPackWarning()) {
            ci.cancel();
        }
    }

    @Inject(method = "showForAction()Z", at = @At("HEAD"), cancellable = true)
    private static void pmt$skipShowForAction(CallbackInfoReturnable<Boolean> cir) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldSuppressMissingPackWarning()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "tick(Lnet/minecraft/client/Minecraft;)V", at = @At("HEAD"), cancellable = true)
    private static void pmt$skipTick(Minecraft minecraft, CallbackInfo ci) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldSuppressMissingPackWarning()) {
            ci.cancel();
        }
    }
}