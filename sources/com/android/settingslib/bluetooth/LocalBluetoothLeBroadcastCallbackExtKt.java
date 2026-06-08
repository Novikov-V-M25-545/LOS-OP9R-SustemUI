package com.android.settingslib.bluetooth;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LocalBluetoothLeBroadcastCallbackExtKt {
    public static final Flow getOnBroadcastMetadataChanged(LocalBluetoothLeBroadcast localBluetoothLeBroadcast) {
        return FlowKt.buffer$default(FlowKt.callbackFlow(new LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1(localBluetoothLeBroadcast, null)), -1, 2);
    }

    public static final Flow getOnBroadcastStartedOrStopped(LocalBluetoothLeBroadcast localBluetoothLeBroadcast) {
        return FlowKt.buffer$default(FlowKt.callbackFlow(new LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1(localBluetoothLeBroadcast, null)), -1, 2);
    }
}
