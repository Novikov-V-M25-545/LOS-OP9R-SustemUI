package com.android.systemui.keyguard.data.repository;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricType {
    public static final /* synthetic */ BiometricType[] $VALUES;
    public static final BiometricType FACE;
    public static final BiometricType OTHER_FINGERPRINT;
    public static final BiometricType REAR_FINGERPRINT;
    public static final BiometricType SIDE_FINGERPRINT;
    public static final BiometricType UNDER_DISPLAY_FINGERPRINT;
    public static final BiometricType UNKNOWN;
    private final boolean isFingerprint;

    static {
        BiometricType biometricType = new BiometricType(0, "UNKNOWN", false);
        UNKNOWN = biometricType;
        BiometricType biometricType2 = new BiometricType(1, "REAR_FINGERPRINT", true);
        REAR_FINGERPRINT = biometricType2;
        BiometricType biometricType3 = new BiometricType(2, "UNDER_DISPLAY_FINGERPRINT", true);
        UNDER_DISPLAY_FINGERPRINT = biometricType3;
        BiometricType biometricType4 = new BiometricType(3, "SIDE_FINGERPRINT", true);
        SIDE_FINGERPRINT = biometricType4;
        BiometricType biometricType5 = new BiometricType(4, "OTHER_FINGERPRINT", true);
        OTHER_FINGERPRINT = biometricType5;
        BiometricType biometricType6 = new BiometricType(5, "FACE", false);
        FACE = biometricType6;
        BiometricType[] biometricTypeArr = {biometricType, biometricType2, biometricType3, biometricType4, biometricType5, biometricType6};
        $VALUES = biometricTypeArr;
        EnumEntriesKt.enumEntries(biometricTypeArr);
    }

    public BiometricType(int i, String str, boolean z) {
        this.isFingerprint = z;
    }

    public static BiometricType valueOf(String str) {
        return (BiometricType) Enum.valueOf(BiometricType.class, str);
    }

    public static BiometricType[] values() {
        return (BiometricType[]) $VALUES.clone();
    }

    public final boolean isFingerprint() {
        return this.isFingerprint;
    }
}
