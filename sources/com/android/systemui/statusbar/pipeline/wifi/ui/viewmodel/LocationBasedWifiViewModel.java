package com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LocationBasedWifiViewModel implements WifiViewModelCommon {
    public final WifiViewModelCommon commonImpl;

    public LocationBasedWifiViewModel(WifiViewModelCommon wifiViewModelCommon) {
        this.commonImpl = wifiViewModelCommon;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModelCommon
    public final StateFlow getWifiIcon() {
        return this.commonImpl.getWifiIcon();
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModelCommon
    public final Flow isActivityContainerVisible() {
        return this.commonImpl.isActivityContainerVisible();
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModelCommon
    public final Flow isActivityInViewVisible() {
        return this.commonImpl.isActivityInViewVisible();
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModelCommon
    public final Flow isActivityOutViewVisible() {
        return this.commonImpl.isActivityOutViewVisible();
    }
}
