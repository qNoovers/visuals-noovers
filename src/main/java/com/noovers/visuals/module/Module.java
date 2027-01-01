package com.noovers.visuals.module;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.DeltaTracker;

public abstract class Module {
    public final String name;
    public final String description;
    public final Category category;
    private boolean enabled;

    protected Module(String name, String description, Category category) {
        this.name = name;
        this.description = description;
        this.category = category;
    }

    public boolean isEnabled() { return enabled; }

    public void setEnabled(boolean enabled) {
        if (this.enabled == enabled) return;
        this.enabled = enabled;
        if (enabled) onEnable(); else onDisable();
    }

    public void toggle() { setEnabled(!enabled); }

    protected void onEnable() {}
    protected void onDisable() {}
    public void onTick() {}
    public void renderHud(GuiGraphics ctx, DeltaTracker tick) {}
}
