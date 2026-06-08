package com.android.mechanics.spec.builder;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EffectPlacemenType {
    public static final /* synthetic */ EffectPlacemenType[] $VALUES;
    public static final EffectPlacemenType After;
    public static final EffectPlacemenType At;
    public static final EffectPlacemenType Before;
    public static final EffectPlacemenType Between;

    static {
        EffectPlacemenType effectPlacemenType = new EffectPlacemenType("At", 0);
        At = effectPlacemenType;
        EffectPlacemenType effectPlacemenType2 = new EffectPlacemenType("Before", 1);
        Before = effectPlacemenType2;
        EffectPlacemenType effectPlacemenType3 = new EffectPlacemenType("After", 2);
        After = effectPlacemenType3;
        EffectPlacemenType effectPlacemenType4 = new EffectPlacemenType("Between", 3);
        Between = effectPlacemenType4;
        EffectPlacemenType[] effectPlacemenTypeArr = {effectPlacemenType, effectPlacemenType2, effectPlacemenType3, effectPlacemenType4};
        $VALUES = effectPlacemenTypeArr;
        EnumEntriesKt.enumEntries(effectPlacemenTypeArr);
    }

    public static EffectPlacemenType valueOf(String str) {
        return (EffectPlacemenType) Enum.valueOf(EffectPlacemenType.class, str);
    }

    public static EffectPlacemenType[] values() {
        return (EffectPlacemenType[]) $VALUES.clone();
    }
}
