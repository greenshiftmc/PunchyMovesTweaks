package com.greenshiftmc.punchymovestweaks.mixin;

import com.greenshiftmc.punchymovestweaks.config.PunchyMovesTweaksConfig;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import punchymoves.client.ui.ConflictingAnimationsWarning;

@Mixin(value = ConflictingAnimationsWarning.class, remap = false)
public abstract class ConflictingAnimationsWarningMixin {
    @Inject(method = "tick(Lnet/minecraft/client/Minecraft;)V", at = @At("HEAD"), cancellable = true)
    private static void pmt$skipConflictTick(Minecraft minecraft, CallbackInfo ci) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldSuppressConflictingAnimationsWarning()) {
            ci.cancel();
        }
    }
}