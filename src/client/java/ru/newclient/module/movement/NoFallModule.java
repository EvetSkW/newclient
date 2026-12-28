package ru.newclient.module.movement;

import net.minecraft.client.Minecraft;
import ru.newclient.module.Module;
import ru.newclient.module.ModuleCategory;

public class NoFallModule extends Module {
    public NoFallModule() {
        super("NoFall", "Negates fall damage", ModuleCategory.MOVEMENT);
    }

    @Override
    public void onTick(Minecraft client) {
        if (client.player != null && client.player.fallDistance > 0.0) {
            client.player.fallDistance = 0.0;
        }
    }
}
