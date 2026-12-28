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

@Mixin(Hud.class)
public abstract class HudMixin {
    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void newclient$drawWatermark(GuiGraphicsExtractor extractor, DeltaTracker deltaTracker, CallbackInfo ci) {
        if (NewClient.getInstance() == null) {
            return;
        }
        Module watermark = NewClient.getInstance().getModuleManager().get("Watermark");
        if (watermark == null || !watermark.isEnabled()) {
            return;
        }
        Hud hud = (Hud) (Object) this;
        Minecraft client = Minecraft.getInstance();
        if (client.player == null || hud.isHidden()) {
            return;
        }
        extractor.text(client.font, "NewClient", 2, 2, 0xFFFFFFFF);
    }
}
