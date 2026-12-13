package com.greenshiftmc.punchymovestweaks.mixin;

import com.greenshiftmc.punchymovestweaks.compat.ArmorReflectionBypass;
import com.greenshiftmc.punchymovestweaks.config.PunchyMovesTweaksConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import punchymoves.client.camera.ShoulderCameraController;

import java.lang.reflect.Method;

@Mixin(value = ShoulderCameraController.class, remap = false)
public abstract class ZoomifyCameraMixin {
    private static boolean pmt$zoomifyChecked;
    private static Method pmt$getZoomDivisor;

    @Shadow
    private static long hideLocalPlayerUntilNanos;

    private static float pmt$zoomDivisor() {
        if (!pmt$zoomifyChecked) {
            pmt$zoomifyChecked = true;
            try {
                Class<?> zoomifyClass = Class.forName(
                    "dev.isxander.zoomify.Zoomify",
                    false,
                    ZoomifyCameraMixin.class.getClassLoader()
                );
                pmt$getZoomDivisor = zoomifyClass.getMethod("getZoomDivisor", float.class);
            } catch (Throwable ignored) {
                pmt$getZoomDivisor = null;
            }
        }
        if (pmt$getZoomDivisor == null) {
            return 1.0F;
        }
        float partialTick = 1.0F;
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.getDeltaTracker() != null) {
            try {
                partialTick = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
            } catch (Throwable ignored) {
            }
        }
        try {
            Object val = pmt$getZoomDivisor.invoke(null, partialTick);
            if (val instanceof Float f && Float.isFinite(f) && f > 1.0F) {
                return f;
            }
            if (val instanceof Double d && Double.isFinite(d) && d > 1.0D) {
                return d.floatValue();
            }
        } catch (Throwable ignored) {
        }
        return 1.0F;
    }

    @Inject(method = "isActive()Z", at = @At("HEAD"), cancellable = true)
    private static void pmt$keepArmorOpaqueWhenNotFading(CallbackInfoReturnable<Boolean> cir) {
        if (ArmorReflectionBypass.consume()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "effectiveFov()F", at = @At("RETURN"), cancellable = true)
    private static void pmt$applyZoomifyFov(CallbackInfoReturnable<Float> cir) {
        if (!PunchyMovesTweaksConfig.INSTANCE.shouldApplyZoomifyFov()) {
            return;
        }
        Float fov = cir.getReturnValue();
        if (fov == null || !Float.isFinite(fov) || fov <= 0.0F) {
            return;
        }
        float divisor = pmt$zoomDivisor();
        if (divisor > 1.0001F) {
            cir.setReturnValue(fov / divisor);
        }
    }

    @Inject(method = "shouldHideLocalPlayerDuringTransition()Z", at = @At("HEAD"), cancellable = true)
    private static void pmt$honorFirstPersonGraceWindow(CallbackInfoReturnable<Boolean> cir) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldHonorFirstPersonTransitionHiding()
                && System.nanoTime() < hideLocalPlayerUntilNanos) {
            cir.setReturnValue(true);
        }
    }

    @Redirect(
        method = "toggle()V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/player/LocalPlayer;sendOverlayMessage(Lnet/minecraft/network/chat/Component;)V"
        ),
        require = 0
    )
    private static void pmt$suppressCameraToggleOverlay(LocalPlayer player, Component message) {
        if (!PunchyMovesTweaksConfig.INSTANCE.shouldSuppressCameraToggleOverlay() && player != null) {
            player.sendOverlayMessage(message);
        }
    }
}