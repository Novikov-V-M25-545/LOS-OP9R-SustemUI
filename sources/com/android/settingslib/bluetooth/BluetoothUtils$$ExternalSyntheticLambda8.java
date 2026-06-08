package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothLeBroadcastReceiveState;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BluetoothUtils$$ExternalSyntheticLambda8 implements Predicate {
    public /* synthetic */ int f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        BluetoothLeBroadcastReceiveState bluetoothLeBroadcastReceiveState = (BluetoothLeBroadcastReceiveState) obj;
        return bluetoothLeBroadcastReceiveState != null && bluetoothLeBroadcastReceiveState.getBroadcastId() == this.f$0;
    }
}
