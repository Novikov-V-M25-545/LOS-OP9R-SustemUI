package com.android.settingslib.volume.data.repository;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothVolumeControl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingRepositoryImpl$volumeMap$1$1$callback$1 implements BluetoothVolumeControl.Callback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    public final void onDeviceVolumeChanged(BluetoothDevice bluetoothDevice, int i) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new AudioSharingRepositoryImpl$volumeMap$1$1$callback$1$onDeviceVolumeChanged$1(producerScope, bluetoothDevice, i, null), 3);
    }
}
