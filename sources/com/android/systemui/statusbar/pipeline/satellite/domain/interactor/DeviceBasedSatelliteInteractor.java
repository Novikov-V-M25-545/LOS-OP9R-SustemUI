package com.android.systemui.statusbar.pipeline.satellite.domain.interactor;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository;
import com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState;
import com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractorImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceBasedSatelliteInteractor {
    public final SafeFlow allConnectionsOos;
    public final ReadonlyStateFlow areAllConnectionsOutOfService;
    public final ReadonlyStateFlow connectionState;
    public final ChannelFlowTransformLatest isAnyConnectionNtn;
    public final boolean isOpportunisticSatelliteIconEnabled;
    public final ReadonlyStateFlow isSatelliteAllowed;
    public final StateFlow isSatelliteProvisioned;
    public final DeviceBasedSatelliteInteractor$special$$inlined$map$1 isWifiActive;
    public final LogBuffer logBuffer;
    public final ReadonlyStateFlow signalStrength;

    public DeviceBasedSatelliteInteractor(DeviceBasedSatelliteRepository deviceBasedSatelliteRepository, MobileIconsInteractor mobileIconsInteractor, WifiInteractorImpl wifiInteractorImpl, CoroutineScope coroutineScope, LogBuffer logBuffer, TableLogBuffer tableLogBuffer) {
        this.logBuffer = logBuffer;
        this.isOpportunisticSatelliteIconEnabled = deviceBasedSatelliteRepository.isOpportunisticSatelliteIconEnabled();
        SafeFlow safeFlowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable((Flow) deviceBasedSatelliteRepository.isSatelliteAllowedForCurrentLocation(), tableLogBuffer, "", "allowed", false);
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        Boolean bool = Boolean.FALSE;
        this.isSatelliteAllowed = FlowKt.stateIn(safeFlowLogDiffsForTable, coroutineScope, startedWhileSubscribedWhileSubscribed, bool);
        StateFlow connectionState = deviceBasedSatelliteRepository.getConnectionState();
        SatelliteConnectionState satelliteConnectionState = SatelliteConnectionState.Off;
        this.connectionState = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(connectionState, tableLogBuffer, "", satelliteConnectionState), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), satelliteConnectionState);
        this.signalStrength = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(deviceBasedSatelliteRepository.getSignalStrength(), tableLogBuffer, "level", 0), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 0);
        this.isSatelliteProvisioned = deviceBasedSatelliteRepository.isSatelliteProvisioned();
        StateFlow stateFlow = wifiInteractorImpl.wifiNetwork;
        DeviceBasedSatelliteInteractor$special$$inlined$map$1 deviceBasedSatelliteInteractor$special$$inlined$map$1 = new DeviceBasedSatelliteInteractor$special$$inlined$map$1(0);
        deviceBasedSatelliteInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        this.isWifiActive = deviceBasedSatelliteInteractor$special$$inlined$map$1;
        StateFlow icons = mobileIconsInteractor.getIcons();
        Boolean bool2 = Boolean.TRUE;
        DeviceBasedSatelliteInteractor$special$$inlined$map$1 deviceBasedSatelliteInteractor$special$$inlined$map$12 = new DeviceBasedSatelliteInteractor$special$$inlined$map$1(1);
        deviceBasedSatelliteInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = icons;
        VarHandle.storeStoreFence();
        SafeFlow safeFlowLogDiffsForTable2 = DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.transformLatest(deviceBasedSatelliteInteractor$special$$inlined$map$12, new DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$2(bool2, null))), tableLogBuffer, "", "allConnsOOS", true);
        this.allConnectionsOos = safeFlowLogDiffsForTable2;
        this.areAllConnectionsOutOfService = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.flowCombine(safeFlowLogDiffsForTable2, mobileIconsInteractor.isDeviceInEmergencyCallsOnlyMode(), new DeviceBasedSatelliteInteractor$areAllConnectionsOutOfService$1(this, null))), tableLogBuffer, "", "allOosAndNoEmer", true), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool2);
        StateFlow icons2 = mobileIconsInteractor.getIcons();
        DeviceBasedSatelliteInteractor$special$$inlined$map$1 deviceBasedSatelliteInteractor$special$$inlined$map$13 = new DeviceBasedSatelliteInteractor$special$$inlined$map$1(2);
        deviceBasedSatelliteInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = icons2;
        VarHandle.storeStoreFence();
        this.isAnyConnectionNtn = FlowKt.transformLatest(deviceBasedSatelliteInteractor$special$$inlined$map$13, new DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$4(bool, null));
    }
}
