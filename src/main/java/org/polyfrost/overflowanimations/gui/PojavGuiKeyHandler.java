package org.polyfrost.overflowanimations.gui;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.input.Keyboard;

public class PojavGuiKeyHandler {
    private boolean wasDown = false;

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        boolean down = Keyboard.isKeyDown(Keyboard.KEY_RSHIFT);
        if (down && !wasDown && Minecraft.getMinecraft().currentScreen == null) {
            Minecraft.getMinecraft().displayGuiScreen(new PojavAnimationsGui());
        }
        wasDown = down;
    }
}
