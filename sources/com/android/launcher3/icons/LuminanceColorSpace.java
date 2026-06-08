package com.android.launcher3.icons;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LuminanceColorSpace {
    public static final /* synthetic */ LuminanceColorSpace[] $VALUES;
    public static final LuminanceColorSpace LAB = null;

    static {
        LuminanceColorSpace[] luminanceColorSpaceArr = {new LuminanceColorSpace("HSL", 0), new LuminanceColorSpace("LAB", 1)};
        $VALUES = luminanceColorSpaceArr;
        EnumEntriesKt.enumEntries(luminanceColorSpaceArr);
    }

    public static LuminanceColorSpace valueOf(String str) {
        return (LuminanceColorSpace) Enum.valueOf(LuminanceColorSpace.class, str);
    }

    public static LuminanceColorSpace[] values() {
        return (LuminanceColorSpace[]) $VALUES.clone();
    }
}
