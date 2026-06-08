package com.android.systemui.lowlight.shared.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LowLightDisplayBehavior {
    public static final /* synthetic */ LowLightDisplayBehavior[] $VALUES;
    public static final LowLightDisplayBehavior LOW_LIGHT_DREAM;
    public static final LowLightDisplayBehavior NONE;
    public static final LowLightDisplayBehavior NO_DREAM;
    public static final LowLightDisplayBehavior SCREEN_OFF;
    public static final LowLightDisplayBehavior UNKNOWN;

    static {
        LowLightDisplayBehavior lowLightDisplayBehavior = new LowLightDisplayBehavior("NONE", 0);
        NONE = lowLightDisplayBehavior;
        LowLightDisplayBehavior lowLightDisplayBehavior2 = new LowLightDisplayBehavior("UNKNOWN", 1);
        UNKNOWN = lowLightDisplayBehavior2;
        LowLightDisplayBehavior lowLightDisplayBehavior3 = new LowLightDisplayBehavior("LOW_LIGHT_DREAM", 2);
        LOW_LIGHT_DREAM = lowLightDisplayBehavior3;
        LowLightDisplayBehavior lowLightDisplayBehavior4 = new LowLightDisplayBehavior("NO_DREAM", 3);
        NO_DREAM = lowLightDisplayBehavior4;
        LowLightDisplayBehavior lowLightDisplayBehavior5 = new LowLightDisplayBehavior("SCREEN_OFF", 4);
        SCREEN_OFF = lowLightDisplayBehavior5;
        LowLightDisplayBehavior[] lowLightDisplayBehaviorArr = {lowLightDisplayBehavior, lowLightDisplayBehavior2, lowLightDisplayBehavior3, lowLightDisplayBehavior4, lowLightDisplayBehavior5};
        $VALUES = lowLightDisplayBehaviorArr;
        EnumEntriesKt.enumEntries(lowLightDisplayBehaviorArr);
    }

    public static LowLightDisplayBehavior valueOf(String str) {
        return (LowLightDisplayBehavior) Enum.valueOf(LowLightDisplayBehavior.class, str);
    }

    public static LowLightDisplayBehavior[] values() {
        return (LowLightDisplayBehavior[]) $VALUES.clone();
    }
}
