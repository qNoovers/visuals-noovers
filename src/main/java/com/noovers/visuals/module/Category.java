package com.noovers.visuals.module;

public enum Category {
    HUD("HUD"),
    VISUAL("Visual"),
    MISC("Misc");

    public final String displayName;
    Category(String displayName) { this.displayName = displayName; }
}
