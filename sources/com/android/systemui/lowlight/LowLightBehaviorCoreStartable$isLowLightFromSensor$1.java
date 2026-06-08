package com.android.systemui.lowlight;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class LowLightBehaviorCoreStartable$isLowLightFromSensor$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LowLightBehaviorCoreStartable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LowLightBehaviorCoreStartable$isLowLightFromSensor$1(LowLightBehaviorCoreStartable lowLightBehaviorCoreStartable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = lowLightBehaviorCoreStartable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LowLightBehaviorCoreStartable$isLowLightFromSensor$1 lowLightBehaviorCoreStartable$isLowLightFromSensor$1 = new LowLightBehaviorCoreStartable$isLowLightFromSensor$1(this.this$0, continuation);
        lowLightBehaviorCoreStartable$isLowLightFromSensor$1.L$0 = obj;
        return lowLightBehaviorCoreStartable$isLowLightFromSensor$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        if (obj == null) {
            return ((LowLightBehaviorCoreStartable$isLowLightFromSensor$1) create(null, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
        throw new ClassCastException();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.L$0 != null) {
            throw new ClassCastException();
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }
}
