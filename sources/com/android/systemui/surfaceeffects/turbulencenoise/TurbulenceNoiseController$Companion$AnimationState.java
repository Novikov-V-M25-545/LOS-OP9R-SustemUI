package com.android.systemui.surfaceeffects.turbulencenoise;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TurbulenceNoiseController$Companion$AnimationState {
    public static final /* synthetic */ TurbulenceNoiseController$Companion$AnimationState[] $VALUES;
    public static final TurbulenceNoiseController$Companion$AnimationState NOT_PLAYING;

    static {
        TurbulenceNoiseController$Companion$AnimationState turbulenceNoiseController$Companion$AnimationState = new TurbulenceNoiseController$Companion$AnimationState("EASE_IN", 0);
        TurbulenceNoiseController$Companion$AnimationState turbulenceNoiseController$Companion$AnimationState2 = new TurbulenceNoiseController$Companion$AnimationState("MAIN", 1);
        TurbulenceNoiseController$Companion$AnimationState turbulenceNoiseController$Companion$AnimationState3 = new TurbulenceNoiseController$Companion$AnimationState("EASE_OUT", 2);
        TurbulenceNoiseController$Companion$AnimationState turbulenceNoiseController$Companion$AnimationState4 = new TurbulenceNoiseController$Companion$AnimationState("NOT_PLAYING", 3);
        NOT_PLAYING = turbulenceNoiseController$Companion$AnimationState4;
        TurbulenceNoiseController$Companion$AnimationState[] turbulenceNoiseController$Companion$AnimationStateArr = {turbulenceNoiseController$Companion$AnimationState, turbulenceNoiseController$Companion$AnimationState2, turbulenceNoiseController$Companion$AnimationState3, turbulenceNoiseController$Companion$AnimationState4};
        $VALUES = turbulenceNoiseController$Companion$AnimationStateArr;
        EnumEntriesKt.enumEntries(turbulenceNoiseController$Companion$AnimationStateArr);
    }

    public static TurbulenceNoiseController$Companion$AnimationState valueOf(String str) {
        return (TurbulenceNoiseController$Companion$AnimationState) Enum.valueOf(TurbulenceNoiseController$Companion$AnimationState.class, str);
    }

    public static TurbulenceNoiseController$Companion$AnimationState[] values() {
        return (TurbulenceNoiseController$Companion$AnimationState[]) $VALUES.clone();
    }
}
