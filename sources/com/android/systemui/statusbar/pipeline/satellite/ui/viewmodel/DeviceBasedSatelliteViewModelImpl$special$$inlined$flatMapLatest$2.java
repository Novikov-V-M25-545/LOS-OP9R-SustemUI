package com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.satellite.domain.interactor.DeviceBasedSatelliteInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ AirplaneModeInteractor $airplaneModeInteractor$inlined;
    final /* synthetic */ DeviceBasedSatelliteInteractor $interactor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DeviceBasedSatelliteViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$2(Continuation continuation, DeviceBasedSatelliteViewModelImpl deviceBasedSatelliteViewModelImpl, DeviceBasedSatelliteInteractor deviceBasedSatelliteInteractor, AirplaneModeInteractor airplaneModeInteractor) {
        super(3, continuation);
        this.this$0 = deviceBasedSatelliteViewModelImpl;
        this.$interactor$inlined = deviceBasedSatelliteInteractor;
        this.$airplaneModeInteractor$inlined = airplaneModeInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$2 deviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$2 = new DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$2((Continuation) obj3, this.this$0, this.$interactor$inlined, this.$airplaneModeInteractor$inlined);
        deviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        deviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return deviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowCombine;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                ReadonlyStateFlow readonlyStateFlow = this.this$0.shouldShowIconForOosAfterHysteresis;
                DeviceBasedSatelliteInteractor deviceBasedSatelliteInteractor = this.$interactor$inlined;
                flowCombine = FlowKt.combine(readonlyStateFlow, deviceBasedSatelliteInteractor.isAnyConnectionNtn, deviceBasedSatelliteInteractor.connectionState, deviceBasedSatelliteInteractor.isWifiActive, this.$airplaneModeInteractor$inlined.isAirplaneMode, new DeviceBasedSatelliteViewModelImpl$showIcon$1$1(null));
            } else {
                flowCombine = FlowKt.flowOf(Boolean.FALSE);
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowCombine, this) == coroutineSingletons) {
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
