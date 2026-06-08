package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.volume.domain.interactor.AudioModeInteractor;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceItemInteractor {
    public final AudioModeInteractor audioModeInteractor;
    public final AudioSharingInteractor audioSharingInteractor;
    public final CoroutineDispatcher backgroundDispatcher;
    public final BluetoothAdapter bluetoothAdapter;
    public final BluetoothTileDialogRepository bluetoothTileDialogRepository;
    public final List deviceItemDisplayPriority;
    public final List deviceItemFactoryList;
    public final ReadonlySharedFlow deviceItemUpdateRequest;
    public final LocalBluetoothManager localBluetoothManager;
    public final BluetoothTileDialogLogger logger;
    public final SharedFlowImpl mutableDeviceItemUpdate = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5);
    public final StateFlowImpl mutableShowSeeAllUpdate = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    public final SystemClock systemClock;

    public DeviceItemInteractor(BluetoothTileDialogRepository bluetoothTileDialogRepository, AudioSharingInteractor audioSharingInteractor, BluetoothAdapter bluetoothAdapter, LocalBluetoothManager localBluetoothManager, SystemClock systemClock, BluetoothTileDialogLogger bluetoothTileDialogLogger, List list, List list2, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, AudioModeInteractor audioModeInteractor) {
        this.bluetoothTileDialogRepository = bluetoothTileDialogRepository;
        this.audioSharingInteractor = audioSharingInteractor;
        this.bluetoothAdapter = bluetoothAdapter;
        this.localBluetoothManager = localBluetoothManager;
        this.systemClock = systemClock;
        this.logger = bluetoothTileDialogLogger;
        this.deviceItemFactoryList = list;
        this.deviceItemDisplayPriority = list2;
        this.backgroundDispatcher = coroutineDispatcher;
        this.audioModeInteractor = audioModeInteractor;
        this.deviceItemUpdateRequest = FlowKt.shareIn(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new DeviceItemInteractor$deviceItemUpdateRequest$1(this, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 0);
    }

    public final Object updateDeviceItems$frameworks__base__packages__SystemUI__android_common__SystemUI_core(Context context, DeviceFetchTrigger deviceFetchTrigger, SuspendLambda suspendLambda) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new DeviceItemInteractor$updateDeviceItems$2(this, deviceFetchTrigger, context, null), suspendLambda);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
