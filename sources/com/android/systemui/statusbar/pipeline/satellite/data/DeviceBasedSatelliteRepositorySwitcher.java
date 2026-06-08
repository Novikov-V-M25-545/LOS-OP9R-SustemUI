package com.android.systemui.statusbar.pipeline.satellite.data;

import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteRepository;
import com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceBasedSatelliteRepositorySwitcher implements DeviceBasedSatelliteRepository {
    public final ReadonlyStateFlow activeRepo;
    public final ReadonlyStateFlow connectionState;
    public final DemoDeviceBasedSatelliteRepository demoImpl;
    public final DemoModeController demoModeController;
    public final ReadonlyStateFlow isDemoMode;
    public final ReadonlyStateFlow isSatelliteAllowedForCurrentLocation;
    public final ReadonlyStateFlow isSatelliteProvisioned;
    public final DeviceBasedSatelliteRepositoryImpl realImpl;
    public final ReadonlyStateFlow signalStrength;

    public DeviceBasedSatelliteRepositorySwitcher(DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl, DemoDeviceBasedSatelliteRepository demoDeviceBasedSatelliteRepository, DemoModeController demoModeController, CoroutineScope coroutineScope) {
        this.realImpl = deviceBasedSatelliteRepositoryImpl;
        this.demoImpl = demoDeviceBasedSatelliteRepository;
        this.demoModeController = demoModeController;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new DeviceBasedSatelliteRepositorySwitcher$isDemoMode$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(demoModeController.isInDemoMode));
        this.isDemoMode = readonlyStateFlowStateIn;
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(FlowKt.mapLatest(readonlyStateFlowStateIn, new DeviceBasedSatelliteRepositorySwitcher$activeRepo$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), deviceBasedSatelliteRepositoryImpl);
        this.activeRepo = readonlyStateFlowStateIn2;
        this.isSatelliteProvisioned = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn2, new DeviceBasedSatelliteRepositorySwitcher$special$$inlined$flatMapLatest$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), deviceBasedSatelliteRepositoryImpl.isSatelliteProvisioned.$$delegate_0.getValue());
        this.connectionState = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn2, new DeviceBasedSatelliteRepositorySwitcher$special$$inlined$flatMapLatest$2(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), deviceBasedSatelliteRepositoryImpl.connectionState.$$delegate_0.getValue());
        this.signalStrength = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn2, new DeviceBasedSatelliteRepositorySwitcher$special$$inlined$flatMapLatest$3(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), deviceBasedSatelliteRepositoryImpl.signalStrength.$$delegate_0.getValue());
        this.isSatelliteAllowedForCurrentLocation = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn2, new DeviceBasedSatelliteRepositorySwitcher$special$$inlined$flatMapLatest$4(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), deviceBasedSatelliteRepositoryImpl.isSatelliteAllowedForCurrentLocation.$$delegate_0.getValue());
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public final StateFlow getConnectionState() {
        return this.connectionState;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public final StateFlow getSignalStrength() {
        return this.signalStrength;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public final boolean isOpportunisticSatelliteIconEnabled() {
        return ((DeviceBasedSatelliteRepository) this.activeRepo.$$delegate_0.getValue()).isOpportunisticSatelliteIconEnabled();
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public final StateFlow isSatelliteAllowedForCurrentLocation() {
        return this.isSatelliteAllowedForCurrentLocation;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public final StateFlow isSatelliteProvisioned() {
        return this.isSatelliteProvisioned;
    }

    public static /* synthetic */ void getActiveRepo$annotations() {
    }
}
