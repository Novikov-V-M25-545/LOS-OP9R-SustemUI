package com.android.systemui.dreams.shared.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WhenToDream {
    public static final /* synthetic */ WhenToDream[] $VALUES;
    public static final WhenToDream NEVER;
    public static final WhenToDream WHILE_CHARGING;
    public static final WhenToDream WHILE_DOCKED;
    public static final WhenToDream WHILE_POSTURED;

    static {
        WhenToDream whenToDream = new WhenToDream("NEVER", 0);
        NEVER = whenToDream;
        WhenToDream whenToDream2 = new WhenToDream("WHILE_CHARGING", 1);
        WHILE_CHARGING = whenToDream2;
        WhenToDream whenToDream3 = new WhenToDream("WHILE_DOCKED", 2);
        WHILE_DOCKED = whenToDream3;
        WhenToDream whenToDream4 = new WhenToDream("WHILE_POSTURED", 3);
        WHILE_POSTURED = whenToDream4;
        WhenToDream[] whenToDreamArr = {whenToDream, whenToDream2, whenToDream3, whenToDream4};
        $VALUES = whenToDreamArr;
        EnumEntriesKt.enumEntries(whenToDreamArr);
    }

    public static WhenToDream valueOf(String str) {
        return (WhenToDream) Enum.valueOf(WhenToDream.class, str);
    }

    public static WhenToDream[] values() {
        return (WhenToDream[]) $VALUES.clone();
    }
}
