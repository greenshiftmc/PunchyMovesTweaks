package com.greenshiftmc.punchymovestweaks.mixin;

import com.greenshiftmc.punchymovestweaks.config.PunchyMovesTweaksConfig;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import punchymoves.client.animation.PassengerRideDynamics;

@Mixin(value = PassengerRideDynamics.class, remap = false)
public abstract class PassengerRideDynamicsMixin {
    @Inject(method = "isTracking(Lnet/minecraft/world/entity/Entity;)Z", at = @At("HEAD"), cancellable = true)
    private static void pmt$noTracking(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldDisableVehicleAndElytraPoses()) {
            cir.setReturnValue(false);
        }
    }
}