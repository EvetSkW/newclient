package ru.newclient.module.render;

import ru.newclient.module.Module;
import ru.newclient.module.ModuleCategory;

public class HudModule extends Module {
    public HudModule() {
        super("Hud", "Client HUD: watermark, coordinates and module list", ModuleCategory.RENDER);
    }
}
