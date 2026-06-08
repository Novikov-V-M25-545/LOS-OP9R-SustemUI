package com.android.systemui.qs.tiles;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BluetoothTile$$ExternalSyntheticLambda1 implements BluetoothAdapter.OnMetadataChangedListener {
    public /* synthetic */ BluetoothTile f$0;

    public final void onMetadataChanged(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        BluetoothTile bluetoothTile = this.f$0;
        if (i == 18) {
            bluetoothTile.refreshState(null);
        } else {
            bluetoothTile.getClass();
        }
    }
}
