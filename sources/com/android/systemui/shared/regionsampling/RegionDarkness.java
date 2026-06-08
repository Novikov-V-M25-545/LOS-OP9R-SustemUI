package com.android.systemui.shared.regionsampling;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RegionDarkness {
    public static final /* synthetic */ RegionDarkness[] $VALUES;
    public static final RegionDarkness DARK;
    public static final RegionDarkness DEFAULT;
    public static final RegionDarkness LIGHT;
    private final boolean isDark;

    static {
        RegionDarkness regionDarkness = new RegionDarkness(0, "DEFAULT", false);
        DEFAULT = regionDarkness;
        RegionDarkness regionDarkness2 = new RegionDarkness(1, "DARK", true);
        DARK = regionDarkness2;
        RegionDarkness regionDarkness3 = new RegionDarkness(2, "LIGHT", false);
        LIGHT = regionDarkness3;
        RegionDarkness[] regionDarknessArr = {regionDarkness, regionDarkness2, regionDarkness3};
        $VALUES = regionDarknessArr;
        EnumEntriesKt.enumEntries(regionDarknessArr);
    }

    public RegionDarkness(int i, String str, boolean z) {
        this.isDark = z;
    }

    public static RegionDarkness valueOf(String str) {
        return (RegionDarkness) Enum.valueOf(RegionDarkness.class, str);
    }

    public static RegionDarkness[] values() {
        return (RegionDarkness[]) $VALUES.clone();
    }

    public final boolean isDark() {
        return this.isDark;
    }
}
