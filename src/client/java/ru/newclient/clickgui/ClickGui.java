package ru.newclient.clickgui;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import ru.newclient.NewClient;

public final class ClickGui {
    public static final int OPEN_KEY = 229; // SDL scancode: RightShift (Minecraft 26.x uses SDL, not GLFW)

    private static boolean pendingOpen;

    private ClickGui() {
    }

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (!pendingOpen) {
                return;
            }
            pendingOpen = false;
            if (client.player != null && client.gui.screen() == null) {
                NewClient.LOGGER.info("Opening ClickGUI");
                client.gui.setScreen(new ClickGuiScreen());
            }
        });
    }

    public static void requestOpen() {
        pendingOpen = true;
    }
}
