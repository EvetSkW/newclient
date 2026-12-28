package ru.newclient.mixin;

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
        if (action != 1) { // press only, not release/repeat
            return;
        }
        Minecraft client = Minecraft.getInstance();
        if (client.player == null || client.gui.screen() != null) {
            return;
        }
        if (event.key() == ClickGui.OPEN_KEY) {
            NewClient.LOGGER.info("Opening ClickGUI");
            client.gui.setScreen(new ClickGuiScreen());
        }
    }
}
