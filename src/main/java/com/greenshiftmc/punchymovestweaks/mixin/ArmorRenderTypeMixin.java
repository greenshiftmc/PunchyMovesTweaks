package com.greenshiftmc.punchymovestweaks.mixin;

import com.greenshiftmc.punchymovestweaks.compat.ArmorReflectionBypass;
import com.greenshiftmc.punchymovestweaks.config.PunchyMovesTweaksConfig;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = RenderTypes.class, priority = 900, remap = false)
public abstract class ArmorRenderTypeMixin {
    @Inject(
        method = "armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;",
        at = @At("HEAD")
    )
    private static void pmt$beginOpaqueArmorCheck(Identifier texture, CallbackInfoReturnable<RenderType> cir) {
        if (PunchyMovesTweaksConfig.INSTANCE.shouldFixArmorReflections()) {
            ArmorReflectionBypass.armIfOpaque();
        }
    }

    @Inject(
        method = "armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;",
        at = @At("RETURN")
    )
    private static void pmt$endOpaqueArmorCheck(Identifier texture, CallbackInfoReturnable<RenderType> cir) {
        ArmorReflectionBypass.clear();
    }
}