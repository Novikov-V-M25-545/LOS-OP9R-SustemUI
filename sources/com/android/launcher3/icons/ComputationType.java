package com.android.launcher3.icons;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComputationType {
    public static final /* synthetic */ ComputationType[] $VALUES;
    public static final ComputationType AVERAGE;
    public static final ComputationType SPREAD;

    static {
        ComputationType computationType = new ComputationType("MEDIAN", 0);
        ComputationType computationType2 = new ComputationType("AVERAGE", 1);
        AVERAGE = computationType2;
        ComputationType computationType3 = new ComputationType("SPREAD", 2);
        SPREAD = computationType3;
        ComputationType[] computationTypeArr = {computationType, computationType2, computationType3};
        $VALUES = computationTypeArr;
        EnumEntriesKt.enumEntries(computationTypeArr);
    }

    public static ComputationType valueOf(String str) {
        return (ComputationType) Enum.valueOf(ComputationType.class, str);
    }

    public static ComputationType[] values() {
        return (ComputationType[]) $VALUES.clone();
    }
}
