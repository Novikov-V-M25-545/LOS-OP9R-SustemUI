package com.android.settingslib.bluetooth;

import com.android.settingslib.bluetooth.LocalBluetoothProfileManager;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$listener$1 implements LocalBluetoothProfileManager.ServiceListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfileManager.ServiceListener
    public final void onServiceConnected() {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$listener$1$onServiceConnected$1(producerScope, null), 3);
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfileManager.ServiceListener
    public final void onServiceDisconnected() {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$listener$1$onServiceDisconnected$1(producerScope, null), 3);
    }
}
