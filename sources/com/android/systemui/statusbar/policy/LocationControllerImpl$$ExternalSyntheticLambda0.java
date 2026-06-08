package com.android.systemui.statusbar.policy;

import android.provider.DeviceConfig;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LocationControllerImpl$$ExternalSyntheticLambda0 implements DeviceConfig.OnPropertiesChangedListener {
    public /* synthetic */ LocationControllerImpl f$0;

    public final void onPropertiesChanged(DeviceConfig.Properties properties) {
        LocationControllerImpl locationControllerImpl = this.f$0;
        locationControllerImpl.mDeviceConfigProxy.getClass();
        locationControllerImpl.mShouldDisplayAllAccesses = DeviceConfig.getBoolean("privacy", "location_indicators_small_enabled", false);
        locationControllerImpl.mShowSystemAccessesFlag = locationControllerImpl.mSecureSettings.getIntForUser(0, "locationShowSystemOps", -2) == 1;
        locationControllerImpl.updateActiveLocationRequests();
    }
}
