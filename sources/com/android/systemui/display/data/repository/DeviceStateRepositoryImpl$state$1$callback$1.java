package com.android.systemui.display.data.repository;

import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import java.util.Iterator;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceStateRepositoryImpl$state$1$callback$1 implements DeviceStateManager.DeviceStateCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ DeviceStateRepositoryImpl this$0;

    public final void onDeviceStateChanged(DeviceState deviceState) {
        Object next;
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        DeviceStateRepositoryImpl deviceStateRepositoryImpl = this.this$0;
        int identifier = deviceState.getIdentifier();
        Iterator it = deviceStateRepositoryImpl.deviceStateManager.getSupportedDeviceStates().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((DeviceState) next).getIdentifier() == identifier) {
                    break;
                }
            }
        }
        DeviceState deviceState2 = (DeviceState) next;
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(deviceState2 != null ? deviceState2.hasProperties(new int[]{16, 1001}) ? DeviceStateRepository$DeviceState.REAR_DISPLAY_OUTER_DEFAULT : deviceState2.hasProperty(16) ? DeviceStateRepository$DeviceState.REAR_DISPLAY : deviceState2.hasProperty(17) ? DeviceStateRepository$DeviceState.CONCURRENT_DISPLAY : deviceState2.hasProperty(11) ? DeviceStateRepository$DeviceState.FOLDED : deviceState2.hasProperties(new int[]{12, 2}) ? DeviceStateRepository$DeviceState.HALF_FOLDED : deviceState2.hasProperty(12) ? DeviceStateRepository$DeviceState.UNFOLDED : DeviceStateRepository$DeviceState.UNKNOWN : DeviceStateRepository$DeviceState.UNKNOWN);
    }
}
