package ru.newclient.screen;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import ru.newclient.theme.ThemeColor;

import java.util.ArrayList;
import java.util.List;

public class MainMenuScreen extends Screen {
    private static final int BUTTON_WIDTH = 200;
    private static final int BUTTON_HEIGHT = 24;

    private record MenuButton(String label, Runnable action, int y) {
    }

    private final List<MenuButton> buttons = new ArrayList<>();

    public MainMenuScreen() {
        super(Component.literal("DaunLeak"));
    }

    private int buttonX() {
        return width / 2 - BUTTON_WIDTH / 2;
    }

    @Override
    protected void init() {
        buttons.clear();
        int y = height / 2 - 24;
        buttons.add(new MenuButton("Singleplayer", () -> minecraft.gui.setScreen(new SelectWorldScreen(this)), y));
        y += 32;
        buttons.add(new MenuButton("Multiplayer", () -> minecraft.gui.setScreen(new JoinMultiplayerScreen(this)), y));
        y += 32;
        buttons.add(new MenuButton("Options...", () -> minecraft.gui.setScreen(new OptionsScreen(this, minecraft.options)), y));
        y += 32;
        buttons.add(new MenuButton("Quit Game", () -> minecraft.stop(), y));
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor extractor, int mouseX, int mouseY, float delta) {
        extractor.fill(0, 0, width, height, ThemeColor.BACKGROUND);
        extractor.fill(0, height / 2 - 74, width, height / 2 - 72, ThemeColor.MENU_ACCENT_1);
        extractor.fill(0, height / 2 - 72, width, height / 2 - 71, ThemeColor.MENU_ACCENT_2);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor extractor, int mouseX, int mouseY, float delta) {
        super.extractRenderState(extractor, mouseX, mouseY, delta);

        String title = "DaunLeak";
        int titleX = width / 2 - font.width(title) / 2;
        int titleY = height / 2 - 130;
        for (int ox = -1; ox <= 1; ox++) {
            for (int oy = -1; oy <= 1; oy++) {
                extractor.text(font, title, titleX + ox, titleY + oy, ThemeColor.TEXT);
            }
        }
        String subtitle = "Minecraft 26.3 - Fabric";
        extractor.text(font, subtitle, width / 2 - font.width(subtitle) / 2, titleY + 14, ThemeColor.MENU_ACCENT_2);

        for (MenuButton button : buttons) {
            int x = buttonX();
            boolean hovered = mouseX >= x && mouseX <= x + BUTTON_WIDTH
                    && mouseY >= button.y() && mouseY <= button.y() + BUTTON_HEIGHT;
            extractor.fill(x, button.y(), x + BUTTON_WIDTH, button.y() + BUTTON_HEIGHT,
                    hovered ? ThemeColor.MENU_ACCENT_1 : ThemeColor.PANEL_BG);
            extractor.fill(x, button.y(), x + BUTTON_WIDTH, button.y() + 1,
                    hovered ? ThemeColor.TEXT : ThemeColor.MENU_ACCENT_2);
            extractor.text(font, button.label(), x + 10, button.y() + 8,
                    hovered ? ThemeColor.BACKGROUND : ThemeColor.TEXT);
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubled) {
        if (event.button() == 0) {
            for (MenuButton button : buttons) {
                if (event.x() >= buttonX() && event.x() <= buttonX() + BUTTON_WIDTH
                        && event.y() >= button.y() && event.y() <= button.y() + BUTTON_HEIGHT) {
                    button.action().run();
                    return true;
                }
            }
        }
        return super.mouseClicked(event, doubled);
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
