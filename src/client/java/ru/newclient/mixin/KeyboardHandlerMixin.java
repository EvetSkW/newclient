package ru.newclient.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.newclient.clickgui.ClickGui;
import ru.newclient.clickgui.ClickGuiScreen;

@Mixin(KeyboardHandler.class)
public abstract class KeyboardHandlerMixin {
    @Inject(method = "keyPress", at = @At("HEAD"))
    private void newclient$openClickGui(long window, int action, KeyEvent event, CallbackInfo ci) {
        if (action != 1) { // GLFW press only, not release/repeat
            return;
        }
        Minecraft client = Minecraft.getInstance();
        if (client.player == null || client.gui.screen() != null) {
            return;
        }
        if (InputConstants.getKey(event).getValue() == ClickGui.OPEN_KEY) {
            client.gui.setScreen(new ClickGuiScreen());
        }
    }
}
