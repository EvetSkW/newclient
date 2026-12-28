package ru.newclient.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.newclient.NewClient;
import ru.newclient.module.Module;

@Mixin(MultiPlayerGameMode.class)
public abstract class MultiPlayerGameModeMixin {
    @Inject(method = "attack", at = @At("HEAD"))
    private void newclient$forceCriticals(Player player, Entity target, CallbackInfo ci) {
        Module criticals = module("Criticals");
        if (criticals != null && criticals.isEnabled()
                && player.onGround() && !player.isSprinting()
                && !player.getAbilities().flying && !player.isInWater()) {
            player.fallDistance = 0.1;
        }
    }

    @Inject(method = "attack", at = @At("RETURN"))
    private void newclient$killEffect(Player player, Entity target, CallbackInfo ci) {
        Module killEffect = module("KillEffect");
        if (killEffect != null && killEffect.isEnabled()
                && player == Minecraft.getInstance().player
                && target instanceof LivingEntity living && !living.isAlive()) {
            player.sendSystemMessage(Component.literal("[NewClient] Kill: " + living.getName().getString()));
        }
    }

    private static Module module(String name) {
        if (NewClient.getInstance() == null) {
            return null;
        }
        return NewClient.getInstance().getModuleManager().get(name);
    }
}
