package dev.external.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public final class ExternalClient implements ClientModInitializer {
    private static KeyMapping clickGuiKey;

    @Override
    public void onInitializeClient() {
        ModuleManager.init();

        clickGuiKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.external.clickgui",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyMapping.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (clickGuiKey.consumeClick()) {
                if (client.screen instanceof ExternalScreen) {
                    client.setScreen(null);
                } else if (client.player != null) {
                    client.setScreen(new ExternalScreen());
                }
            }
        });

        System.out.println("[EXTERNAL] 2.1 initialized for Minecraft 1.21.11");
    }

    public static void panic(Minecraft client) {
        ModuleManager.disableAll();
        if (client.player != null) {
            client.player.displayClientMessage(Component.literal("EXTERNAL: visual modules disabled"), true);
        }
        client.setScreen(null);
    }
}
