package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import android.content.Context;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.statusbar.connectivity.ui.MobileContextProvider;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel;
import com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractorImpl;
import com.android.wm.shell.R;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InternetTileViewModel {
    public static final InternetTileModel.Inactive NOT_CONNECTED_NETWORKS_UNAVAILABLE = new InternetTileModel.Inactive(null, new Text.Resource(R.string.quick_settings_networks_unavailable), Integer.valueOf(R.drawable.ic_qs_no_internet_unavailable), null, new ContentDescription.Resource(R.string.quick_settings_networks_unavailable), 9);
    public final ChannelFlowTransformLatest activeModelProvider;
    public final Context context;
    public final ChannelFlowTransformLatest ethernetIconFlow;
    public final String internetLabel;
    public final ChannelFlowTransformLatest mobileDataContentName;
    public final ChannelFlowTransformLatest mobileIconFlow;
    public final ReadonlyStateFlow notConnectedFlow;
    public final ReadonlyStateFlow tileModel;
    public final ChannelFlowTransformLatest wifiIconFlow;

    public InternetTileViewModel(AirplaneModeInteractor airplaneModeInteractor, ConnectivityRepositoryImpl connectivityRepositoryImpl, EthernetInteractor ethernetInteractor, MobileIconsInteractor mobileIconsInteractor, MobileContextProvider mobileContextProvider, WifiInteractorImpl wifiInteractorImpl, Context context, CoroutineScope coroutineScope) {
        this.context = context;
        this.internetLabel = context.getString(R.string.quick_settings_internet_label);
        this.wifiIconFlow = FlowKt.transformLatest(wifiInteractorImpl.wifiNetwork, new InternetTileViewModel$special$$inlined$flatMapLatest$1(this, null));
        this.mobileDataContentName = FlowKt.transformLatest(mobileIconsInteractor.getActiveDataIconInteractor(), new InternetTileViewModel$special$$inlined$flatMapLatest$2(null, mobileContextProvider, this));
        this.mobileIconFlow = FlowKt.transformLatest(mobileIconsInteractor.getActiveDataIconInteractor(), new InternetTileViewModel$special$$inlined$flatMapLatest$3(this, null));
        this.ethernetIconFlow = FlowKt.transformLatest(ethernetInteractor.icon, new InternetTileViewModel$special$$inlined$flatMapLatest$4(this, null));
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.flowCombine(wifiInteractorImpl.areNetworksAvailable, airplaneModeInteractor.isAirplaneMode, new InternetTileViewModel$notConnectedFlow$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), NOT_CONNECTED_NETWORKS_UNAVAILABLE);
        this.notConnectedFlow = readonlyStateFlowStateIn;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(connectivityRepositoryImpl.defaultConnections, new InternetTileViewModel$special$$inlined$flatMapLatest$5(this, null));
        this.activeModelProvider = channelFlowTransformLatestTransformLatest;
        this.tileModel = FlowKt.stateIn(channelFlowTransformLatestTransformLatest, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), readonlyStateFlowStateIn.$$delegate_0.getValue());
    }
}
