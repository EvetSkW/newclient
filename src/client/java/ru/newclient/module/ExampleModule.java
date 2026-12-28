package ru.newclient.module;

public class ExampleModule extends Module {
    public ExampleModule() {
        super("Example", "Example toggle module", ModuleCategory.MISC);
    }

    @Override
    protected void onEnable() {
        sendMessage("[NewClient] Example enabled");
    }

    @Override
    protected void onDisable() {
        sendMessage("[NewClient] Example disabled");
    }
}
