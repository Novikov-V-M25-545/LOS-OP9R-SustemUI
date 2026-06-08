package com.android.systemui.battery.unified;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ColorProfile {
    public static final /* synthetic */ ColorProfile[] $VALUES;
    public static final ColorProfile Active;
    public static final ColorProfile Error;
    public static final ColorProfile None;
    public static final ColorProfile Warning;

    static {
        ColorProfile colorProfile = new ColorProfile("None", 0);
        None = colorProfile;
        ColorProfile colorProfile2 = new ColorProfile("Active", 1);
        Active = colorProfile2;
        ColorProfile colorProfile3 = new ColorProfile("Warning", 2);
        Warning = colorProfile3;
        ColorProfile colorProfile4 = new ColorProfile("Error", 3);
        Error = colorProfile4;
        ColorProfile[] colorProfileArr = {colorProfile, colorProfile2, colorProfile3, colorProfile4};
        $VALUES = colorProfileArr;
        EnumEntriesKt.enumEntries(colorProfileArr);
    }

    public static ColorProfile valueOf(String str) {
        return (ColorProfile) Enum.valueOf(ColorProfile.class, str);
    }

    public static ColorProfile[] values() {
        return (ColorProfile[]) $VALUES.clone();
    }
}
