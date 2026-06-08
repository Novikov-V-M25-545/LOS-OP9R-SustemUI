package com.android.systemui.biometrics.shared.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BiometricModalityKt {
    public static final BiometricModality asBiometricModality(int i) {
        return i != 2 ? i != 8 ? BiometricModality.None : BiometricModality.Face : BiometricModality.Fingerprint;
    }
}
