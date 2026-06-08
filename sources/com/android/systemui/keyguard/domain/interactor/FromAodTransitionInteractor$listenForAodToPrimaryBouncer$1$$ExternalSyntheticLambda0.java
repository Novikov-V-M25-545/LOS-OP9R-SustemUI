package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.BiometricUnlockMode;
import com.android.systemui.keyguard.shared.model.BiometricUnlockModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FromAodTransitionInteractor$listenForAodToPrimaryBouncer$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ FromAodTransitionInteractor f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FromAodTransitionInteractor fromAodTransitionInteractor = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        BiometricUnlockMode.Companion companion = BiometricUnlockMode.Companion;
        BiometricUnlockMode biometricUnlockMode = ((BiometricUnlockModel) fromAodTransitionInteractor.keyguardInteractor.biometricUnlockState.$$delegate_0.getValue()).mode;
        companion.getClass();
        return Boolean.valueOf(!BiometricUnlockMode.wakeAndUnlockModes.contains(biometricUnlockMode) && zBooleanValue);
    }
}
