package com.android.systemui.qs.tiles.impl.internet.domain.interactor;

import android.content.Context;
import android.os.UserHandle;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel;
import com.android.systemui.statusbar.connectivity.ui.MobileContextProvider;
import com.android.systemui.statusbar.pipeline.airplane.data.repository.impl.AirplaneModeRepositoryImpl;
import com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileIconModel;
import com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractorImpl;
import com.android.wm.shell.R;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InternetTileDataInteractor implements QSTileDataInteractor {
    public static final InternetTileModel.Inactive NOT_CONNECTED_NETWORKS_UNAVAILABLE = new InternetTileModel.Inactive(null, new Text.Resource(R.string.quick_settings_networks_unavailable), new InternetTileIconModel.ResourceId(R.drawable.ic_qs_no_internet_unavailable), new ContentDescription.Resource(R.string.quick_settings_networks_unavailable), 1);
    public final ConnectivityRepositoryImpl connectivityRepository;
    public final Context context;
    public final ChannelFlowTransformLatest ethernetIconFlow;
    public final String internetLabel;
    public final ChannelFlowTransformLatest mobileDataContentName;
    public final ChannelFlowTransformLatest mobileIconFlow;
    public final ReadonlyStateFlow notConnectedFlow;
    public final ChannelFlowTransformLatest wifiIconFlow;

    public InternetTileDataInteractor(Context context, CoroutineScope coroutineScope, AirplaneModeRepositoryImpl airplaneModeRepositoryImpl, ConnectivityRepositoryImpl connectivityRepositoryImpl, EthernetInteractor ethernetInteractor, MobileIconsInteractor mobileIconsInteractor, MobileContextProvider mobileContextProvider, WifiInteractorImpl wifiInteractorImpl) {
        this.context = context;
        this.connectivityRepository = connectivityRepositoryImpl;
        this.internetLabel = context.getString(R.string.quick_settings_internet_label);
        this.wifiIconFlow = FlowKt.transformLatest(wifiInteractorImpl.wifiNetwork, new InternetTileDataInteractor$special$$inlined$flatMapLatest$1(this, null));
        this.mobileDataContentName = FlowKt.transformLatest(mobileIconsInteractor.getActiveDataIconInteractor(), new InternetTileDataInteractor$special$$inlined$flatMapLatest$2(null, mobileContextProvider, this));
        this.mobileIconFlow = FlowKt.transformLatest(mobileIconsInteractor.getActiveDataIconInteractor(), new InternetTileDataInteractor$special$$inlined$flatMapLatest$3(this, null));
        this.ethernetIconFlow = FlowKt.transformLatest(ethernetInteractor.icon, new InternetTileDataInteractor$special$$inlined$flatMapLatest$4(this, null));
        this.notConnectedFlow = FlowKt.stateIn(FlowKt.flowCombine(wifiInteractorImpl.areNetworksAvailable, airplaneModeRepositoryImpl.isAirplaneMode, new InternetTileDataInteractor$notConnectedFlow$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), NOT_CONNECTED_NETWORKS_UNAVAILABLE);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public final Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.TRUE);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public final Flow tileData(UserHandle userHandle, ReadonlyStateFlow readonlyStateFlow) {
        return FlowKt.transformLatest(this.connectivityRepository.defaultConnections, new InternetTileDataInteractor$tileData$$inlined$flatMapLatest$1(this, null));
    }
}
