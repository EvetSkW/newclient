package ru.newclient.module.movement;

import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
import ru.newclient.module.Module;
import ru.newclient.module.ModuleCategory;

public class SpiderModule extends Module {
    public SpiderModule() {
        super("Spider", "Lets you climb walls", ModuleCategory.MOVEMENT);
    }

    @Override
    public void onTick(Minecraft client) {
        if (client.player == null) {
            return;
        }
        if (client.player.horizontalCollision
                && (client.options.keyUp.isDown() || client.options.keyDown.isDown())) {
            Vec3 motion = client.player.getDeltaMovement();
            client.player.setDeltaMovement(motion.x, 0.2, motion.z);
        }
    }
}
