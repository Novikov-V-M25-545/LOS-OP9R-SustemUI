package com.android.systemui.biometrics.ui;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PromptSize {
    public static final /* synthetic */ PromptSize[] $VALUES;
    public static final PromptSize LARGE;
    public static final PromptSize MEDIUM;
    public static final PromptSize SMALL;

    static {
        PromptSize promptSize = new PromptSize("SMALL", 0);
        SMALL = promptSize;
        PromptSize promptSize2 = new PromptSize("MEDIUM", 1);
        MEDIUM = promptSize2;
        PromptSize promptSize3 = new PromptSize("LARGE", 2);
        LARGE = promptSize3;
        PromptSize[] promptSizeArr = {promptSize, promptSize2, promptSize3};
        $VALUES = promptSizeArr;
        EnumEntriesKt.enumEntries(promptSizeArr);
    }

    public static PromptSize valueOf(String str) {
        return (PromptSize) Enum.valueOf(PromptSize.class, str);
    }

    public static PromptSize[] values() {
        return (PromptSize[]) $VALUES.clone();
    }
}
