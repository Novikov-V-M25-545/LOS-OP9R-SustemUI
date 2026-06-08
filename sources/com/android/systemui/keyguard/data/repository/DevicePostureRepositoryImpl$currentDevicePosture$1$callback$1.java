package com.android.systemui.keyguard.data.repository;

import com.android.systemui.statusbar.policy.DevicePostureController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DevicePostureRepositoryImpl$currentDevicePosture$1$callback$1 implements DevicePostureController.Callback {
    public /* synthetic */ DevicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda0 $sendPostureUpdate;

    @Override // com.android.systemui.statusbar.policy.DevicePostureController.Callback
    public final void onPostureChanged(int i) {
        this.$sendPostureUpdate.invoke(Integer.valueOf(i));
    }
}
