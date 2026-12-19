package org.polyfrost.overflowanimations.gui;

import net.minecraft.client.gui.GuiScreen;
import org.polyfrost.overflowanimations.config.OldAnimationsSettings;

import java.io.IOException;

/** Opaque, Minecraft-native settings screen for Android/Pojav. */
public class PojavAnimationsGui extends GuiScreen {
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

    private int left;
    private int right;
    private int top;
    private int rowHeight;

    @Override
    public void initGui() {
        left = 8;
        right = Math.max(left + 1, width - 8);
        top = 42;
        rowHeight = Math.max(13, Math.min(20, (height - 72) / 12));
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

    private void toggle(int id) {
        switch (id) {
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
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        // Avoid textured GuiButton/NanoVG paths: draw the complete UI with vanilla solid rectangles.
        drawRect(0, 0, width, height, 0xF0101010);
        drawRect(0, 0, width, 34, 0xFF202A38);
        drawCenteredString(fontRendererObj, "OverflowAnimations | Pojav", width / 2, 8, 0xFFFFFFFF);
        drawCenteredString(fontRendererObj, "Toque em uma opcao para alternar", width / 2, 21, 0xFFCCCCCC);

        int gap = 6;
        int colWidth = (width - 2 * left - gap) / 2;
        for (int i = 0; i < NAMES.length; i++) {
            int col = i % 2;
            int row = i / 2;
            int x1 = left + col * (colWidth + gap);
            int y1 = top + row * rowHeight;
            int x2 = x1 + colWidth;
            int y2 = y1 + rowHeight - 2;
            boolean on = value(i);
            int bg = on ? 0xFF24583B : 0xFF383838;
            drawRect(x1, y1, x2, y2, bg);
            drawRect(x1, y1, x1 + 2, y2, on ? 0xFF55DD88 : 0xFF777777);
            String label = fontRendererObj.trimStringToWidth(NAMES[i] + (on ? " [ON]" : " [OFF]"), colWidth - 10);
            int textY = y1 + Math.max(1, (rowHeight - 8) / 2);
            fontRendererObj.drawString(label, x1 + 6, textY, 0xFFFFFFFF);
        }

        int closeTop = Math.min(height - 22, top + 12 * rowHeight + 3);
        drawRect(width / 2 - 48, closeTop, width / 2 + 48, closeTop + 17, 0xFF633333);
        drawCenteredString(fontRendererObj, "FECHAR", width / 2, closeTop + 5, 0xFFFFFFFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        if (mouseButton == 0) {
            int gap = 6;
            int colWidth = (width - 2 * left - gap) / 2;
            for (int i = 0; i < NAMES.length; i++) {
                int col = i % 2;
                int row = i / 2;
                int x1 = left + col * (colWidth + gap);
                int y1 = top + row * rowHeight;
                if (mouseX >= x1 && mouseX <= x1 + colWidth && mouseY >= y1 && mouseY < y1 + rowHeight - 2) {
                    toggle(i);
                    return;
                }
            }
            int closeTop = Math.min(height - 22, top + 12 * rowHeight + 3);
            if (mouseX >= width / 2 - 48 && mouseX <= width / 2 + 48 && mouseY >= closeTop && mouseY <= closeTop + 17) {
                mc.displayGuiScreen(null);
                return;
            }
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
