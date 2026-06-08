package com.android.systemui.classifier;

import android.provider.DeviceConfig;
import com.android.systemui.plugins.FalsingManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FalsingManagerProxy$$ExternalSyntheticLambda0 implements DeviceConfig.OnPropertiesChangedListener {
    public /* synthetic */ FalsingManagerProxy f$0;

    public final void onPropertiesChanged(DeviceConfig.Properties properties) {
        FalsingManagerProxy falsingManagerProxy = this.f$0;
        if ("systemui".equals(properties.getNamespace())) {
            falsingManagerProxy.cleanupAndReattachListeners(falsingManagerProxy.mInternalFalsingManager, (FalsingManager) falsingManagerProxy.mBrightLineFalsingManagerProvider.get());
        }
    }
}
