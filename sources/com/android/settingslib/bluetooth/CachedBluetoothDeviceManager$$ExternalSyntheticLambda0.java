package com.android.settingslib.bluetooth;

import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CachedBluetoothDeviceManager$$ExternalSyntheticLambda0 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CachedBluetoothDeviceManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
        switch (this.$r8$classId) {
            case 0:
                if (cachedBluetoothDevice.mDevice.getBondState() == 10) {
                }
                break;
            case 1:
                if (cachedBluetoothDevice.mDevice.getBondState() == 10) {
                }
                break;
            default:
                if (cachedBluetoothDevice.mDevice.getBondState() != 12) {
                }
                break;
        }
        return false;
    }
}
