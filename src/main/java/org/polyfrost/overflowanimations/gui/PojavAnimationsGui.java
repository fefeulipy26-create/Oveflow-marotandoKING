package org.polyfrost.overflowanimations.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import org.polyfrost.overflowanimations.config.OldAnimationsSettings;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/** Lightweight Minecraft-native settings screen for Android/Pojav. */
public class PojavAnimationsGui extends GuiScreen {
    private final List<GuiButton> optionButtons = new ArrayList<GuiButton>();
    private static final String[] NAMES = {
        "Enable OverflowAnimations", "2D Dropped Items", "1.7 Item Sprite Colors",
        "Remove Glint From Sprites", "Rotation Fix", "Smooth Sneaking",
        "Longer Unsneak", "Smooth Model Sneak", "Block-Hitting Animation",
        "Punching During Usage", "Punching Particles", "First-Person Item Positions",
        "Third-Person Item Positions", "Fishing Rod Position", "Old Projectiles",
        "Third-Person Block Position", "Old Enchantment Glint", "GUI Enchantment Glint",
        "Modern Movement", "Modern View Bobbing", "Old XP Orb Position",
        "Old Pickup Position", "No Hurt Camera"
    };

    @Override
    public void initGui() {
        buttonList.clear();
        optionButtons.clear();
        int top = 34;
        int rowHeight = 22;
        int columns = 2;
        int columnWidth = Math.max(150, (width - 30) / columns);
        for (int i = 0; i < NAMES.length; i++) {
            int col = i % columns;
            int row = i / columns;
            GuiButton button = new GuiButton(i, 10 + col * (columnWidth + 8),
                    top + row * rowHeight, columnWidth, 20, label(i));
            buttonList.add(button);
            optionButtons.add(button);
        }
        int rows = (NAMES.length + 1) / 2;
        buttonList.add(new GuiButton(1000, width / 2 - 75, top + rows * rowHeight + 5, 150, 20, "Fechar"));
    }

    private boolean value(int id) {
        switch (id) {
            case 0: return OldAnimationsSettings.INSTANCE.enabled;
            case 1: return OldAnimationsSettings.itemSprites;
            case 2: return OldAnimationsSettings.itemSpritesColor;
            case 3: return OldAnimationsSettings.spritesGlint;
            case 4: return OldAnimationsSettings.rotationFix;
            case 5: return OldAnimationsSettings.smoothSneaking;
            case 6: return OldAnimationsSettings.longerUnsneak;
            case 7: return OldAnimationsSettings.smoothModelSneak;
            case 8: return OldAnimationsSettings.oldBlockhitting;
            case 9: return OldAnimationsSettings.punching;
            case 10: return OldAnimationsSettings.punchingParticles;
            case 11: return OldAnimationsSettings.firstTransformations;
            case 12: return OldAnimationsSettings.thirdTransformations;
            case 13: return OldAnimationsSettings.fishingRodPosition;
            case 14: return OldAnimationsSettings.oldProjectiles;
            case 15: return OldAnimationsSettings.thirdPersonBlock;
            case 16: return OldAnimationsSettings.enchantmentGlint;
            case 17: return OldAnimationsSettings.enchantmentGlintGui;
            case 18: return OldAnimationsSettings.modernMovement;
            case 19: return OldAnimationsSettings.modernBobbing;
            case 20: return OldAnimationsSettings.oldXPOrbs;
            case 21: return OldAnimationsSettings.oldPickup;
            case 22: return OldAnimationsSettings.noHurtCam;
            default: return false;
        }
    }

    private String label(int id) {
        return NAMES[id] + ": " + (value(id) ? "ON" : "OFF");
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (!button.enabled) return;
        if (button.id == 1000) {
            mc.displayGuiScreen(null);
            return;
        }
        switch (button.id) {
            case 0: OldAnimationsSettings.INSTANCE.enabled = !OldAnimationsSettings.INSTANCE.enabled; break;
            case 1: OldAnimationsSettings.itemSprites = !OldAnimationsSettings.itemSprites; break;
            case 2: OldAnimationsSettings.itemSpritesColor = !OldAnimationsSettings.itemSpritesColor; break;
            case 3: OldAnimationsSettings.spritesGlint = !OldAnimationsSettings.spritesGlint; break;
            case 4: OldAnimationsSettings.rotationFix = !OldAnimationsSettings.rotationFix; break;
            case 5: OldAnimationsSettings.smoothSneaking = !OldAnimationsSettings.smoothSneaking; break;
            case 6: OldAnimationsSettings.longerUnsneak = !OldAnimationsSettings.longerUnsneak; break;
            case 7: OldAnimationsSettings.smoothModelSneak = !OldAnimationsSettings.smoothModelSneak; break;
            case 8: OldAnimationsSettings.oldBlockhitting = !OldAnimationsSettings.oldBlockhitting; break;
            case 9: OldAnimationsSettings.punching = !OldAnimationsSettings.punching; break;
            case 10: OldAnimationsSettings.punchingParticles = !OldAnimationsSettings.punchingParticles; break;
            case 11: OldAnimationsSettings.firstTransformations = !OldAnimationsSettings.firstTransformations; break;
            case 12: OldAnimationsSettings.thirdTransformations = !OldAnimationsSettings.thirdTransformations; break;
            case 13: OldAnimationsSettings.fishingRodPosition = !OldAnimationsSettings.fishingRodPosition; break;
            case 14: OldAnimationsSettings.oldProjectiles = !OldAnimationsSettings.oldProjectiles; break;
            case 15: OldAnimationsSettings.thirdPersonBlock = !OldAnimationsSettings.thirdPersonBlock; break;
            case 16: OldAnimationsSettings.enchantmentGlint = !OldAnimationsSettings.enchantmentGlint; break;
            case 17: OldAnimationsSettings.enchantmentGlintGui = !OldAnimationsSettings.enchantmentGlintGui; break;
            case 18: OldAnimationsSettings.modernMovement = !OldAnimationsSettings.modernMovement; break;
            case 19: OldAnimationsSettings.modernBobbing = !OldAnimationsSettings.modernBobbing; break;
            case 20: OldAnimationsSettings.oldXPOrbs = !OldAnimationsSettings.oldXPOrbs; break;
            case 21: OldAnimationsSettings.oldPickup = !OldAnimationsSettings.oldPickup; break;
            case 22: OldAnimationsSettings.noHurtCam = !OldAnimationsSettings.noHurtCam; break;
        }
        OldAnimationsSettings.INSTANCE.save();
        button.displayString = label(button.id);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawCenteredString(fontRendererObj, "OverflowAnimations | Pojav Settings", width / 2, 12, 0xFFFFFF);
        drawCenteredString(fontRendererObj, "Right Shift abre esta tela. Alteracoes sao salvas automaticamente.", width / 2, 23, 0xAAAAAA);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
