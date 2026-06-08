package com.android.systemui.qs.tiles;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BluetoothTile$$ExternalSyntheticLambda2 implements CachedBluetoothDevice.Callback {
    public /* synthetic */ BluetoothTile f$0;

    @Override // com.android.settingslib.bluetooth.CachedBluetoothDevice.Callback
    public final void onDeviceAttributesChanged() {
        this.f$0.refreshState(null);
    }
}
