package com.android.settingslib.bluetooth;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CachedBluetoothDevice$$ExternalSyntheticLambda8 implements Runnable {
    public /* synthetic */ CachedBluetoothDevice.Callback f$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.onDeviceAttributesChanged();
    }
}
