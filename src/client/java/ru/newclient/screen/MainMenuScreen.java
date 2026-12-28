package ru.newclient.screen;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.network.chat.Component;

public class MainMenuScreen extends Screen {
    public MainMenuScreen() {
        super(Component.literal("NewClient"));
    }

    @Override
    protected void init() {
        int buttonWidth = 200;
        int x = width / 2 - buttonWidth / 2;
        int y = height / 2 - 36;

        addRenderableWidget(Button.builder(Component.literal("Singleplayer"),
                        button -> minecraft.gui.setScreen(new SelectWorldScreen(this)))
                .bounds(x, y, buttonWidth, 20).build());
        y += 24;
        addRenderableWidget(Button.builder(Component.literal("Multiplayer"),
                        button -> minecraft.gui.setScreen(new JoinMultiplayerScreen(this)))
                .bounds(x, y, buttonWidth, 20).build());
        y += 24;
        addRenderableWidget(Button.builder(Component.literal("Options..."),
                        button -> minecraft.gui.setScreen(new OptionsScreen(this, minecraft.options)))
                .bounds(x, y, buttonWidth, 20).build());
        y += 24;
        addRenderableWidget(Button.builder(Component.literal("Quit Game"),
                        button -> minecraft.stop())
                .bounds(x, y, buttonWidth, 20).build());
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor extractor, int mouseX, int mouseY, float delta) {
        extractor.fill(0, 0, width, height, 0xFF101418);
        extractor.fill(0, height / 2 - 60, width, height / 2 - 58, 0xFF3B82F6);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor extractor, int mouseX, int mouseY, float delta) {
        super.extractRenderState(extractor, mouseX, mouseY, delta);
        extractor.text(font, "NewClient", width / 2 - 30, height / 2 - 100, 0xFFFFFF);
        extractor.text(font, "Minecraft 26.3 - Fabric", width / 2 - 60, height - 20, 0xAAAAAA);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
