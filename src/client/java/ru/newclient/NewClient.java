package ru.newclient;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.newclient.clickgui.ClickGui;
import ru.newclient.config.ConfigManager;
import ru.newclient.module.ExampleModule;
import ru.newclient.module.ModuleManager;
import ru.newclient.module.combat.AutoTotemModule;
import ru.newclient.module.combat.CriticalsModule;
import ru.newclient.module.combat.KillAuraModule;
import ru.newclient.module.combat.TriggerBotModule;
import ru.newclient.module.misc.UnHookModule;
import ru.newclient.module.movement.NoFallModule;
import ru.newclient.module.movement.SpiderModule;
import ru.newclient.module.movement.SprintModule;
import ru.newclient.module.player.LockSlotModule;
import ru.newclient.module.render.CrosshairModule;
import ru.newclient.module.render.FullbrightModule;
import ru.newclient.module.render.HudModule;
import ru.newclient.module.render.KillEffectModule;

public class NewClient implements ClientModInitializer {
    public static final String MOD_ID = "newclient";
    public static final String NAME = "NewClient";
    public static final Logger LOGGER = LoggerFactory.getLogger(NAME);

    private static NewClient instance;

    private ModuleManager moduleManager;
    private ConfigManager configManager;

    @Override
    public void onInitializeClient() {
        instance = this;

        moduleManager = new ModuleManager();
        moduleManager.register(new KillAuraModule());
        moduleManager.register(new TriggerBotModule());
        moduleManager.register(new CriticalsModule());
        moduleManager.register(new AutoTotemModule());
        moduleManager.register(new SprintModule());
        moduleManager.register(new NoFallModule());
        moduleManager.register(new SpiderModule());
        moduleManager.register(new HudModule());
        moduleManager.register(new FullbrightModule());
        moduleManager.register(new CrosshairModule());
        moduleManager.register(new KillEffectModule());
        moduleManager.register(new LockSlotModule());
        moduleManager.register(new ExampleModule());
        // UnHook goes last so config load restores module states correctly
        moduleManager.register(new UnHookModule());

        configManager = new ConfigManager();
        configManager.load();

        ClickGui.init();

        LOGGER.info("{} initialized", NAME);
    }

    public static NewClient getInstance() {
        return instance;
    }

    public ModuleManager getModuleManager() {
        return moduleManager;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }
}
