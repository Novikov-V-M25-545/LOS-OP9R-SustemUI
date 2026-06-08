package com.android.systemui.qs.external;

import android.provider.DeviceConfig;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileLifecycleManager$$ExternalSyntheticLambda7 implements DeviceConfig.OnPropertiesChangedListener {
    public /* synthetic */ TileLifecycleManager f$0;

    public final void onPropertiesChanged(DeviceConfig.Properties properties) {
        TileLifecycleManager tileLifecycleManager = this.f$0;
        tileLifecycleManager.getClass();
        if ("systemui".equals(properties.getNamespace())) {
            tileLifecycleManager.mTempAllowFgsLaunchDuration = properties.getLong("property_tile_service_onclick_allow_list_duration", 15000L);
        }
    }
}
