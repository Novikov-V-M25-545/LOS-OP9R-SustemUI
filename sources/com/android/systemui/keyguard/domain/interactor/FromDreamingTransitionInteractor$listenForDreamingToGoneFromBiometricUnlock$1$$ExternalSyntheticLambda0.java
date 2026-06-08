package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.BiometricUnlockMode;
import com.android.systemui.keyguard.shared.model.BiometricUnlockModel;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FromDreamingTransitionInteractor$listenForDreamingToGoneFromBiometricUnlock$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(((BiometricUnlockModel) obj).mode == BiometricUnlockMode.WAKE_AND_UNLOCK_FROM_DREAM);
            default:
                ((Boolean) ((Pair) obj).component1()).getClass();
                return Boolean.valueOf(!((Boolean) r1.component2()).booleanValue());
        }
    }
}
