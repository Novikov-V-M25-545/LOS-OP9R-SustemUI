package com.android.systemui.keyguard.data.repository;

import android.util.Log;
import com.android.systemui.keyguard.shared.model.AuthenticationFlags;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class StrongAuthTracker$currentUserAuthFlags$1$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StrongAuthTracker$currentUserAuthFlags$1$2 strongAuthTracker$currentUserAuthFlags$1$2 = new StrongAuthTracker$currentUserAuthFlags$1$2(2, continuation);
        strongAuthTracker$currentUserAuthFlags$1$2.L$0 = obj;
        return strongAuthTracker$currentUserAuthFlags$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        StrongAuthTracker$currentUserAuthFlags$1$2 strongAuthTracker$currentUserAuthFlags$1$2 = (StrongAuthTracker$currentUserAuthFlags$1$2) create((AuthenticationFlags) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        strongAuthTracker$currentUserAuthFlags$1$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AuthenticationFlags authenticationFlags = (AuthenticationFlags) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Log.d("BiometricsRepositoryImpl", "currentUser authFlags changed, new value: " + authenticationFlags);
        return Unit.INSTANCE;
    }
}
