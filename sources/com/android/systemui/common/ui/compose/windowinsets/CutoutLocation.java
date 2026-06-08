package com.android.systemui.common.ui.compose.windowinsets;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CutoutLocation {
    public static final /* synthetic */ CutoutLocation[] $VALUES;
    public static final CutoutLocation CENTER = null;
    public static final CutoutLocation LEFT = null;
    public static final CutoutLocation NONE;
    public static final CutoutLocation RIGHT = null;

    static {
        CutoutLocation cutoutLocation = new CutoutLocation("NONE", 0);
        NONE = cutoutLocation;
        CutoutLocation[] cutoutLocationArr = {cutoutLocation, new CutoutLocation("CENTER", 1), new CutoutLocation("LEFT", 2), new CutoutLocation("RIGHT", 3)};
        $VALUES = cutoutLocationArr;
        EnumEntriesKt.enumEntries(cutoutLocationArr);
    }

    public static CutoutLocation valueOf(String str) {
        return (CutoutLocation) Enum.valueOf(CutoutLocation.class, str);
    }

    public static CutoutLocation[] values() {
        return (CutoutLocation[]) $VALUES.clone();
    }
}
