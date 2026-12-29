package com.example.noholograms;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class NoHologramsClient implements ClientModInitializer {
    public static boolean hideHolograms = false;
    private static KeyBinding toggleKey;
    private static final KeyBinding.Category CATEGORY = KeyBinding.Category.create(Identifier.of("noholograms", "main"));

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.noholograms.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_P,
                CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                hideHolograms = !hideHolograms;
                if (client.player != null) {
                    String status = hideHolograms ? "§cскрыты" : "§aпоказаны";
                    client.player.sendMessage(Text.literal("Голограммы: " + status), true);
                }
            }
        });
    }
}