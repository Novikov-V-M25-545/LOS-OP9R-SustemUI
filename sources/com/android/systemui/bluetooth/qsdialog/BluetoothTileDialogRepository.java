package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothAdapter;
import com.android.settingslib.bluetooth.LocalBluetoothManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothTileDialogRepository {
    public final BluetoothAdapter bluetoothAdapter;
    public final LocalBluetoothManager localBluetoothManager;

    public BluetoothTileDialogRepository(LocalBluetoothManager localBluetoothManager, BluetoothAdapter bluetoothAdapter) {
        this.localBluetoothManager = localBluetoothManager;
        this.bluetoothAdapter = bluetoothAdapter;
    }
}
