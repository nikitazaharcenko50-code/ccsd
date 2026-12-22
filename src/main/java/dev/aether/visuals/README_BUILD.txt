AETHER VISUALS v2.0 — source project
Target: Minecraft Java 1.21.11, Fabric Loader, Java 21.

Implemented in this source:
- Right Shift keybind opens/closes the custom pixel-style menu.
- Three GUI tabs with working toggles.
- Config saved to config/aether-visuals.json.
- No third-party visual mods are bundled.

Build:
1. Install JDK 21 and Gradle 8.14+.
2. Open this folder in IntelliJ IDEA (Gradle project) or run: gradle build
3. Output JAR: build/libs/aether-visuals-2.0.0.jar
4. Put the JAR in .minecraft/mods. Fabric Loader and Fabric API are required runtime libraries.

Note: This is source code, not a precompiled JAR. This environment did not have Gradle or the Minecraft/Fabric build dependencies available, so a verified JAR could not be compiled here. The HUD/world particle rendering is a follow-up implementation; the toggles and GUI foundation are included, but the visual effects are not yet fully rendered.
