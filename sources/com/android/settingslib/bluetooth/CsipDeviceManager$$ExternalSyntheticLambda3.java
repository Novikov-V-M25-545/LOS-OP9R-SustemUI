package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothDevice;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CsipDeviceManager$$ExternalSyntheticLambda3 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CsipDeviceManager f$0;

    public /* synthetic */ CsipDeviceManager$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return CsipDeviceManager.isDeviceConnected((CachedBluetoothDevice) obj);
            default:
                return !BluetoothUtils.hasConnectedBroadcastSourceForBtDevice((BluetoothDevice) obj, this.f$0.mBtManager);
        }
    }
}
