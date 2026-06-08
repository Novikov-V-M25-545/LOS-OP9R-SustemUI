package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothLeBroadcastMetadata;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LocalBluetoothLeBroadcast$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ LocalBluetoothLeBroadcast f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        LocalBluetoothLeBroadcast localBluetoothLeBroadcast = this.f$0;
        localBluetoothLeBroadcast.getClass();
        return ((BluetoothLeBroadcastMetadata) obj).getBroadcastId() == localBluetoothLeBroadcast.mBroadcastId;
    }
}
