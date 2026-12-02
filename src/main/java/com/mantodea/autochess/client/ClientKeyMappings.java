package com.mantodea.autochess.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.common.util.Lazy;
import org.lwjgl.glfw.GLFW;

public class ClientKeyMappings {
    public static final Lazy<KeyMapping> TOGGLE_GAME_MODE = Lazy.of(() -> new KeyMapping(
            "key.autochess.toggle_game_mode",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_F8,
            KeyMapping.CATEGORY_MISC
        )
    );

    public static void register(RegisterKeyMappingsEvent event) {
        event.register(TOGGLE_GAME_MODE.get());
    }
}
