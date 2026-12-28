package ru.newclient.module.render;

import net.minecraft.client.Minecraft;
import ru.newclient.module.Module;
import ru.newclient.module.ModuleCategory;

public class FullbrightModule extends Module {
    private Double previousGamma;

    public FullbrightModule() {
        super("Fullbright", "Maxes out gamma for full brightness", ModuleCategory.RENDER);
    }

    @Override
    protected void onEnable() {
        var gamma = Minecraft.getInstance().options.gamma();
        previousGamma = gamma.get();
        gamma.set(1000.0);
    }

    @Override
    protected void onDisable() {
        if (previousGamma != null) {
            Minecraft.getInstance().options.gamma().set(previousGamma);
            previousGamma = null;
        }
    }
}
