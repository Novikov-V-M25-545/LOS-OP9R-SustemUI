package com.android.systemui.topwindoweffects.domain.interactor;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PowerButtonSemantics {
    public static final /* synthetic */ PowerButtonSemantics[] $VALUES;
    public static final PowerButtonSemantics CANCEL_SQUEEZE;
    public static final PowerButtonSemantics PLAY_DEFAULT_ASSISTANT_HAPTICS;
    public static final PowerButtonSemantics START_SQUEEZE_WITHOUT_RUMBLE;
    public static final PowerButtonSemantics START_SQUEEZE_WITH_RUMBLE;

    static {
        PowerButtonSemantics powerButtonSemantics = new PowerButtonSemantics("START_SQUEEZE_WITHOUT_RUMBLE", 0);
        START_SQUEEZE_WITHOUT_RUMBLE = powerButtonSemantics;
        PowerButtonSemantics powerButtonSemantics2 = new PowerButtonSemantics("START_SQUEEZE_WITH_RUMBLE", 1);
        START_SQUEEZE_WITH_RUMBLE = powerButtonSemantics2;
        PowerButtonSemantics powerButtonSemantics3 = new PowerButtonSemantics("CANCEL_SQUEEZE", 2);
        CANCEL_SQUEEZE = powerButtonSemantics3;
        PowerButtonSemantics powerButtonSemantics4 = new PowerButtonSemantics("PLAY_DEFAULT_ASSISTANT_HAPTICS", 3);
        PLAY_DEFAULT_ASSISTANT_HAPTICS = powerButtonSemantics4;
        PowerButtonSemantics[] powerButtonSemanticsArr = {powerButtonSemantics, powerButtonSemantics2, powerButtonSemantics3, powerButtonSemantics4};
        $VALUES = powerButtonSemanticsArr;
        EnumEntriesKt.enumEntries(powerButtonSemanticsArr);
    }

    public static PowerButtonSemantics valueOf(String str) {
        return (PowerButtonSemantics) Enum.valueOf(PowerButtonSemantics.class, str);
    }

    public static PowerButtonSemantics[] values() {
        return (PowerButtonSemantics[]) $VALUES.clone();
    }
}
