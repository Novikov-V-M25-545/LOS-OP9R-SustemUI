package com.android.systemui.communal;

import com.android.systemui.util.kotlin.BooleanFlowOperators;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DevicePosturingListener$mayBePosturedSoon$1 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ DevicePosturingListener this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DevicePosturingListener$mayBePosturedSoon$1(DevicePosturingListener devicePosturingListener, Continuation continuation) {
        super(2, continuation);
        this.this$0 = devicePosturingListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DevicePosturingListener$mayBePosturedSoon$1 devicePosturingListener$mayBePosturedSoon$1 = new DevicePosturingListener$mayBePosturedSoon$1(this.this$0, continuation);
        devicePosturingListener$mayBePosturedSoon$1.Z$0 = ((Boolean) obj).booleanValue();
        return devicePosturingListener$mayBePosturedSoon$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((DevicePosturingListener$mayBePosturedSoon$1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!z) {
            return FlowKt.flowOf(Boolean.FALSE);
        }
        DevicePosturingListener devicePosturingListener = this.this$0;
        return BooleanFlowOperators.allOf(devicePosturingListener.posturingInteractor.mayBePostured, devicePosturingListener.powerInteractor.isAwake);
    }
}
