package ru.newclient.module.combat;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import ru.newclient.module.Module;
import ru.newclient.module.ModuleCategory;

public class AutoTotemModule extends Module {
    private static final float HEALTH_THRESHOLD = 8.0F;

    public AutoTotemModule() {
        super("AutoTotem", "Automatically moves a totem to the offhand at low health", ModuleCategory.COMBAT);
    }

    @Override
    public void onTick(Minecraft client) {
        Player player = client.player;
        if (player == null || player.getHealth() > HEALTH_THRESHOLD) {
            return;
        }
        ItemStack offhand = player.getOffhandItem();
        if (offhand.is(Items.TOTEM_OF_UNDYING)) {
            return;
        }
        for (int slot = 0; slot < 36; slot++) {
            ItemStack stack = player.getInventory().getItem(slot);
            if (stack.is(Items.TOTEM_OF_UNDYING)) {
                player.setItemSlot(EquipmentSlot.OFFHAND, stack);
                player.getInventory().setItem(slot, offhand);
                return;
            }
        }
    }
}
