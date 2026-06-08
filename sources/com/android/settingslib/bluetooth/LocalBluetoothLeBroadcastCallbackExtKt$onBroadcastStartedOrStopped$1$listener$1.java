package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothLeBroadcast;
import android.bluetooth.BluetoothLeBroadcastMetadata;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1 implements BluetoothLeBroadcast.Callback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    public final void onBroadcastStartFailed(int i) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1$onBroadcastStartFailed$1(producerScope, null), 3);
    }

    public final void onBroadcastStarted(int i, int i2) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1$onBroadcastStarted$1(producerScope, null), 3);
    }

    public final void onBroadcastStopFailed(int i) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1$onBroadcastStopFailed$1(producerScope, null), 3);
    }

    public final void onBroadcastStopped(int i, int i2) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1$onBroadcastStopped$1(producerScope, null), 3);
    }

    public final void onBroadcastMetadataChanged(int i, BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata) {
    }

    public final void onBroadcastUpdateFailed(int i, int i2) {
    }

    public final void onBroadcastUpdated(int i, int i2) {
    }

    public final void onPlaybackStarted(int i, int i2) {
    }

    public final void onPlaybackStopped(int i, int i2) {
    }
}
