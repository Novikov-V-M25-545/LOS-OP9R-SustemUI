package com.android.settingslib.bluetooth;

import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CachedBluetoothDevice$$ExternalSyntheticLambda2 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CachedBluetoothDevice$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((Integer) obj).intValue() > -1;
            case 1:
                return ((LocalBluetoothProfile) obj) instanceof LeAudioProfile;
            case 2:
                return ((LocalBluetoothProfile) obj) instanceof HidProfile;
            case 3:
                return ((CachedBluetoothDevice) obj).mDevice.isConnected();
            default:
                LocalBluetoothProfile localBluetoothProfile = (LocalBluetoothProfile) obj;
                return (localBluetoothProfile instanceof HearingAidProfile) || (localBluetoothProfile instanceof HapClientProfile);
        }
    }
}
