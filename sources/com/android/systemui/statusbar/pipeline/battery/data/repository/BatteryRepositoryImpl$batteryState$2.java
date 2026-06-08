package com.android.systemui.statusbar.pipeline.battery.data.repository;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class BatteryRepositoryImpl$batteryState$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BatteryRepositoryImpl$batteryState$2 batteryRepositoryImpl$batteryState$2 = new BatteryRepositoryImpl$batteryState$2(3, (Continuation) obj3);
        batteryRepositoryImpl$batteryState$2.L$0 = (BatteryCallbackState) obj;
        batteryRepositoryImpl$batteryState$2.L$1 = (Function1) obj2;
        return batteryRepositoryImpl$batteryState$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BatteryCallbackState batteryCallbackState = (BatteryCallbackState) this.L$0;
        Function1 function1 = (Function1) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return function1.invoke(batteryCallbackState);
    }
}
