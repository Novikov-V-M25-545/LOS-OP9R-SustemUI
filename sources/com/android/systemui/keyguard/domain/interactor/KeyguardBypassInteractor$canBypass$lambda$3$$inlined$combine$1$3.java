package com.android.systemui.keyguard.domain.interactor;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardBypassInteractor$canBypass$lambda$3$$inlined$combine$1$3 extends SuspendLambda implements Function3 {
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardBypassInteractor$canBypass$lambda$3$$inlined$combine$1$3 keyguardBypassInteractor$canBypass$lambda$3$$inlined$combine$1$3 = new KeyguardBypassInteractor$canBypass$lambda$3$$inlined$combine$1$3(3, (Continuation) obj3);
        keyguardBypassInteractor$canBypass$lambda$3$$inlined$combine$1$3.L$0 = (FlowCollector) obj;
        keyguardBypassInteractor$canBypass$lambda$3$$inlined$combine$1$3.L$1 = (Object[]) obj2;
        return keyguardBypassInteractor$canBypass$lambda$3$$inlined$combine$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object[] objArr = (Object[]) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = false;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            Object obj4 = objArr[2];
            Object obj5 = objArr[3];
            Object obj6 = objArr[4];
            boolean zBooleanValue = ((Boolean) objArr[5]).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj5).booleanValue();
            boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
            boolean zBooleanValue5 = ((Boolean) obj3).booleanValue();
            if (((Boolean) obj2).booleanValue() || zBooleanValue5 || (zBooleanValue4 && !zBooleanValue3 && !zBooleanValue2 && !zBooleanValue)) {
                z = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (flowCollector.emit(boolValueOf, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
