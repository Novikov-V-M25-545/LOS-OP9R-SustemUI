package com.android.systemui.util.sensors;

import com.android.systemui.statusbar.policy.DevicePostureController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PostureDependentProximitySensor$$ExternalSyntheticLambda0 implements DevicePostureController.Callback {
    public /* synthetic */ PostureDependentProximitySensor f$0;

    @Override // com.android.systemui.statusbar.policy.DevicePostureController.Callback
    public final void onPostureChanged(int i) {
        PostureDependentProximitySensor postureDependentProximitySensor = this.f$0;
        if (postureDependentProximitySensor.mDevicePosture == i) {
            return;
        }
        postureDependentProximitySensor.mDevicePosture = i;
        postureDependentProximitySensor.chooseSensors();
    }
}
