package com.android.systemui.statusbar.policy.bluetooth.data.repository;

import com.android.settingslib.bluetooth.BluetoothEventManager;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BluetoothRepositoryImpl$connectedDevices$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ BluetoothRepositoryImpl f$0;
    public /* synthetic */ BluetoothRepositoryImpl$connectedDevices$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BluetoothEventManager bluetoothEventManager;
        BluetoothRepositoryImpl bluetoothRepositoryImpl = this.f$0;
        BluetoothRepositoryImpl$connectedDevices$1$callback$1 bluetoothRepositoryImpl$connectedDevices$1$callback$1 = this.f$1;
        LocalBluetoothManager localBluetoothManager = bluetoothRepositoryImpl.localBluetoothManager;
        if (localBluetoothManager != null && (bluetoothEventManager = localBluetoothManager.mEventManager) != null) {
            bluetoothEventManager.unregisterCallback(bluetoothRepositoryImpl$connectedDevices$1$callback$1);
        }
        return Unit.INSTANCE;
    }
}
