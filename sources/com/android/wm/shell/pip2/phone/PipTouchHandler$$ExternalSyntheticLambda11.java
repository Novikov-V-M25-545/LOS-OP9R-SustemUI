package com.android.wm.shell.pip2.phone;

import android.provider.DeviceConfig;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTouchHandler$$ExternalSyntheticLambda11 implements DeviceConfig.OnPropertiesChangedListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipTouchHandler f$0;

    public /* synthetic */ PipTouchHandler$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    public final void onPropertiesChanged(DeviceConfig.Properties properties) {
        int i = this.$r8$classId;
        PipTouchHandler pipTouchHandler = this.f$0;
        pipTouchHandler.getClass();
        switch (i) {
            case 0:
                if (properties.getKeyset().contains("pip_stashing")) {
                    pipTouchHandler.mEnableStash = properties.getBoolean("pip_stashing", true);
                }
                break;
            default:
                if (properties.getKeyset().contains("pip_velocity_threshold")) {
                    pipTouchHandler.mStashVelocityThreshold = properties.getFloat("pip_velocity_threshold", 18000.0f);
                }
                break;
        }
    }
}
