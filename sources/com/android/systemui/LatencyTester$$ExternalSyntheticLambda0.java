package com.android.systemui;

import android.provider.DeviceConfig;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LatencyTester$$ExternalSyntheticLambda0 implements DeviceConfig.OnPropertiesChangedListener {
    public /* synthetic */ LatencyTester f$0;

    public final void onPropertiesChanged(DeviceConfig.Properties properties) {
        this.f$0.updateEnabled();
    }
}
