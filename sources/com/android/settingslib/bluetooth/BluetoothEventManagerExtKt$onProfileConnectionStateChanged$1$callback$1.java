package com.android.settingslib.bluetooth;

import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothEventManagerExtKt$onProfileConnectionStateChanged$1$callback$1 implements BluetoothCallback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onProfileConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i, int i2) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new BluetoothEventManagerExtKt$onProfileConnectionStateChanged$1$callback$1$onProfileConnectionStateChanged$1(producerScope, cachedBluetoothDevice, i, i2, null), 3);
    }
}
