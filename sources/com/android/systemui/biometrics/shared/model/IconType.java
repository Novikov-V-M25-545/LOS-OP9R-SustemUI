package com.android.systemui.biometrics.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IconType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IconType[] $VALUES;

    static {
        IconType[] iconTypeArr = {new IconType("PASSWORD", 0), new IconType("QR_CODE", 1), new IconType("ACCOUNT", 2), new IconType("GENERIC", 3), new IconType("SETTING", 4)};
        $VALUES = iconTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iconTypeArr);
    }

    public static IconType valueOf(String str) {
        return (IconType) Enum.valueOf(IconType.class, str);
    }

    public static IconType[] values() {
        return (IconType[]) $VALUES.clone();
    }
}
