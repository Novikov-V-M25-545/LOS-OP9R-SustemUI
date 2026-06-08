package com.android.systemui.securelockdevice.ui.composable;

import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda11 implements Function0 {
    public /* synthetic */ BiometricAuthIconViewModel f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(this.f$1, this.f$0.previousIconWasError, null);
        return Unit.INSTANCE;
    }
}
