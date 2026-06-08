package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CachedBluetoothDevice$$ExternalSyntheticLambda5 implements BluetoothAdapter.OnMetadataChangedListener {
    public /* synthetic */ CachedBluetoothDevice f$0;

    public final void onMetadataChanged(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        CachedBluetoothDevice cachedBluetoothDevice = this.f$0;
        cachedBluetoothDevice.getClass();
        if (i == 18 || i == 19 || i == 20 || i == 10 || i == 13 || i == 21 || i == 11 || i == 14 || i == 22 || i == 12 || i == 15 || i == 23) {
            Log.d("CachedBluetoothDevice", "Receiving battery metadata change for device " + bluetoothDevice.getAnonymizedAddress());
            cachedBluetoothDevice.dispatchAttributesChanged();
        }
    }
}
