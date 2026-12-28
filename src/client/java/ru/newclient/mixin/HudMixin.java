package ru.newclient.mixin;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.newclient.NewClient;
import ru.newclient.module.Module;
import ru.newclient.module.ModuleManager;
import ru.newclient.theme.ThemeColor;

@Mixin(Hud.class)
public abstract class HudMixin {
    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void newclient$drawHudElements(GuiGraphicsExtractor extractor, DeltaTracker deltaTracker, CallbackInfo ci) {
        if (NewClient.getInstance() == null) {
            return;
        }
        Hud hud = (Hud) (Object) this;
        Minecraft client = Minecraft.getInstance();
        if (client.player == null || hud.isHidden()) {
            return;
        }
        ModuleManager modules = NewClient.getInstance().getModuleManager();

        Module hudModule = modules.get("Hud");
        if (hudModule != null && hudModule.isEnabled()) {
            drawText(extractor, client, "DaunLeak", 4, 4, ThemeColor.HUD_ACCENT, true);
            String coords = String.format("XYZ: %.1f / %.1f / %.1f",
                    client.player.getX(), client.player.getY(), client.player.getZ());
            extractor.text(client.font, coords, 4, 16, ThemeColor.TEXT2);

            int guiWidth = client.getWindow().getGuiScaledWidth();
            int y = 4;
            for (Module module : modules.getModules()) {
                if (!module.isEnabled() || module == hudModule) {
                    continue;
                }
                String name = module.getName();
                extractor.text(client.font, name, guiWidth - 4 - client.font.width(name), y, ThemeColor.HUD_ACCENT);
                y += 12;
            }
        }

        Module crosshair = modules.get("Crosshair");
        if (crosshair != null && crosshair.isEnabled()) {
            int cx = client.getWindow().getGuiScaledWidth() / 2;
            int cy = client.getWindow().getGuiScaledHeight() / 2;
            extractor.fill(cx - 5, cy, cx - 2, cy + 1, ThemeColor.TEXT);
            extractor.fill(cx + 2, cy, cx + 5, cy + 1, ThemeColor.TEXT);
            extractor.fill(cx, cy - 5, cx + 1, cy - 2, ThemeColor.TEXT);
            extractor.fill(cx, cy + 2, cx + 1, cy + 5, ThemeColor.TEXT);
        }
    }

    private static void drawText(GuiGraphicsExtractor extractor, Minecraft client, String text, int x, int y, int color, boolean bold) {
        if (bold) {
            for (int ox = -1; ox <= 1; ox++) {
                for (int oy = -1; oy <= 1; oy++) {
                    extractor.text(client.font, text, x + ox, y + oy, color);
                }
            }
        } else {
            extractor.text(client.font, text, x, y, color);
        }
    }
}
