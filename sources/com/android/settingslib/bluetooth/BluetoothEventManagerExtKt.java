package com.android.settingslib.bluetooth;

import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BluetoothEventManagerExtKt {
    public static final CallbackFlowBuilder getOnProfileConnectionStateChanged(BluetoothEventManager bluetoothEventManager) {
        return FlowKt.callbackFlow(new BluetoothEventManagerExtKt$onProfileConnectionStateChanged$1(bluetoothEventManager, null));
    }
}
