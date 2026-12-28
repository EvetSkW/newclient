package ru.newclient.module.misc;

import ru.newclient.NewClient;
import ru.newclient.module.Module;
import ru.newclient.module.ModuleCategory;

import java.util.ArrayList;
import java.util.List;

public class UnHookModule extends Module {
    public static boolean unhooked = false;

    private final List<Module> savedModules = new ArrayList<>();

    public UnHookModule() {
        super("UnHook", "Disables all client modules and restores the vanilla title screen", ModuleCategory.MISC);
    }

    @Override
    protected void onEnable() {
        unhooked = true;
        savedModules.clear();
        for (Module module : NewClient.getInstance().getModuleManager().getModules()) {
            if (module == this) {
                continue;
            }
            if (module.isEnabled()) {
                savedModules.add(module);
                module.setEnabled(false);
            }
        }
        sendMessage("[NewClient] UnHook enabled: all modules disabled");
    }

    @Override
    protected void onDisable() {
        unhooked = false;
        for (Module module : savedModules) {
            module.setEnabled(true);
        }
        savedModules.clear();
        sendMessage("[NewClient] UnHook disabled: modules restored");
    }
}
