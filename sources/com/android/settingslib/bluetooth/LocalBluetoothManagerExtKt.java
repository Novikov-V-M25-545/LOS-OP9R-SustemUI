package com.android.settingslib.bluetooth;

import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LocalBluetoothManagerExtKt {
    public static final CallbackFlowBuilder getHeadsetAudioModeChanges(LocalBluetoothManager localBluetoothManager) {
        return FlowKt.callbackFlow(new LocalBluetoothManagerExtKt$headsetAudioModeChanges$1(localBluetoothManager, null));
    }
}
