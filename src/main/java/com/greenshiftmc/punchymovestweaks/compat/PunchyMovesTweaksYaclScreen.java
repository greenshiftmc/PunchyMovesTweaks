package com.greenshiftmc.punchymovestweaks.compat;

import com.greenshiftmc.punchymovestweaks.config.PunchyMovesTweaksConfig;
import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.OptionGroup;
import dev.isxander.yacl3.api.YetAnotherConfigLib;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class PunchyMovesTweaksYaclScreen {
    private PunchyMovesTweaksYaclScreen() {
    }

    public static Screen create(Screen parent) {
        PunchyMovesTweaksConfig cfg = PunchyMovesTweaksConfig.INSTANCE;
        PunchyMovesTweaksConfig defaults = new PunchyMovesTweaksConfig();
        boolean neaDetected = PunchyMovesTweaksConfig.isNeaLoaded();

        return YetAnotherConfigLib.createBuilder()
                .title(Component.literal("Punchy Moves Tweaks"))
                .category(ConfigCategory.createBuilder()
                        .name(Component.literal("Tweaks & Compatibility"))
                        .group(OptionGroup.createBuilder()
                                .name(Component.literal("General"))
                                .description(OptionDescription.of(Component.literal(
                                        "Config file: config/punchymovestweaks.json")))
                                .option(Option.<Boolean>createBuilder()
                                        .name(Component.literal("Enable Punchy Moves Tweaks"))
                                        .description(OptionDescription.of(Component.literal(
                                                "Master toggle to enable or disable all tweaks in this mod.")))
                                        .binding(defaults.enabled, () -> cfg.enabled, val -> cfg.enabled = val)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())
                                .build())
                        .group(OptionGroup.createBuilder()
                                .name(Component.literal("Animation & Pose Overrides"))
                                .option(Option.<Boolean>createBuilder()
                                        .name(Component.literal("Disable Body & Limb Animations"))
                                        .description(OptionDescription.of(Component.literal(
                                                "Disables Punchy! Moves' body, limb, swimming, elytra, and emote overrides so player animation packs (such as FA+Player or Touch'n Motion) control movement while keeping Punchy! Camera and Expressions.")))
                                        .binding(defaults.disableBodyAnimations, () -> cfg.disableBodyAnimations, val -> cfg.disableBodyAnimations = val)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())
                                .option(Option.<Boolean>createBuilder()
                                        .name(Component.literal("Disable Body Rotation & Crouch Offset"))
                                        .description(OptionDescription.of(Component.literal(
                                                "Stops Punchy! Moves from overriding body rotation blending and vertical crouch render offsets, and ignores HUD paperdolls (such as FaceHUD). Automatically bypassed when NEA Safe Mode is active.")))
                                        .binding(defaults.disableBodyRotationAndCrouchOffset, () -> cfg.disableBodyRotationAndCrouchOffset, val -> cfg.disableBodyRotationAndCrouchOffset = val)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())
                                .option(Option.<Boolean>createBuilder()
                                        .name(Component.literal("Disable Boat, Ride & Elytra Poses"))
                                        .description(OptionDescription.of(Component.literal(
                                                "Also disables Punchy! Moves' custom boat rowing hull tilt, passenger ride lean, and outer elytra rotation.")))
                                        .binding(defaults.disableVehicleAndElytraPoses, () -> cfg.disableVehicleAndElytraPoses, val -> cfg.disableVehicleAndElytraPoses = val)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())
                                .build())
                        .group(OptionGroup.createBuilder()
                                .name(Component.literal("Camera & HUD Tweaks"))
                                .option(Option.<Boolean>createBuilder()
                                        .name(Component.literal("Fix Armor Shader Reflections"))
                                        .description(OptionDescription.of(Component.literal(
                                                "Keeps armor on its opaque render type while Punchy! Camera is active unless the player is actively fading near a wall, restoring LabPBR armor reflections in shaders like Complementary.")))
                                        .binding(defaults.fixArmorReflections, () -> cfg.fixArmorReflections, val -> cfg.fixArmorReflections = val)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())
                                .option(Option.<Boolean>createBuilder()
                                        .name(Component.literal("Zoomify FOV Compatibility"))
                                        .description(OptionDescription.of(Component.literal(
                                                "Applies Zoomify's zoom divisor while Punchy! Moves' shoulder camera is active.")))
                                        .binding(defaults.enableZoomifyFov, () -> cfg.enableZoomifyFov, val -> cfg.enableZoomifyFov = val)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())
                                .option(Option.<Boolean>createBuilder()
                                        .name(Component.literal("Honor First-Person Transition Hiding"))
                                        .description(OptionDescription.of(Component.literal(
                                                "Keeps the local player model hidden during Punchy! Camera's first-person transition grace window so the camera does not clip through the head.")))
                                        .binding(defaults.honorFirstPersonTransitionHiding, () -> cfg.honorFirstPersonTransitionHiding, val -> cfg.honorFirstPersonTransitionHiding = val)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())
                                .option(Option.<Boolean>createBuilder()
                                        .name(Component.literal("Suppress Camera Toggle Actionbar"))
                                        .description(OptionDescription.of(Component.literal(
                                                "Hides the 'Punchy Camera: enabled/disabled' actionbar message when toggling the camera.")))
                                        .binding(defaults.suppressCameraToggleOverlay, () -> cfg.suppressCameraToggleOverlay, val -> cfg.suppressCameraToggleOverlay = val)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())
                                .build())
                        .group(OptionGroup.createBuilder()
                                .name(Component.literal("Warnings & Not Enough Animations (NEA)"))
                                .option(Option.<Boolean>createBuilder()
                                        .name(Component.literal("Suppress Missing Moves Pack Warning"))
                                        .description(OptionDescription.of(Component.literal(
                                                "Hides Punchy! Moves' warning prompt when no moves resource pack is active.")))
                                        .binding(defaults.suppressMissingPackWarning, () -> cfg.suppressMissingPackWarning, val -> cfg.suppressMissingPackWarning = val)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())
                                .option(Option.<Boolean>createBuilder()
                                        .name(Component.literal("Suppress Conflicting Animations Warning"))
                                        .description(OptionDescription.of(Component.literal(
                                                "Hides Punchy! Moves' built-in warning when another animation mod is installed.")))
                                        .binding(defaults.suppressConflictingAnimationsWarning, () -> cfg.suppressConflictingAnimationsWarning, val -> cfg.suppressConflictingAnimationsWarning = val)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())
                                .option(Option.<Boolean>createBuilder()
                                        .name(Component.literal("Auto-Detect Not Enough Animations (NEA)"))
                                        .description(OptionDescription.of(Component.literal(
                                                "Automatically disables body rotation, crouch offset, and vehicle/elytra overrides when Not Enough Animations is installed (Status: "
                                                + (neaDetected ? "NEA Detected" : "NEA Not Installed") + ").")))
                                        .binding(defaults.autoDetectNeaCompatibility, () -> cfg.autoDetectNeaCompatibility, val -> cfg.autoDetectNeaCompatibility = val)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())
                                .option(Option.<Boolean>createBuilder()
                                        .name(Component.literal("Force NEA Compatibility Mode"))
                                        .description(OptionDescription.of(Component.literal(
                                                "Manually forces NEA Safe Mode on even if Not Enough Animations is not detected.")))
                                        .binding(defaults.forceNeaCompatibilityMode, () -> cfg.forceNeaCompatibilityMode, val -> cfg.forceNeaCompatibilityMode = val)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())
                                .build())
                        .build())
                .save(cfg::save)
                .build()
                .generateScreen(parent);
    }
}