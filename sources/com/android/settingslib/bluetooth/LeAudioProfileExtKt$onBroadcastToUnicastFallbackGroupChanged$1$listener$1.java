package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothLeAudio;
import android.bluetooth.BluetoothLeAudioCodecStatus;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LeAudioProfileExtKt$onBroadcastToUnicastFallbackGroupChanged$1$listener$1 implements BluetoothLeAudio.Callback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    public final void onBroadcastToUnicastFallbackGroupChanged(int i) {
        ((ProducerCoroutine) this.$$this$callbackFlow).mo2676trySendJP2dKIU(Integer.valueOf(i));
    }

    public final void onCodecConfigChanged(int i, BluetoothLeAudioCodecStatus bluetoothLeAudioCodecStatus) {
    }

    public final void onGroupNodeAdded(BluetoothDevice bluetoothDevice, int i) {
    }

    public final void onGroupNodeRemoved(BluetoothDevice bluetoothDevice, int i) {
    }

    public final void onGroupStatusChanged(int i, int i2) {
    }
}
