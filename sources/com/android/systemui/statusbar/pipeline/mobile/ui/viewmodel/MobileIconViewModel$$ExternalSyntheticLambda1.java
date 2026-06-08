package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconViewModel$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ MobileIconViewModel f$0;
    public /* synthetic */ AirplaneModeInteractor f$1;
    public /* synthetic */ MobileIconInteractor f$2;
    public /* synthetic */ ContextScope f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MobileIconViewModel mobileIconViewModel = this.f$0;
        AirplaneModeInteractor airplaneModeInteractor = this.f$1;
        MobileIconInteractor mobileIconInteractor = this.f$2;
        ContextScope contextScope = this.f$3;
        int i = mobileIconViewModel.subscriptionId;
        CarrierBasedSatelliteViewModelImpl carrierBasedSatelliteViewModelImpl = new CarrierBasedSatelliteViewModelImpl();
        carrierBasedSatelliteViewModelImpl.subscriptionId = i;
        ReadonlyStateFlow readonlyStateFlow = airplaneModeInteractor.isAirplaneMode;
        CarrierBasedSatelliteViewModelImpl$special$$inlined$map$1 carrierBasedSatelliteViewModelImpl$special$$inlined$map$1 = new CarrierBasedSatelliteViewModelImpl$special$$inlined$map$1();
        carrierBasedSatelliteViewModelImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        Boolean bool = Boolean.FALSE;
        carrierBasedSatelliteViewModelImpl.isVisible = FlowKt.stateIn(carrierBasedSatelliteViewModelImpl$special$$inlined$map$1, contextScope, startedWhileSubscribedWhileSubscribed, bool);
        carrierBasedSatelliteViewModelImpl.icon = mobileIconInteractor.getSignalLevelIcon();
        carrierBasedSatelliteViewModelImpl.contentDescription = StateFlowKt.MutableStateFlow(null);
        carrierBasedSatelliteViewModelImpl.roaming = FlowKt.flowOf(bool);
        carrierBasedSatelliteViewModelImpl.networkTypeIcon = FlowKt.flowOf(null);
        carrierBasedSatelliteViewModelImpl.networkTypeBackground = StateFlowKt.MutableStateFlow(null);
        carrierBasedSatelliteViewModelImpl.activityInVisible = FlowKt.flowOf(bool);
        carrierBasedSatelliteViewModelImpl.activityOutVisible = FlowKt.flowOf(bool);
        carrierBasedSatelliteViewModelImpl.activityContainerVisible = FlowKt.flowOf(bool);
        VarHandle.storeStoreFence();
        return carrierBasedSatelliteViewModelImpl;
    }
}
