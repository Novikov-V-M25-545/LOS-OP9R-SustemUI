package com.android.systemui.statusbar.pipeline.wifi.data.repository;

import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface WifiRepository {
    void disableWifi();

    void enableWifi();

    StateFlow getSecondaryNetworks();

    StateFlow getWifiActivity();

    StateFlow getWifiNetwork();

    StateFlow getWifiScanResults();

    StateFlow getWifiToggleState();

    StateFlow isWifiDefault();

    StateFlow isWifiEnabled();
}
