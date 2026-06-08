package com.android.settingslib.bluetooth;

import android.util.Log;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CachedBluetoothDeviceManager$$ExternalSyntheticLambda3 implements Predicate {
    public /* synthetic */ String f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
        boolean zEquals = cachedBluetoothDevice.mDevice.getAddress().equals(this.f$0);
        if (zEquals) {
            Log.d("CachedBluetoothDeviceManager", "Remove instance for identity address " + cachedBluetoothDevice);
        }
        return zEquals;
    }
}
