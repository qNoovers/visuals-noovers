package com.noovers.visuals;

import com.noovers.visuals.config.ConfigManager;
import com.noovers.visuals.module.ModuleManager;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class NooversVisuals implements ClientModInitializer {
    public static final String MOD_ID = "nooversvisuals";
    public static final String MOD_NAME = "Noovers Visuals";
    public static final String MOD_VERSION = "1.0.0";

    public static KeyMapping openGuiKey;

    @Override
    public void onInitializeClient() {
        ModuleManager.init();
        ConfigManager.load();

        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.nooversvisuals.gui",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.nooversvisuals"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.consumeClick()) {
                // ClickGUI на следующем шаге
            }
            ModuleManager.tick();
        });

        HudRenderCallback.EVENT.register((guiGraphics, tickCounter) -> {
            ModuleManager.renderHud(guiGraphics, tickCounter);
        });
    }
}
