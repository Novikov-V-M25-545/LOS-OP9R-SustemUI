package com.android.systemui.surfaceeffects.turbulencenoise;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TurbulenceNoiseShader$Companion$Type {
    public static final /* synthetic */ TurbulenceNoiseShader$Companion$Type[] $VALUES;
    public static final TurbulenceNoiseShader$Companion$Type SIMPLEX_NOISE;

    static {
        TurbulenceNoiseShader$Companion$Type turbulenceNoiseShader$Companion$Type = new TurbulenceNoiseShader$Companion$Type("SIMPLEX_NOISE", 0);
        SIMPLEX_NOISE = turbulenceNoiseShader$Companion$Type;
        TurbulenceNoiseShader$Companion$Type[] turbulenceNoiseShader$Companion$TypeArr = {turbulenceNoiseShader$Companion$Type, new TurbulenceNoiseShader$Companion$Type("SIMPLEX_NOISE_SIMPLE", 1), new TurbulenceNoiseShader$Companion$Type("SIMPLEX_NOISE_FRACTAL", 2), new TurbulenceNoiseShader$Companion$Type("SIMPLEX_NOISE_SPARKLE", 3)};
        $VALUES = turbulenceNoiseShader$Companion$TypeArr;
        EnumEntriesKt.enumEntries(turbulenceNoiseShader$Companion$TypeArr);
    }

    public static TurbulenceNoiseShader$Companion$Type valueOf(String str) {
        return (TurbulenceNoiseShader$Companion$Type) Enum.valueOf(TurbulenceNoiseShader$Companion$Type.class, str);
    }

    public static TurbulenceNoiseShader$Companion$Type[] values() {
        return (TurbulenceNoiseShader$Companion$Type[]) $VALUES.clone();
    }
}
