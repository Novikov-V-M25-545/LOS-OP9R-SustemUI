package com.google.ux.material.libmonet.dynamiccolor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TonePolarity {
    public static final /* synthetic */ TonePolarity[] $VALUES;
    public static final TonePolarity DARKER;
    public static final TonePolarity LIGHTER;
    public static final TonePolarity NEARER;
    public static final TonePolarity RELATIVE_DARKER;
    public static final TonePolarity RELATIVE_LIGHTER;

    static {
        TonePolarity tonePolarity = new TonePolarity("DARKER", 0);
        DARKER = tonePolarity;
        TonePolarity tonePolarity2 = new TonePolarity("LIGHTER", 1);
        LIGHTER = tonePolarity2;
        TonePolarity tonePolarity3 = new TonePolarity("RELATIVE_DARKER", 2);
        RELATIVE_DARKER = tonePolarity3;
        TonePolarity tonePolarity4 = new TonePolarity("RELATIVE_LIGHTER", 3);
        RELATIVE_LIGHTER = tonePolarity4;
        TonePolarity tonePolarity5 = new TonePolarity("NEARER", 4);
        NEARER = tonePolarity5;
        $VALUES = new TonePolarity[]{tonePolarity, tonePolarity2, tonePolarity3, tonePolarity4, tonePolarity5, new TonePolarity("FARTHER", 5)};
    }

    public static TonePolarity valueOf(String str) {
        return (TonePolarity) Enum.valueOf(TonePolarity.class, str);
    }

    public static TonePolarity[] values() {
        return (TonePolarity[]) $VALUES.clone();
    }
}
