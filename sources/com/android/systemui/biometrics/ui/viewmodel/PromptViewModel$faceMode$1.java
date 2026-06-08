package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.shared.model.BiometricModalities;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class PromptViewModel$faceMode$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        PromptViewModel$faceMode$1 promptViewModel$faceMode$1 = new PromptViewModel$faceMode$1(4, (Continuation) obj4);
        promptViewModel$faceMode$1.L$0 = (BiometricModalities) obj;
        promptViewModel$faceMode$1.Z$0 = zBooleanValue;
        promptViewModel$faceMode$1.L$1 = (FingerprintStartMode) obj3;
        return promptViewModel$faceMode$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BiometricModalities biometricModalities = (BiometricModalities) this.L$0;
        boolean z = this.Z$0;
        FingerprintStartMode fingerprintStartMode = (FingerprintStartMode) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf(biometricModalities.getHasFaceAndFingerprint() && !z && fingerprintStartMode == FingerprintStartMode.Pending);
    }
}
