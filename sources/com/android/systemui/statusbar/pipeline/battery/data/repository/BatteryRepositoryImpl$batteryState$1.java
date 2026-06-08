package com.android.systemui.statusbar.pipeline.battery.data.repository;

import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class BatteryRepositoryImpl$batteryState$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ BatteryRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryRepositoryImpl$batteryState$1(BatteryRepositoryImpl batteryRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = batteryRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BatteryRepositoryImpl$batteryState$1 batteryRepositoryImpl$batteryState$1 = new BatteryRepositoryImpl$batteryState$1(this.this$0, continuation);
        batteryRepositoryImpl$batteryState$1.L$0 = obj;
        return batteryRepositoryImpl$batteryState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BatteryRepositoryImpl$batteryState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            BatteryRepositoryImpl$batteryState$1$callback$1 batteryRepositoryImpl$batteryState$1$callback$1 = new BatteryRepositoryImpl$batteryState$1$callback$1();
            batteryRepositoryImpl$batteryState$1$callback$1.$$this$flaggedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            ((BatteryControllerImpl) this.this$0.controller).addCallback(batteryRepositoryImpl$batteryState$1$callback$1);
            BatteryRepositoryImpl batteryRepositoryImpl = this.this$0;
            BatteryRepositoryImpl$batteryState$1$$ExternalSyntheticLambda0 batteryRepositoryImpl$batteryState$1$$ExternalSyntheticLambda0 = new BatteryRepositoryImpl$batteryState$1$$ExternalSyntheticLambda0(0);
            batteryRepositoryImpl$batteryState$1$$ExternalSyntheticLambda0.f$0 = batteryRepositoryImpl;
            batteryRepositoryImpl$batteryState$1$$ExternalSyntheticLambda0.f$1 = batteryRepositoryImpl$batteryState$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, batteryRepositoryImpl$batteryState$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
