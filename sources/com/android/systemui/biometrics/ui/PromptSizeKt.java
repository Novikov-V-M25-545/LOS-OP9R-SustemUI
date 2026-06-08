package com.android.systemui.biometrics.ui;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PromptSizeKt {
    public static final boolean isMedium(PromptSize promptSize) {
        return promptSize != null && promptSize == PromptSize.MEDIUM;
    }

    public static final boolean isNotSmall(PromptSize promptSize) {
        return (promptSize == null || promptSize == PromptSize.SMALL) ? false : true;
    }

    public static final boolean isSmall(PromptSize promptSize) {
        return promptSize != null && promptSize == PromptSize.SMALL;
    }
}
