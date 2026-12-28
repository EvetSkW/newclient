package ru.newclient.module.combat;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import ru.newclient.module.Module;
import ru.newclient.module.ModuleCategory;

public class KillAuraModule extends Module {
    private static final double RANGE = 3.0;
    private static final int ATTACK_DELAY_TICKS = 4;

    private int tickCounter;

    public KillAuraModule() {
        super("KillAura", "Automatically attacks the closest entity in range", ModuleCategory.COMBAT);
    }

    @Override
    public void onTick(Minecraft client) {
        if (client.player == null || client.level == null || client.gameMode == null) {
            return;
        }
        if (++tickCounter < ATTACK_DELAY_TICKS) {
            return;
        }
        tickCounter = 0;

        Entity target = null;
        double bestDistance = RANGE * RANGE;
        for (Entity entity : client.level.entitiesForRendering()) {
            if (!(entity instanceof LivingEntity) || entity instanceof ArmorStand
                    || entity == client.player || !entity.isAlive()) {
                continue;
            }
            double distance = client.player.distanceToSqr(entity);
            if (distance < bestDistance) {
                bestDistance = distance;
                target = entity;
            }
        }

        if (target != null) {
            client.gameMode.attack(client.player, target);
            client.player.resetAttackStrengthTicker();
        }
    }
}
