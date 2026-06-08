package com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel;

import android.content.Context;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.airplane.ui.viewmodel.AirplaneModeViewModelImpl;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstantsImpl;
import com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractorImpl;
import com.android.systemui.statusbar.pipeline.wifi.shared.WifiConstants;
import com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiViewModel implements WifiViewModelCommon {
    public final ReadonlyStateFlow activity;
    public final Context context;
    public final ReadonlyStateFlow isActivityContainerVisible;
    public final ReadonlyStateFlow isActivityInViewVisible;
    public final ReadonlyStateFlow isActivityOutViewVisible;
    public final ReadonlyStateFlow isAirplaneSpacerVisible;
    public final Flow isSignalSpacerVisible;
    public final ReadonlyStateFlow wifiIcon;

    public WifiViewModel(AirplaneModeViewModelImpl airplaneModeViewModelImpl, Supplier supplier, ConnectivityConstants connectivityConstants, Context context, TableLogBuffer tableLogBuffer, WifiInteractorImpl wifiInteractorImpl, CoroutineScope coroutineScope, WifiConstants wifiConstants) {
        this.context = context;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(wifiInteractorImpl.isEnabled, wifiInteractorImpl.isDefault, wifiInteractorImpl.isForceHidden, wifiInteractorImpl.wifiNetwork, new WifiViewModel$wifiIcon$1(this, wifiConstants, connectivityConstants, null));
        WifiIcon.Hidden hidden = WifiIcon.Hidden.INSTANCE;
        this.wifiIcon = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, tableLogBuffer, "", hidden), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), hidden);
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(!((ConnectivityConstantsImpl) connectivityConstants).shouldShowActivityConfig ? FlowKt.flowOf(null) : FlowKt.flowCombine(wifiInteractorImpl.activity, wifiInteractorImpl.ssid, new WifiViewModel$activity$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        this.activity = readonlyStateFlowStateIn;
        WifiViewModel$special$$inlined$map$1 wifiViewModel$special$$inlined$map$1 = new WifiViewModel$special$$inlined$map$1(0);
        wifiViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        Boolean bool = Boolean.FALSE;
        this.isActivityInViewVisible = FlowKt.stateIn(wifiViewModel$special$$inlined$map$1, coroutineScope, startedWhileSubscribedWhileSubscribed, bool);
        WifiViewModel$special$$inlined$map$1 wifiViewModel$special$$inlined$map$12 = new WifiViewModel$special$$inlined$map$1(1);
        wifiViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isActivityOutViewVisible = FlowKt.stateIn(wifiViewModel$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        WifiViewModel$special$$inlined$map$1 wifiViewModel$special$$inlined$map$13 = new WifiViewModel$special$$inlined$map$1(2);
        wifiViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isActivityContainerVisible = FlowKt.stateIn(wifiViewModel$special$$inlined$map$13, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.isAirplaneSpacerVisible = airplaneModeViewModelImpl.isAirplaneModeIconVisible;
        this.isSignalSpacerVisible = (Flow) supplier.get();
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModelCommon
    public final StateFlow getWifiIcon() {
        return this.wifiIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModelCommon
    public final Flow isActivityContainerVisible() {
        return this.isActivityContainerVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModelCommon
    public final Flow isActivityInViewVisible() {
        return this.isActivityInViewVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModelCommon
    public final Flow isActivityOutViewVisible() {
        return this.isActivityOutViewVisible;
    }
}
