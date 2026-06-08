package com.android.systemui.biometrics.shared.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LockoutMode {
    public static final /* synthetic */ LockoutMode[] $VALUES;
    public static final LockoutMode NONE;
    public static final LockoutMode PERMANENT;
    public static final LockoutMode TIMED;

    static {
        LockoutMode lockoutMode = new LockoutMode("NONE", 0);
        NONE = lockoutMode;
        LockoutMode lockoutMode2 = new LockoutMode("TIMED", 1);
        TIMED = lockoutMode2;
        LockoutMode lockoutMode3 = new LockoutMode("PERMANENT", 2);
        PERMANENT = lockoutMode3;
        LockoutMode[] lockoutModeArr = {lockoutMode, lockoutMode2, lockoutMode3};
        $VALUES = lockoutModeArr;
        EnumEntriesKt.enumEntries(lockoutModeArr);
    }

    public static LockoutMode valueOf(String str) {
        return (LockoutMode) Enum.valueOf(LockoutMode.class, str);
    }

    public static LockoutMode[] values() {
        return (LockoutMode[]) $VALUES.clone();
    }
}
