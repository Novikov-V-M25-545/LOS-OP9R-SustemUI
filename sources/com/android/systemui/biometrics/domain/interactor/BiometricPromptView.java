package com.android.systemui.biometrics.domain.interactor;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricPromptView {
    public static final /* synthetic */ BiometricPromptView[] $VALUES;
    public static final BiometricPromptView BIOMETRIC;
    public static final BiometricPromptView CREDENTIAL;
    public static final BiometricPromptView FALLBACK;

    static {
        BiometricPromptView biometricPromptView = new BiometricPromptView("CREDENTIAL", 0);
        CREDENTIAL = biometricPromptView;
        BiometricPromptView biometricPromptView2 = new BiometricPromptView("BIOMETRIC", 1);
        BIOMETRIC = biometricPromptView2;
        BiometricPromptView biometricPromptView3 = new BiometricPromptView("FALLBACK", 2);
        FALLBACK = biometricPromptView3;
        BiometricPromptView[] biometricPromptViewArr = {biometricPromptView, biometricPromptView2, biometricPromptView3};
        $VALUES = biometricPromptViewArr;
        EnumEntriesKt.enumEntries(biometricPromptViewArr);
    }

    public static BiometricPromptView valueOf(String str) {
        return (BiometricPromptView) Enum.valueOf(BiometricPromptView.class, str);
    }

    public static BiometricPromptView[] values() {
        return (BiometricPromptView[]) $VALUES.clone();
    }
}
