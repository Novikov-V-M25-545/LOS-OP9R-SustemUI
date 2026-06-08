package com.android.systemui.statusbar.policy.data.repository;

import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1 implements DeviceProvisionedController.DeviceProvisionedListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ DeviceProvisioningRepositoryImpl this$0;

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
    public final void onDeviceProvisionedChanged() {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Boolean.valueOf(((DeviceProvisionedControllerImpl) this.this$0.deviceProvisionedController).deviceProvisioned.get()));
    }
}
