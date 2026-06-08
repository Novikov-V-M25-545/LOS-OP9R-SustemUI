package com.android.systemui.biometrics.ui.viewmodel;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FingerprintStartMode {
    public static final /* synthetic */ FingerprintStartMode[] $VALUES;
    public static final FingerprintStartMode Delayed;
    public static final FingerprintStartMode Normal;
    public static final FingerprintStartMode Pending;

    static {
        FingerprintStartMode fingerprintStartMode = new FingerprintStartMode("Pending", 0);
        Pending = fingerprintStartMode;
        FingerprintStartMode fingerprintStartMode2 = new FingerprintStartMode("Normal", 1);
        Normal = fingerprintStartMode2;
        FingerprintStartMode fingerprintStartMode3 = new FingerprintStartMode("Delayed", 2);
        Delayed = fingerprintStartMode3;
        FingerprintStartMode[] fingerprintStartModeArr = {fingerprintStartMode, fingerprintStartMode2, fingerprintStartMode3};
        $VALUES = fingerprintStartModeArr;
        EnumEntriesKt.enumEntries(fingerprintStartModeArr);
    }

    public static FingerprintStartMode valueOf(String str) {
        return (FingerprintStartMode) Enum.valueOf(FingerprintStartMode.class, str);
    }

    public static FingerprintStartMode[] values() {
        return (FingerprintStartMode[]) $VALUES.clone();
    }
}
