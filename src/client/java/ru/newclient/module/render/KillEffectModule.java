package ru.newclient.module.render;

import ru.newclient.module.Module;
import ru.newclient.module.ModuleCategory;

public class KillEffectModule extends Module {
    public KillEffectModule() {
        super("KillEffect", "Sends a chat message when you kill an entity", ModuleCategory.RENDER);
    }
}
