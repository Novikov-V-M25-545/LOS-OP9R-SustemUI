package com.android.systemui.biometrics.data.repository;

import android.hardware.biometrics.AuthenticationStateListener;
import android.hardware.biometrics.BiometricManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ BiometricStatusRepositoryImpl f$0;
    public /* synthetic */ BiometricStatusRepositoryImpl$authenticationState$1$authenticationStateListener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BiometricStatusRepositoryImpl biometricStatusRepositoryImpl = this.f$0;
        AuthenticationStateListener authenticationStateListener = this.f$1;
        BiometricManager biometricManager = biometricStatusRepositoryImpl.biometricManager;
        if (biometricManager != null) {
            biometricManager.unregisterAuthenticationStateListener(authenticationStateListener);
        }
        return Unit.INSTANCE;
    }
}
