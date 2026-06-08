package com.android.systemui.statusbar.policy.bluetooth.data.repository;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.bluetooth.BluetoothCallback;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BluetoothRepositoryImpl$connectedDevices$1$callback$1 implements BluetoothCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ BluetoothRepositoryImpl this$0;

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onAclConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        BluetoothRepositoryImpl bluetoothRepositoryImpl = this.this$0;
        CoroutineTracingKt.launchTraced$default(bluetoothRepositoryImpl.scope, null, null, null, new BluetoothRepositoryImpl$connectedDevices$1$callback$1$onAclConnectionStateChanged$1(this.$$this$conflatedCallbackFlow, bluetoothRepositoryImpl, null), 7);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onBluetoothStateChanged(int i) {
        BluetoothRepositoryImpl bluetoothRepositoryImpl = this.this$0;
        CoroutineTracingKt.launchTraced$default(bluetoothRepositoryImpl.scope, null, null, null, new BluetoothRepositoryImpl$connectedDevices$1$callback$1$onBluetoothStateChanged$1(this.$$this$conflatedCallbackFlow, bluetoothRepositoryImpl, null), 7);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        BluetoothRepositoryImpl bluetoothRepositoryImpl = this.this$0;
        CoroutineTracingKt.launchTraced$default(bluetoothRepositoryImpl.scope, null, null, null, new BluetoothRepositoryImpl$connectedDevices$1$callback$1$onConnectionStateChanged$1(this.$$this$conflatedCallbackFlow, bluetoothRepositoryImpl, null), 7);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onProfileConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i, int i2) {
        BluetoothRepositoryImpl bluetoothRepositoryImpl = this.this$0;
        CoroutineTracingKt.launchTraced$default(bluetoothRepositoryImpl.scope, null, null, null, new BluetoothRepositoryImpl$connectedDevices$1$callback$1$onProfileConnectionStateChanged$1(this.$$this$conflatedCallbackFlow, bluetoothRepositoryImpl, null), 7);
    }
}
