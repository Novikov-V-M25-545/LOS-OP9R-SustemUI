package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.CellularIconViewModel;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstantsImpl;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MobileIconViewModel f$0;
    public /* synthetic */ MobileIconInteractor f$1;
    public /* synthetic */ AirplaneModeInteractor f$2;
    public /* synthetic */ ConnectivityConstants f$3;
    public /* synthetic */ ContextScope f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MobileIconViewModel mobileIconViewModel = this.f$0;
        MobileIconInteractor mobileIconInteractor = this.f$1;
        AirplaneModeInteractor airplaneModeInteractor = this.f$2;
        ConnectivityConstants connectivityConstants = this.f$3;
        ContextScope contextScope = this.f$4;
        int i = mobileIconViewModel.subscriptionId;
        CellularIconViewModel cellularIconViewModel = new CellularIconViewModel();
        cellularIconViewModel.subscriptionId = i;
        ConnectivityConstantsImpl connectivityConstantsImpl = (ConnectivityConstantsImpl) connectivityConstants;
        SafeFlow safeFlowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(!connectivityConstantsImpl.hasDataCapabilities ? FlowKt.flowOf(Boolean.FALSE) : FlowKt.combine(airplaneModeInteractor.isAirplaneMode, mobileIconInteractor.isAllowedDuringAirplaneMode(), mobileIconInteractor.isForceHidden(), new CellularIconViewModel.AnonymousClass1(4, null))), mobileIconInteractor.getTableLogBuffer(), "", "visible", false);
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        Boolean bool = Boolean.FALSE;
        cellularIconViewModel.isVisible = FlowKt.stateIn(safeFlowLogDiffsForTable, contextScope, startedWhileSubscribedWhileSubscribed, bool);
        cellularIconViewModel.icon = mobileIconInteractor.getSignalLevelIcon();
        cellularIconViewModel.contentDescription = FlowKt.stateIn(FlowKt.flowCombine(mobileIconInteractor.getSignalLevelIcon(), mobileIconInteractor.getNetworkName(), new CellularIconViewModel$contentDescription$1(cellularIconViewModel, null)), contextScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(mobileIconInteractor.isDataConnected(), mobileIconInteractor.isDataEnabled(), mobileIconInteractor.getAlwaysShowDataRatIcon(), mobileIconInteractor.getMobileIsDefault(), mobileIconInteractor.getCarrierNetworkChangeActive(), new CellularIconViewModel$showNetworkTypeIcon$1(null))), mobileIconInteractor.getTableLogBuffer(), "", "showNetworkTypeIcon", false), contextScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        cellularIconViewModel.showNetworkTypeIcon = readonlyStateFlowStateIn;
        cellularIconViewModel.networkTypeIcon = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.flowCombine(mobileIconInteractor.getNetworkTypeIconGroup(), readonlyStateFlowStateIn, new CellularIconViewModel$networkTypeIcon$1(3, null))), contextScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        Flow showSliceAttribution = mobileIconInteractor.getShowSliceAttribution();
        CellularIconViewModel$special$$inlined$map$1 cellularIconViewModel$special$$inlined$map$1 = new CellularIconViewModel$special$$inlined$map$1(0);
        cellularIconViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = showSliceAttribution;
        VarHandle.storeStoreFence();
        cellularIconViewModel.networkTypeBackground = FlowKt.stateIn(cellularIconViewModel$special$$inlined$map$1, contextScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        cellularIconViewModel.roaming = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(mobileIconInteractor.isRoaming(), mobileIconInteractor.getTableLogBuffer(), "", "roaming", false), contextScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        Flow flowFlowOf = !connectivityConstantsImpl.shouldShowActivityConfig ? FlowKt.flowOf(null) : mobileIconInteractor.getActivity();
        CellularIconViewModel$special$$inlined$map$1 cellularIconViewModel$special$$inlined$map$12 = new CellularIconViewModel$special$$inlined$map$1(1);
        cellularIconViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flowFlowOf;
        VarHandle.storeStoreFence();
        cellularIconViewModel.activityInVisible = FlowKt.stateIn(cellularIconViewModel$special$$inlined$map$12, contextScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        CellularIconViewModel$special$$inlined$map$1 cellularIconViewModel$special$$inlined$map$13 = new CellularIconViewModel$special$$inlined$map$1(2);
        cellularIconViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = flowFlowOf;
        VarHandle.storeStoreFence();
        cellularIconViewModel.activityOutVisible = FlowKt.stateIn(cellularIconViewModel$special$$inlined$map$13, contextScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        CellularIconViewModel$special$$inlined$map$1 cellularIconViewModel$special$$inlined$map$14 = new CellularIconViewModel$special$$inlined$map$1(3);
        cellularIconViewModel$special$$inlined$map$14.$this_unsafeTransform$inlined = flowFlowOf;
        VarHandle.storeStoreFence();
        cellularIconViewModel.activityContainerVisible = FlowKt.stateIn(cellularIconViewModel$special$$inlined$map$14, contextScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        VarHandle.storeStoreFence();
        return cellularIconViewModel;
    }
}
