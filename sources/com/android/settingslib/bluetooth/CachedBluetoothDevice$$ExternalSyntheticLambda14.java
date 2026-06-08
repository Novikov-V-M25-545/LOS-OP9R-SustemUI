package com.android.settingslib.bluetooth;

import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CachedBluetoothDevice$$ExternalSyntheticLambda14 implements Predicate {
    public /* synthetic */ CachedBluetoothDevice f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        CachedBluetoothDevice cachedBluetoothDevice = this.f$0;
        LocalBluetoothProfile localBluetoothProfile = (LocalBluetoothProfile) obj;
        if (localBluetoothProfile instanceof LeAudioProfile) {
            return ((LeAudioProfile) localBluetoothProfile).isEnabled(cachedBluetoothDevice.mDevice);
        }
        cachedBluetoothDevice.getClass();
        return false;
    }
}
