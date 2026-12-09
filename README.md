# Punchy Moves Tweaks

A configurable client-side Fabric mod for **Minecraft 26.3** that lets you customize and selectively disable **Punchy! Moves** body/limb overrides, warnings, and camera behaviors so you can pair **Punchy! Camera** and **Punchy! Expressions** with player animation packs like **Fresh Player / Fresh Moves**.

## Features
- **Animation & Pose Toggles:** Disable Punchy! Moves' body, limb, swimming, elytra, emote, body-rotation blend, crouch render offset, or boat/ride overrides individually.
- **Camera & HUD Tweaks:**
  - **Zoomify FOV Compatibility:** Keeps Zoomify zoom working smoothly with Punchy! Camera.
  - **First-Person Transition Hiding:** Honors Punchy! Camera's transition grace window so the camera does not clip inside the player head.
  - **Suppress Camera Toggle Actionbar:** Optionally hides the `"Punchy Camera: enabled/disabled"` overlay message.
- **Warning Toggles:** Suppresses Punchy! Moves' *Missing Moves Pack* and *Conflicting Animations* popups.
- **Not Enough Animations (NEA) Compatibility:** Automatically detects `notenoughanimations` (or lets you force NEA Safe Mode in config) to prevent rotation/pose conflicts on setups like Steam Deck.

## Configuration
- **In-Game:** Open **Mod Menu → Punchy Moves Tweaks → Configure** (requires **YetAnotherConfigLib (YACL)**).
- **Config File Location:** `config/punchymovestweaks.json`
- **Separate Punchy! Moves Config:** Note that **Punchy! Moves** itself stores its own configuration files in a separate folder at `config/punchy/`.

## Requirements
- **Minecraft:** 26.3 (Fabric)
- **Fabric Loader:** 0.18.0+
- **Required Mod:** **Punchy! Moves**
- **Optional:** [Mod Menu](https://modrinth.com/mod/modmenu), [YetAnotherConfigLib (YACL)](https://modrinth.com/mod/yacl), [Zoomify](https://modrinth.com/mod/zoomify)

## AI Disclosure
This mod was fully coded by Gemini and tested by humans.

## License
Licensed under the [MIT License](LICENSE).