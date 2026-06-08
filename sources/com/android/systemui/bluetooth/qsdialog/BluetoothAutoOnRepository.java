package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothAdapter;
import com.android.settingslib.bluetooth.BluetoothEventManager;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothAutoOnRepository {
    public final CoroutineDispatcher backgroundDispatcher;
    public final BluetoothAdapter bluetoothAdapter;
    public final Flow isAutoOn;

    public BluetoothAutoOnRepository(LocalBluetoothManager localBluetoothManager, BluetoothAdapter bluetoothAdapter, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        BluetoothEventManager bluetoothEventManager;
        this.bluetoothAdapter = bluetoothAdapter;
        this.backgroundDispatcher = coroutineDispatcher;
        this.isAutoOn = (localBluetoothManager == null || (bluetoothEventManager = localBluetoothManager.mEventManager) == null) ? FlowKt.flowOf(Boolean.FALSE) : FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new BluetoothAutoOnRepository$isAutoOn$1$1(bluetoothEventManager, null)), new BluetoothAutoOnRepository$isAutoOn$1$2(this, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
    }
}
