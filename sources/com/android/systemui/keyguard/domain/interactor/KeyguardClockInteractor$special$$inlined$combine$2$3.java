package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardClockInteractor$special$$inlined$combine$2$3 extends SuspendLambda implements Function3 {
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardClockInteractor$special$$inlined$combine$2$3 keyguardClockInteractor$special$$inlined$combine$2$3 = new KeyguardClockInteractor$special$$inlined$combine$2$3(3, (Continuation) obj3);
        keyguardClockInteractor$special$$inlined$combine$2$3.L$0 = (FlowCollector) obj;
        keyguardClockInteractor$special$$inlined$combine$2$3.L$1 = (Object[]) obj2;
        return keyguardClockInteractor$special$$inlined$combine$2$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Boolean boolValueOf;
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
            KeyguardState keyguardState = (KeyguardState) obj6;
            boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            if (((Boolean) obj2).booleanValue()) {
                boolValueOf = Boolean.TRUE;
            } else if (keyguardState == KeyguardState.GONE || keyguardState == KeyguardState.DOZING) {
                boolValueOf = null;
            } else if (keyguardState != KeyguardState.LOCKSCREEN && keyguardState == KeyguardState.AOD) {
                if (!zBooleanValue && !zBooleanValue2) {
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
            } else {
                boolValueOf = Boolean.valueOf(!zBooleanValue3);
            }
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
