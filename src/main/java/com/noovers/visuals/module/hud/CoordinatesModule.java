package com.noovers.visuals.module.hud;

import com.noovers.visuals.module.Category;
import com.noovers.visuals.module.Module;
import com.noovers.visuals.util.Palette;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.DeltaTracker;

public class CoordinatesModule extends Module {
    public CoordinatesModule() {
        super("Coordinates", "Координаты и направление", Category.HUD);
    }

    @Override
    public void renderHud(GuiGraphics ctx, DeltaTracker tick) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        var p = mc.player;
        String dir = switch (p.getDirection()) {
            case NORTH -> "N";
            case SOUTH -> "S";
            case EAST  -> "E";
            case WEST  -> "W";
            default    -> "";
        };
        String text = String.format("XYZ: %.1f / %.1f / %.1f  %s",
                p.getX(), p.getY(), p.getZ(), dir);

        int sw = mc.getWindow().getGuiScaledWidth();
        int w = mc.font.width(text) + 12;
        int x = sw - w - 8;
        int y = 8;

        ctx.fill(x, y, x + w, y + 14, Palette.BG_PANEL);
        ctx.renderOutline(x, y, w, 14, Palette.BLUE);
        ctx.drawString(mc.font, text, x + 6, y + 3, Palette.TEXT, true);
    }
}
