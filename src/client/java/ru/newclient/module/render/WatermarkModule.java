package ru.newclient.module.render;

import ru.newclient.module.Module;
import ru.newclient.module.ModuleCategory;

public class WatermarkModule extends Module {
    public WatermarkModule() {
        super("Watermark", "Shows the client name in the corner of the screen", ModuleCategory.RENDER);
    }
}
