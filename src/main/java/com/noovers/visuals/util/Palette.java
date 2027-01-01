package com.noovers.visuals.util;

public final class Palette {
    private Palette() {}

    public static final int BG_BASE    = 0xFF080B10;
    public static final int BG_PANEL   = 0xFF0E131C;
    public static final int BG_CARD    = 0xFF141B27;
    public static final int BG_HOVER   = 0xFF1C2636;

    public static final int BLUE       = 0xFF3B82F6;
    public static final int BLUE_LIGHT = 0xFF60A5FA;
    public static final int BLUE_GLOW  = 0xFF93C5FD;
    public static final int BLUE_DEEP  = 0xFF1D4ED8;

    public static final int TEXT       = 0xFFE8EEF7;
    public static final int TEXT_DIM   = 0xFF7C8AA0;
    public static final int TEXT_MUTED = 0xFF4A5568;

    public static final int SUCCESS    = 0xFF34D399;
    public static final int WARNING    = 0xFFFBBF24;
    public static final int DANGER     = 0xFFF87171;

    public static int withAlpha(int color, int alpha) {
        return (alpha << 24) | (color & 0x00FFFFFF);
    }
}
