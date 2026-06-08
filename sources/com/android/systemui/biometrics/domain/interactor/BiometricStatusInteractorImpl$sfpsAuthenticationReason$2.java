package com.android.systemui.biometrics.domain.interactor;

import android.util.Log;
import com.android.systemui.biometrics.shared.model.AuthenticationReason;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BiometricStatusInteractorImpl$sfpsAuthenticationReason$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BiometricStatusInteractorImpl$sfpsAuthenticationReason$2 biometricStatusInteractorImpl$sfpsAuthenticationReason$2 = new BiometricStatusInteractorImpl$sfpsAuthenticationReason$2(2, continuation);
        biometricStatusInteractorImpl$sfpsAuthenticationReason$2.L$0 = obj;
        return biometricStatusInteractorImpl$sfpsAuthenticationReason$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BiometricStatusInteractorImpl$sfpsAuthenticationReason$2 biometricStatusInteractorImpl$sfpsAuthenticationReason$2 = (BiometricStatusInteractorImpl$sfpsAuthenticationReason$2) create((AuthenticationReason) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        biometricStatusInteractorImpl$sfpsAuthenticationReason$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AuthenticationReason authenticationReason = (AuthenticationReason) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Log.d("BiometricStatusInteractor", "sfpsAuthenticationReason updated: " + authenticationReason);
        return Unit.INSTANCE;
    }
}
