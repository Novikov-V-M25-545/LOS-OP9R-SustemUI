package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.keyguard.shared.model.AcquiredFingerprintAuthenticationStatus;
import com.android.systemui.keyguard.shared.model.FingerprintAuthenticationStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class PromptViewModel$hasFingerBeenAcquired$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PromptViewModel$hasFingerBeenAcquired$1 promptViewModel$hasFingerBeenAcquired$1 = new PromptViewModel$hasFingerBeenAcquired$1(3, (Continuation) obj3);
        promptViewModel$hasFingerBeenAcquired$1.L$0 = (FingerprintAuthenticationStatus) obj;
        promptViewModel$hasFingerBeenAcquired$1.L$1 = (BiometricModalities) obj2;
        return promptViewModel$hasFingerBeenAcquired$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FingerprintAuthenticationStatus fingerprintAuthenticationStatus = (FingerprintAuthenticationStatus) this.L$0;
        BiometricModalities biometricModalities = (BiometricModalities) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf(biometricModalities.getHasSfps() && (fingerprintAuthenticationStatus instanceof AcquiredFingerprintAuthenticationStatus) && ((AcquiredFingerprintAuthenticationStatus) fingerprintAuthenticationStatus).acquiredInfo == 7);
    }
}
