package ru.newclient.module.player;

import net.minecraft.client.Minecraft;
import ru.newclient.module.Module;
import ru.newclient.module.ModuleCategory;

public class LockSlotModule extends Module {
    private int lockedSlot = -1;

    public LockSlotModule() {
        super("LockSlot", "Locks the selected hotbar slot", ModuleCategory.PLAYER);
    }

    @Override
    protected void onEnable() {
        var player = Minecraft.getInstance().player;
        lockedSlot = player != null ? player.getInventory().getSelectedSlot() : -1;
    }

    @Override
    public void onTick(Minecraft client) {
        if (client.player == null || lockedSlot < 0) {
            return;
        }
        if (client.player.getInventory().getSelectedSlot() != lockedSlot) {
            client.player.getInventory().setSelectedSlot(lockedSlot);
        }
    }

    @Override
    protected void onDisable() {
        lockedSlot = -1;
    }
}
