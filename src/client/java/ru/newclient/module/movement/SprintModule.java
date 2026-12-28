package ru.newclient.module.movement;

import net.minecraft.client.Minecraft;
import ru.newclient.module.Module;
import ru.newclient.module.ModuleCategory;

public class SprintModule extends Module {
    public SprintModule() {
        super("Sprint", "Automatically sprint while moving forward", ModuleCategory.MOVEMENT);
    }

    @Override
    public void onTick(Minecraft client) {
        if (client.player == null) {
            return;
        }
        boolean shouldSprint = client.options.keyUp.isDown() && !client.player.isShiftKeyDown();
        client.player.setSprinting(shouldSprint);
    }

    @Override
    protected void onDisable() {
        var player = Minecraft.getInstance().player;
        if (player != null) {
            player.setSprinting(false);
        }
    }
}
