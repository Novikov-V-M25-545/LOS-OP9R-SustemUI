package com.android.systemui.lowlight.shared.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScreenState {
    public static final /* synthetic */ ScreenState[] $VALUES;

    static {
        ScreenState[] screenStateArr = {new ScreenState("ON", 0), new ScreenState("DOZE", 1), new ScreenState("OFF", 2)};
        $VALUES = screenStateArr;
        EnumEntriesKt.enumEntries(screenStateArr);
    }

    public static ScreenState valueOf(String str) {
        return (ScreenState) Enum.valueOf(ScreenState.class, str);
    }

    public static ScreenState[] values() {
        return (ScreenState[]) $VALUES.clone();
    }
}
