package dev.aether.visuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class AetherVisualsClient implements ClientModInitializer {
    public static KeyBinding OPEN_MENU;
    public static final VisualSettings SETTINGS = new VisualSettings();

    @Override public void onInitializeClient() {
        SETTINGS.load();
        OPEN_MENU = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.aether_visuals.open_menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT,
            "category.aether_visuals"
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (OPEN_MENU.wasPressed()) {
                if (client.currentScreen instanceof AetherScreen) client.setScreen(null);
                else if (client.currentScreen == null) client.setScreen(new AetherScreen());
            }
        });
    }
}
