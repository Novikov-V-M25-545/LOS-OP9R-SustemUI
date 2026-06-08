package com.android.systemui.securelockdevice.ui.viewmodel;

import com.android.systemui.biometrics.ui.viewmodel.PromptAuthState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SecureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        SecureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1 secureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1 = new SecureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1(4, (Continuation) obj4);
        secureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1.Z$0 = zBooleanValue;
        secureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1.L$0 = (PromptAuthState) obj2;
        secureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1.Z$1 = zBooleanValue2;
        return secureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        PromptAuthState promptAuthState = (PromptAuthState) this.L$0;
        boolean z2 = this.Z$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf(z && z2 && !promptAuthState.isAuthenticated);
    }
}
