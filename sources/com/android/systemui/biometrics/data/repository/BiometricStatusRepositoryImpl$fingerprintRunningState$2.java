package com.android.systemui.biometrics.data.repository;

import android.util.Log;
import com.android.systemui.biometrics.shared.model.AuthenticationState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BiometricStatusRepositoryImpl$fingerprintRunningState$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BiometricStatusRepositoryImpl$fingerprintRunningState$2 biometricStatusRepositoryImpl$fingerprintRunningState$2 = new BiometricStatusRepositoryImpl$fingerprintRunningState$2(2, continuation);
        biometricStatusRepositoryImpl$fingerprintRunningState$2.L$0 = obj;
        return biometricStatusRepositoryImpl$fingerprintRunningState$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BiometricStatusRepositoryImpl$fingerprintRunningState$2 biometricStatusRepositoryImpl$fingerprintRunningState$2 = (BiometricStatusRepositoryImpl$fingerprintRunningState$2) create((AuthenticationState) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        biometricStatusRepositoryImpl$fingerprintRunningState$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AuthenticationState authenticationState = (AuthenticationState) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Log.d("BiometricStatusRepositoryImpl", "fingerprintRunningState updated: " + authenticationState);
        return Unit.INSTANCE;
    }
}
