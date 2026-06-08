package com.android.systemui.statusbar.pipeline.wifi.data.repository;

import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.DemoWifiRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiRepositorySwitcher implements WifiRepository {
    public final ReadonlyStateFlow activeRepo;
    public final DemoWifiRepository demoImpl;
    public final DemoModeController demoModeController;
    public final ReadonlyStateFlow isDemoMode;
    public final ReadonlyStateFlow isWifiDefault;
    public final ReadonlyStateFlow isWifiEnabled;
    public final RealWifiRepository realImpl;
    public final ReadonlyStateFlow secondaryNetworks;
    public final ReadonlyStateFlow wifiActivity;
    public final ReadonlyStateFlow wifiNetwork;
    public final ReadonlyStateFlow wifiScanResults;
    public final ReadonlyStateFlow wifiToggleState;

    public WifiRepositorySwitcher(RealWifiRepository realWifiRepository, DemoWifiRepository demoWifiRepository, DemoModeController demoModeController, CoroutineScope coroutineScope) {
        this.realImpl = realWifiRepository;
        this.demoImpl = demoWifiRepository;
        this.demoModeController = demoModeController;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new WifiRepositorySwitcher$isDemoMode$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(demoModeController.isInDemoMode));
        this.isDemoMode = readonlyStateFlowStateIn;
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(FlowKt.mapLatest(readonlyStateFlowStateIn, new WifiRepositorySwitcher$activeRepo$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), realWifiRepository);
        this.activeRepo = readonlyStateFlowStateIn2;
        this.isWifiEnabled = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn2, new WifiRepositorySwitcher$special$$inlined$flatMapLatest$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), realWifiRepository.isWifiEnabled().getValue());
        this.isWifiDefault = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn2, new WifiRepositorySwitcher$special$$inlined$flatMapLatest$2(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), realWifiRepository.isWifiDefault().getValue());
        this.wifiNetwork = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn2, new WifiRepositorySwitcher$special$$inlined$flatMapLatest$3(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), realWifiRepository.getWifiNetwork().getValue());
        this.secondaryNetworks = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn2, new WifiRepositorySwitcher$special$$inlined$flatMapLatest$4(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), realWifiRepository.getSecondaryNetworks().getValue());
        this.wifiActivity = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn2, new WifiRepositorySwitcher$special$$inlined$flatMapLatest$5(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), realWifiRepository.getWifiActivity().getValue());
        this.wifiScanResults = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn2, new WifiRepositorySwitcher$special$$inlined$flatMapLatest$6(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), realWifiRepository.getWifiScanResults().getValue());
        this.wifiToggleState = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn2, new WifiRepositorySwitcher$special$$inlined$flatMapLatest$7(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), realWifiRepository.getWifiToggleState().getValue());
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void disableWifi() {
        ((WifiRepository) this.activeRepo.$$delegate_0.getValue()).disableWifi();
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void enableWifi() {
        ((WifiRepository) this.activeRepo.$$delegate_0.getValue()).enableWifi();
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow getSecondaryNetworks() {
        return this.secondaryNetworks;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow getWifiActivity() {
        return this.wifiActivity;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow getWifiNetwork() {
        return this.wifiNetwork;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow getWifiScanResults() {
        return this.wifiScanResults;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow getWifiToggleState() {
        return this.wifiToggleState;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow isWifiDefault() {
        return this.isWifiDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow isWifiEnabled() {
        return this.isWifiEnabled;
    }

    public static /* synthetic */ void getActiveRepo$annotations() {
    }
}
