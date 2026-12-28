package ru.newclient.clickgui;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;

public final class ClickGui {
    private static final int RIGHT_SHIFT = 344;
    private static KeyMapping keyMapping;

    private ClickGui() {
    }

    public static void init() {
        keyMapping = KeyMappingHelper.registerKeyMapping(
                new KeyMapping("key.newclient.clickgui", RIGHT_SHIFT, KeyMapping.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (keyMapping.consumeClick() && client.player != null && client.gui.screen() == null) {
                client.gui.setScreen(new ClickGuiScreen());
            }
        });
    }

    public static KeyMapping getKeyMapping() {
        return keyMapping;
    }
}
