package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothLeBroadcast;
import android.bluetooth.BluetoothLeBroadcastMetadata;
import kotlin.Unit;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$listener$1 implements BluetoothLeBroadcast.Callback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    public final void onBroadcastMetadataChanged(int i, BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata) {
        ((ProducerCoroutine) this.$$this$callbackFlow).mo2676trySendJP2dKIU(Unit.INSTANCE);
    }

    public final void onBroadcastStartFailed(int i) {
    }

    public final void onBroadcastStopFailed(int i) {
    }

    public final void onBroadcastStarted(int i, int i2) {
    }

    public final void onBroadcastStopped(int i, int i2) {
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
