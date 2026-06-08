package com.android.systemui.statusbar.pipeline.shared.domain.interactor;

import com.android.systemui.statusbar.disableflags.domain.interactor.DisableFlagsInteractor;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.CarrierConfigInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HomeStatusBarInteractor {
    public final ChannelFlowTransformLatest defaultDataSubConfigShowOperatorView;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 shouldShowOperatorName;
    public final HomeStatusBarInteractor$special$$inlined$map$1 visibilityViaDisableFlags;

    public HomeStatusBarInteractor(AirplaneModeInteractor airplaneModeInteractor, CarrierConfigInteractor carrierConfigInteractor, DisableFlagsInteractor disableFlagsInteractor) {
        ReadonlyStateFlow readonlyStateFlow = disableFlagsInteractor.disableFlags;
        HomeStatusBarInteractor$special$$inlined$map$1 homeStatusBarInteractor$special$$inlined$map$1 = new HomeStatusBarInteractor$special$$inlined$map$1();
        homeStatusBarInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.visibilityViaDisableFlags = homeStatusBarInteractor$special$$inlined$map$1;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(carrierConfigInteractor.defaultDataSubscriptionCarrierConfig, new HomeStatusBarInteractor$special$$inlined$flatMapLatest$1(3, null));
        this.defaultDataSubConfigShowOperatorView = channelFlowTransformLatestTransformLatest;
        this.shouldShowOperatorName = FlowKt.flowCombine(channelFlowTransformLatestTransformLatest, airplaneModeInteractor.isAirplaneMode, new HomeStatusBarInteractor$shouldShowOperatorName$1(3, null));
    }
}
