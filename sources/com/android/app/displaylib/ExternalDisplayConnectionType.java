package com.android.app.displaylib;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExternalDisplayConnectionType {
    public static final /* synthetic */ ExternalDisplayConnectionType[] $VALUES;
    public static final ExternalDisplayConnectionType DESKTOP;
    public static final ExternalDisplayConnectionType MIRROR;
    public static final ExternalDisplayConnectionType NOT_SPECIFIED;
    private final int preference;

    static {
        ExternalDisplayConnectionType externalDisplayConnectionType = new ExternalDisplayConnectionType("NOT_SPECIFIED", 0, 0);
        NOT_SPECIFIED = externalDisplayConnectionType;
        ExternalDisplayConnectionType externalDisplayConnectionType2 = new ExternalDisplayConnectionType("DESKTOP", 1, 1);
        DESKTOP = externalDisplayConnectionType2;
        ExternalDisplayConnectionType externalDisplayConnectionType3 = new ExternalDisplayConnectionType("MIRROR", 2, 2);
        MIRROR = externalDisplayConnectionType3;
        ExternalDisplayConnectionType[] externalDisplayConnectionTypeArr = {externalDisplayConnectionType, externalDisplayConnectionType2, externalDisplayConnectionType3};
        $VALUES = externalDisplayConnectionTypeArr;
        EnumEntriesKt.enumEntries(externalDisplayConnectionTypeArr);
    }

    public ExternalDisplayConnectionType(String str, int i, int i2) {
        this.preference = i2;
    }

    public static ExternalDisplayConnectionType valueOf(String str) {
        return (ExternalDisplayConnectionType) Enum.valueOf(ExternalDisplayConnectionType.class, str);
    }

    public static ExternalDisplayConnectionType[] values() {
        return (ExternalDisplayConnectionType[]) $VALUES.clone();
    }

    public final int getPreference() {
        return this.preference;
    }
}
