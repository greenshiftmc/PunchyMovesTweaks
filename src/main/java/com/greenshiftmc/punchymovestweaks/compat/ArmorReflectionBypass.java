package com.greenshiftmc.punchymovestweaks.compat;

import net.fabricmc.loader.api.FabricLoader;
import punchymoves.client.render.AvatarRenderStateTracker;

public final class ArmorReflectionBypass {
    private static final boolean PUNCHY_MOVES_LOADED =
            FabricLoader.getInstance().isModLoaded("punchy_moves");
    private static final ThreadLocal<Boolean> ARMED =
            ThreadLocal.withInitial(() -> Boolean.FALSE);

    private ArmorReflectionBypass() {
    }

    public static void armIfOpaque() {
        if (!PUNCHY_MOVES_LOADED) {
            return;
        }
        if (isCurrentlyOpaque()) {
            ARMED.set(Boolean.TRUE);
        }
    }

    private static boolean isCurrentlyOpaque() {
        int argb = AvatarRenderStateTracker.applyLocalAvatarRenderAlpha(0xFFFFFFFF);
        return (argb >>> 24) >= 0xFF;
    }

    public static boolean consume() {
        if (Boolean.TRUE.equals(ARMED.get())) {
            ARMED.set(Boolean.FALSE);
            return true;
        }
        return false;
    }

    public static void clear() {
        ARMED.set(Boolean.FALSE);
    }
}