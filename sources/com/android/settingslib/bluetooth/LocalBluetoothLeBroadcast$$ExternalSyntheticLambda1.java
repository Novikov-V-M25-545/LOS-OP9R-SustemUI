package com.android.settingslib.bluetooth;

import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LocalBluetoothLeBroadcast$$ExternalSyntheticLambda1 implements Predicate {
    public /* synthetic */ int f$0;
    public /* synthetic */ CachedBluetoothDevice f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        LocalBluetoothProfile localBluetoothProfile = (LocalBluetoothProfile) obj;
        return localBluetoothProfile.getProfileId() != this.f$0 && localBluetoothProfile.getConnectionStatus(this.f$1.mDevice) == 2;
    }
}
