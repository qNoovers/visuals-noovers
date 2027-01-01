package com.noovers.visuals.module.hud;

import com.noovers.visuals.NooversVisuals;
import com.noovers.visuals.module.Category;
import com.noovers.visuals.module.Module;
import com.noovers.visuals.util.Palette;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.DeltaTracker;

public class WatermarkModule extends Module {
    public WatermarkModule() {
        super("Watermark", "Название мода в углу", Category.HUD);
    }

    @Override
    public void renderHud(GuiGraphics ctx, DeltaTracker tick) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        String text = NooversVisuals.MOD_NAME + " §7" + NooversVisuals.MOD_VERSION;
        int x = 8, y = 8;
        int w = mc.font.width(text) + 12;
        int h = 14;

        ctx.fill(x, y, x + w, y + h, Palette.BG_PANEL);
        ctx.renderOutline(x, y, w, h, Palette.BLUE);
        ctx.drawString(mc.font, text, x + 6, y + 3, Palette.TEXT, true);
    }
}
