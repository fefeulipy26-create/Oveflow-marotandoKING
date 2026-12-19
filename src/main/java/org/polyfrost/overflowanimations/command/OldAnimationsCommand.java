package org.polyfrost.overflowanimations.command;

import cc.polyfrost.oneconfig.utils.commands.annotations.Command;
import cc.polyfrost.oneconfig.utils.commands.annotations.Main;
import net.minecraftforge.common.MinecraftForge;
import org.polyfrost.overflowanimations.gui.PojavAnimationsGui;
import org.polyfrost.overflowanimations.gui.PojavGuiKeyHandler;
import net.minecraft.client.Minecraft;

@Command(value = "overflowanimations", aliases = {"oam", "oldanimations", "animations"}, description = "Overflow Animations")
public class OldAnimationsCommand {
    public OldAnimationsCommand() {
        MinecraftForge.EVENT_BUS.register(new PojavGuiKeyHandler());
    }

    @Main
    public void handle() {
        Minecraft.getMinecraft().displayGuiScreen(new PojavAnimationsGui());
    }
}
