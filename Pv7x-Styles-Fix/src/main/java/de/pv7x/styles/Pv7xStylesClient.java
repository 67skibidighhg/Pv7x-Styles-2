package de.pv7x.styles;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public class Pv7xStylesClient implements ClientModInitializer {
    public static boolean keyWasDown = false;

    @Override
    public void onInitializeClient() {
        // The menu is opened by the Right Control key through the client tick mixin.
    }

    public static void toggleMenu(MinecraftClient client) {
        if (client.currentScreen instanceof Pv7xStylesScreen) {
            client.setScreen(null);
        } else if (client.currentScreen == null) {
            client.setScreen(new Pv7xStylesScreen());
        }
    }

    public static boolean isMenuKeyDown(MinecraftClient client) {
        long window = client.getWindow().getHandle();
        return GLFW.glfwGetKey(window, GLFW.GLFW_KEY_RIGHT_CONTROL) == GLFW.GLFW_PRESS;
    }
}
