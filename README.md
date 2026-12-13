# Punchy Moves Tweaks

A configurable client-side Fabric mod for **Minecraft 26.3** built primarily to let you use other player animation packs alongside **Punchy! Moves**' expression and camera systems.

## Features
- **Animation Pack Compatibility:** Selectively disables Punchy! Moves' body, limb, swimming, elytra, emote, and body-rotation overrides so third-party animation packs control player movement while keeping **Punchy! Camera** and **Punchy! Expressions** intact.
- **Camera & HUD Tweaks:**
  - **Fix Armor Shader Reflections:** Keeps armor on its opaque render type while Punchy! Camera is active unless the player is actively fading near a wall, restoring LabPBR armor reflections in shaders like Complementary.
  - **Zoomify FOV Compatibility:** Keeps Zoomify zoom working smoothly while Punchy! Camera is active.
  - **First-Person Transition Hiding:** Honors Punchy! Camera's transition grace window so the camera does not clip inside the player head.
  - **Suppress Camera Toggle Actionbar:** Optionally hides the `"Punchy Camera: enabled/disabled"` overlay message.
- **Warning Toggles:** Suppresses Punchy! Moves' *Missing Moves Pack* and *Conflicting Animations* popups.
- **Not Enough Animations (NEA) Compatibility:** Automatically detects `notenoughanimations` (or lets you force NEA Safe Mode in config) to prevent rotation and pose conflicts.

## Tested Compatibility
Tested and verified alongside:
- **FA+Player**
- **Touch'n Motion**
- **Zoomify**
- **Not Enough Animations (NEA)**
- **Complementary Shaders** (LabPBR armor reflections)

## Configuration
- **In-Game:** Open **Mod Menu → Punchy Moves Tweaks → Configure** (requires **YetAnotherConfigLib (YACL)**).
- **Config File:** `config/punchymovestweaks.json`

## Requirements
- **Minecraft:** 26.3 (Fabric)
- **Fabric Loader:** 0.18.0+
- **Required Mod:** **Punchy! Moves**
- **Optional:** [Mod Menu](https://modrinth.com/mod/modmenu), [YetAnotherConfigLib (YACL)](https://modrinth.com/mod/yacl), [Zoomify](https://modrinth.com/mod/zoomify)

## AI Disclosure
This mod was fully coded by Gemini and tested by humans.

## License
Licensed under the [MIT License](LICENSE).