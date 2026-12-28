package ru.newclient.clickgui;

import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import ru.newclient.NewClient;
import ru.newclient.module.Module;

import java.util.List;

public class ClickGuiScreen extends Screen {
    public ClickGuiScreen() {
        super(Component.literal("ClickGUI"));
    }

    @Override
    protected void init() {
        rebuildButtons();
    }

    private void rebuildButtons() {
        clearWidgets();
        List<Module> modules = NewClient.getInstance().getModuleManager().getModules();
        int y = 40;
        for (Module module : modules) {
            Button button = Button.builder(buttonText(module), pressed -> {
                module.toggle();
                pressed.setMessage(buttonText(module));
            }).bounds(width / 2 - 100, y, 200, 20).build();
            addRenderableWidget(button);
            y += 24;
        }
    }

    private static Component buttonText(Module module) {
        return Component.literal(module.getCategory().getDisplayName() + " | " + module.getName()
                + (module.isEnabled() ? " [ON]" : " [OFF]"));
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor extractor, int mouseX, int mouseY, float delta) {
        extractor.fill(0, 0, width, height, 0xC0101418);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor extractor, int mouseX, int mouseY, float delta) {
        super.extractRenderState(extractor, mouseX, mouseY, delta);
        extractor.text(font, "ClickGUI", width / 2 - 25, 15, 0xFFFFFF);
        extractor.text(font, "RightShift / Esc - close", width / 2 - 60, height - 20, 0xAAAAAA);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (KeyMappingHelper.isActiveAndMatches(ClickGui.getKeyMapping(), event)) {
            onClose();
            return true;
        }
        return super.keyPressed(event);
    }
}
