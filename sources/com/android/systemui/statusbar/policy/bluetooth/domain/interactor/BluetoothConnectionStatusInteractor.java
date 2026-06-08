package com.android.systemui.statusbar.policy.bluetooth.domain.interactor;

import com.android.systemui.statusbar.policy.bluetooth.data.repository.BluetoothRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BluetoothConnectionStatusInteractor {
    public final BluetoothConnectionStatusInteractor$special$$inlined$map$2 isBluetoothConnected;
    public final BluetoothConnectionStatusInteractor$special$$inlined$map$1 maxConnectionState;

    public BluetoothConnectionStatusInteractor(BluetoothRepositoryImpl bluetoothRepositoryImpl) {
        ReadonlyStateFlow readonlyStateFlow = bluetoothRepositoryImpl.connectedDevices;
        BluetoothConnectionStatusInteractor$special$$inlined$map$1 bluetoothConnectionStatusInteractor$special$$inlined$map$1 = new BluetoothConnectionStatusInteractor$special$$inlined$map$1();
        bluetoothConnectionStatusInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        bluetoothConnectionStatusInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.maxConnectionState = bluetoothConnectionStatusInteractor$special$$inlined$map$1;
        BluetoothConnectionStatusInteractor$special$$inlined$map$2 bluetoothConnectionStatusInteractor$special$$inlined$map$2 = new BluetoothConnectionStatusInteractor$special$$inlined$map$2();
        bluetoothConnectionStatusInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = bluetoothConnectionStatusInteractor$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        this.isBluetoothConnected = bluetoothConnectionStatusInteractor$special$$inlined$map$2;
    }
}
