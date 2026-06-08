package com.android.systemui.statusbar.pipeline.satellite.domain.interactor;

import com.android.systemui.statusbar.pipeline.satellite.domain.interactor.DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$2;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$4 extends SuspendLambda implements Function3 {
    final /* synthetic */ Object $defaultValue$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$4(Object obj, Continuation continuation) {
        super(3, continuation);
        this.$defaultValue$inlined = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$4 deviceBasedSatelliteInteractor$special$$inlined$aggregateOver$4 = new DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$4(this.$defaultValue$inlined, (Continuation) obj3);
        deviceBasedSatelliteInteractor$special$$inlined$aggregateOver$4.L$0 = (FlowCollector) obj;
        deviceBasedSatelliteInteractor$special$$inlined$aggregateOver$4.L$1 = obj2;
        return deviceBasedSatelliteInteractor$special$$inlined$aggregateOver$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List list = (List) obj2;
            if (list.isEmpty()) {
                flowFlowOf = FlowKt.flowOf(this.$defaultValue$inlined);
            } else {
                Flow[] flowArr = (Flow[]) CollectionsKt.toList(list).toArray(new Flow[0]);
                DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$2.AnonymousClass1 anonymousClass1 = new DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$2.AnonymousClass1(i2);
                anonymousClass1.$flowArray$inlined = flowArr;
                VarHandle.storeStoreFence();
                flowFlowOf = anonymousClass1;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutineSingletons) {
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
