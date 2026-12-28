package ru.newclient.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.newclient.NewClient;
import ru.newclient.clickgui.ClickGui;
import ru.newclient.clickgui.ClickGuiScreen;

@Mixin(KeyboardHandler.class)
public abstract class KeyboardHandlerMixin {
    @Inject(method = "keyPress", at = @At("HEAD"))
    private void newclient$openClickGui(long window, int action, KeyEvent event, CallbackInfo ci) {
        Minecraft client = Minecraft.getInstance();
        int keyValue = InputConstants.getKey(event).getValue();
        if (action == 1) {
            NewClient.LOGGER.info("[debug] key press: key={}, keycode={}, keyValue={}, screen={}",
                    event.key(), event.keycode(), keyValue, client.gui.screen());
        }
        if (action != 1) { // GLFW press only, not release/repeat
            return;
        }
        if (client.player == null || client.gui.screen() != null) {
            return;
        }
        if (keyValue == ClickGui.OPEN_KEY) {
            NewClient.LOGGER.info("[debug] opening ClickGUI");
            client.gui.setScreen(new ClickGuiScreen());
        }
    }
}
