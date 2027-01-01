package com.noovers.visuals.module;

import com.noovers.visuals.module.hud.CoordinatesModule;
import com.noovers.visuals.module.hud.WatermarkModule;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.DeltaTracker;

import java.util.ArrayList;
import java.util.List;

public final class ModuleManager {
    private ModuleManager() {}

    private static final List<Module> MODULES = new ArrayList<>();

    public static void init() {
        MODULES.clear();
        MODULES.add(new WatermarkModule());
        MODULES.add(new CoordinatesModule());
        MODULES.forEach(m -> m.setEnabled(true));
    }

    public static List<Module> getModules() { return MODULES; }

    public static void tick() {
        for (Module m : MODULES) if (m.isEnabled()) m.onTick();
    }

    public static void renderHud(GuiGraphics ctx, DeltaTracker tick) {
        for (Module m : MODULES) if (m.isEnabled()) m.renderHud(ctx, tick);
    }
}
