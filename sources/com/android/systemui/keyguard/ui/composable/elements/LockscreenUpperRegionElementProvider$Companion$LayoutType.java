package com.android.systemui.keyguard.ui.composable.elements;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LockscreenUpperRegionElementProvider$Companion$LayoutType {
    public static final /* synthetic */ LockscreenUpperRegionElementProvider$Companion$LayoutType[] $VALUES;
    public static final LockscreenUpperRegionElementProvider$Companion$LayoutType NARROW;
    public static final LockscreenUpperRegionElementProvider$Companion$LayoutType WIDE;

    static {
        LockscreenUpperRegionElementProvider$Companion$LayoutType lockscreenUpperRegionElementProvider$Companion$LayoutType = new LockscreenUpperRegionElementProvider$Companion$LayoutType("WIDE", 0);
        WIDE = lockscreenUpperRegionElementProvider$Companion$LayoutType;
        LockscreenUpperRegionElementProvider$Companion$LayoutType lockscreenUpperRegionElementProvider$Companion$LayoutType2 = new LockscreenUpperRegionElementProvider$Companion$LayoutType("NARROW", 1);
        NARROW = lockscreenUpperRegionElementProvider$Companion$LayoutType2;
        LockscreenUpperRegionElementProvider$Companion$LayoutType[] lockscreenUpperRegionElementProvider$Companion$LayoutTypeArr = {lockscreenUpperRegionElementProvider$Companion$LayoutType, lockscreenUpperRegionElementProvider$Companion$LayoutType2};
        $VALUES = lockscreenUpperRegionElementProvider$Companion$LayoutTypeArr;
        EnumEntriesKt.enumEntries(lockscreenUpperRegionElementProvider$Companion$LayoutTypeArr);
    }

    public static LockscreenUpperRegionElementProvider$Companion$LayoutType valueOf(String str) {
        return (LockscreenUpperRegionElementProvider$Companion$LayoutType) Enum.valueOf(LockscreenUpperRegionElementProvider$Companion$LayoutType.class, str);
    }

    public static LockscreenUpperRegionElementProvider$Companion$LayoutType[] values() {
        return (LockscreenUpperRegionElementProvider$Companion$LayoutType[]) $VALUES.clone();
    }
}
