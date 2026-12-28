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

        Module watermark = modules.get("Watermark");
        if (watermark != null && watermark.isEnabled()) {
            extractor.text(client.font, "NewClient", 2, 2, 0xFFFFFFFF);
        }

        Module crosshair = modules.get("Crosshair");
        if (crosshair != null && crosshair.isEnabled()) {
            int cx = client.getWindow().getGuiScaledWidth() / 2;
            int cy = client.getWindow().getGuiScaledHeight() / 2;
            extractor.fill(cx - 5, cy, cx - 2, cy + 1, 0xFFFFFFFF);
            extractor.fill(cx + 2, cy, cx + 5, cy + 1, 0xFFFFFFFF);
            extractor.fill(cx, cy - 5, cx + 1, cy - 2, 0xFFFFFFFF);
            extractor.fill(cx, cy + 2, cx + 1, cy + 5, 0xFFFFFFFF);
        }
    }
}
