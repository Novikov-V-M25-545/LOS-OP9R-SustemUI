package com.android.systemui.statusbar.pipeline.wifi.domain.interactor;

import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiInteractorImpl {
    public final StateFlow activity;
    public final ReadonlyStateFlow areNetworksAvailable;
    public final StateFlow isDefault;
    public final StateFlow isEnabled;
    public final WifiInteractorImpl$special$$inlined$map$1 isForceHidden;
    public final WifiInteractorImpl$special$$inlined$map$1 ssid;
    public final StateFlow wifiNetwork;
    public final StateFlow wifiToggleState;

    public WifiInteractorImpl(ConnectivityRepositoryImpl connectivityRepositoryImpl, WifiRepository wifiRepository, CoroutineScope coroutineScope) {
        StateFlow wifiNetwork = wifiRepository.getWifiNetwork();
        WifiInteractorImpl$special$$inlined$map$1 wifiInteractorImpl$special$$inlined$map$1 = new WifiInteractorImpl$special$$inlined$map$1(0);
        wifiInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = wifiNetwork;
        VarHandle.storeStoreFence();
        this.ssid = wifiInteractorImpl$special$$inlined$map$1;
        this.isEnabled = wifiRepository.isWifiEnabled();
        this.isDefault = wifiRepository.isWifiDefault();
        StateFlow wifiNetwork2 = wifiRepository.getWifiNetwork();
        this.wifiNetwork = wifiNetwork2;
        this.activity = wifiRepository.getWifiActivity();
        ReadonlyStateFlow readonlyStateFlow = connectivityRepositoryImpl.forceHiddenSlots;
        WifiInteractorImpl$special$$inlined$map$1 wifiInteractorImpl$special$$inlined$map$12 = new WifiInteractorImpl$special$$inlined$map$1(1);
        wifiInteractorImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.isForceHidden = wifiInteractorImpl$special$$inlined$map$12;
        this.areNetworksAvailable = FlowKt.stateIn(FlowKt.flowCombine(wifiNetwork2, wifiRepository.getWifiScanResults(), new WifiInteractorImpl$areNetworksAvailable$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
        this.wifiToggleState = wifiRepository.getWifiToggleState();
    }
}
