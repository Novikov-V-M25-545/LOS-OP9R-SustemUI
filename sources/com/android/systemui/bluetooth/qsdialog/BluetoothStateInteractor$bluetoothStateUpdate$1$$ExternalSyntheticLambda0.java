package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.BluetoothEventManager;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BluetoothStateInteractor$bluetoothStateUpdate$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ BluetoothStateInteractor f$0;
    public /* synthetic */ BluetoothStateInteractor$bluetoothStateUpdate$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BluetoothEventManager bluetoothEventManager;
        BluetoothStateInteractor bluetoothStateInteractor = this.f$0;
        BluetoothStateInteractor$bluetoothStateUpdate$1$listener$1 bluetoothStateInteractor$bluetoothStateUpdate$1$listener$1 = this.f$1;
        LocalBluetoothManager localBluetoothManager = bluetoothStateInteractor.localBluetoothManager;
        if (localBluetoothManager != null && (bluetoothEventManager = localBluetoothManager.mEventManager) != null) {
            bluetoothEventManager.unregisterCallback(bluetoothStateInteractor$bluetoothStateUpdate$1$listener$1);
        }
        return Unit.INSTANCE;
    }
}
