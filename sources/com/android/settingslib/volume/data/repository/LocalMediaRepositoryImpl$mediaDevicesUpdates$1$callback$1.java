package com.android.settingslib.volume.data.repository;

import com.android.settingslib.media.LocalMediaManager;
import com.android.settingslib.media.MediaDevice;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LocalMediaRepositoryImpl$mediaDevicesUpdates$1$callback$1 implements LocalMediaManager.DeviceCallback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onDeviceAttributesChanged() {
        ((ProducerCoroutine) this.$$this$callbackFlow).mo2676trySendJP2dKIU(LocalMediaRepositoryImpl$DevicesUpdate$DeviceAttributesChanged.INSTANCE);
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onDeviceListUpdate(List list) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        LocalMediaRepositoryImpl$DevicesUpdate$DeviceListUpdate localMediaRepositoryImpl$DevicesUpdate$DeviceListUpdate = new LocalMediaRepositoryImpl$DevicesUpdate$DeviceListUpdate();
        localMediaRepositoryImpl$DevicesUpdate$DeviceListUpdate.newDevices = list;
        VarHandle.storeStoreFence();
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(localMediaRepositoryImpl$DevicesUpdate$DeviceListUpdate);
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onSelectedDeviceStateChanged(MediaDevice mediaDevice) {
        ((ProducerCoroutine) this.$$this$callbackFlow).mo2676trySendJP2dKIU(LocalMediaRepositoryImpl$DevicesUpdate$SelectedDeviceStateChanged.INSTANCE);
    }
}
