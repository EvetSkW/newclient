package ru.newclient.module.combat;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;
import ru.newclient.module.Module;
import ru.newclient.module.ModuleCategory;

public class TriggerBotModule extends Module {
    private static final int ATTACK_DELAY_TICKS = 4;

    private int tickCounter;

    public TriggerBotModule() {
        super("TriggerBot", "Automatically attacks the entity under the crosshair", ModuleCategory.COMBAT);
    }

    @Override
    public void onTick(Minecraft client) {
        if (client.player == null || client.gameMode == null) {
            return;
        }
        if (++tickCounter < ATTACK_DELAY_TICKS) {
            return;
        }
        tickCounter = 0;

        if (client.hitResult instanceof EntityHitResult hit
                && hit.getEntity() instanceof LivingEntity living
                && living != client.player && living.isAlive()) {
            client.gameMode.attack(client.player, living);
            client.player.resetAttackStrengthTicker();
        }
    }
}
