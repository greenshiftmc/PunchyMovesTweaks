package com.greenshiftmc.punchymovestweaks.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class PunchyMovesTweaksConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger("PunchyMovesTweaks");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance()
            .getConfigDir()
            .resolve("punchymovestweaks.json");

    public static PunchyMovesTweaksConfig INSTANCE = load();

    // General
    public boolean enabled = true;

    // Animation & Pose Overrides
    public boolean disableBodyAnimations = true;
    public boolean disableBodyRotationAndCrouchOffset = true;
    public boolean disableVehicleAndElytraPoses = false;

    // Camera & HUD Tweaks
    public boolean enableZoomifyFov = true;
    public boolean honorFirstPersonTransitionHiding = true;
    public boolean suppressCameraToggleOverlay = true;
    public boolean fixArmorReflections = true;

    // Warnings & Compatibility
    public boolean suppressMissingPackWarning = true;
    public boolean suppressConflictingAnimationsWarning = true;
    public boolean autoDetectNeaCompatibility = true;
    public boolean forceNeaCompatibilityMode = false;

    public static boolean isNeaLoaded() {
        return FabricLoader.getInstance().isModLoaded("notenoughanimations");
    }

    public boolean isNeaSafeModeActive() {
        return forceNeaCompatibilityMode || (autoDetectNeaCompatibility && isNeaLoaded());
    }

    public boolean shouldDisableBodyAnimations() {
        return enabled && disableBodyAnimations;
    }

    public boolean shouldDisableBodyRotationAndCrouchOffset() {
        return enabled && disableBodyRotationAndCrouchOffset && !isNeaSafeModeActive();
    }

    public boolean shouldDisableVehicleAndElytraPoses() {
        return enabled && disableVehicleAndElytraPoses && !isNeaSafeModeActive();
    }

    public boolean shouldApplyZoomifyFov() {
        return enabled && enableZoomifyFov;
    }

    public boolean shouldHonorFirstPersonTransitionHiding() {
        return enabled && honorFirstPersonTransitionHiding;
    }

    public boolean shouldSuppressCameraToggleOverlay() {
        return enabled && suppressCameraToggleOverlay;
    }

    public boolean shouldFixArmorReflections() {
        return enabled && fixArmorReflections;
    }

    public boolean shouldSuppressMissingPackWarning() {
        return enabled && suppressMissingPackWarning;
    }

    public boolean shouldSuppressConflictingAnimationsWarning() {
        return enabled && suppressConflictingAnimationsWarning;
    }

    public static PunchyMovesTweaksConfig load() {
        if (Files.exists(CONFIG_PATH)) {
            try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
                PunchyMovesTweaksConfig loaded = GSON.fromJson(reader, PunchyMovesTweaksConfig.class);
                if (loaded != null) {
                    return loaded;
                }
            } catch (Exception e) {
                LOGGER.warn("Failed to read punchymovestweaks.json, using defaults.", e);
            }
        }
        PunchyMovesTweaksConfig defaults = new PunchyMovesTweaksConfig();
        defaults.save();
        return defaults;
    }

    public void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
                GSON.toJson(this, writer);
            }
        } catch (Exception e) {
            LOGGER.error("Failed to save punchymovestweaks.json", e);
        }
    }
}