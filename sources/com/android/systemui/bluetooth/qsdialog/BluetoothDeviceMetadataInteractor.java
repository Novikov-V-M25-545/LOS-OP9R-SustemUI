package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothAdapter;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__DistinctKt;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothDeviceMetadataInteractor {
    public static final Companion Companion = null;
    public final CoroutineDispatcher backgroundDispatcher;
    public final BluetoothAdapter bluetoothAdapter;
    public final Executor executor;
    public final BluetoothTileDialogLogger logger;
    public final ChannelFlowTransformLatest metadataUpdate;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final Set access$getCachedBluetoothDevices(List list) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                DeviceItem deviceItem = (DeviceItem) it.next();
                CollectionsKt__MutableCollectionsKt.addAll(CollectionsKt.plus((Iterable) deviceItem.cachedBluetoothDevice.mMemberDevices, (Collection) Collections.singletonList(deviceItem.cachedBluetoothDevice)), linkedHashSet);
            }
            return linkedHashSet;
        }
    }

    public BluetoothDeviceMetadataInteractor(DeviceItemInteractor deviceItemInteractor, BluetoothAdapter bluetoothAdapter, BluetoothTileDialogLogger bluetoothTileDialogLogger, Executor executor, CoroutineDispatcher coroutineDispatcher) {
        this.bluetoothAdapter = bluetoothAdapter;
        this.logger = bluetoothTileDialogLogger;
        this.executor = executor;
        this.backgroundDispatcher = coroutineDispatcher;
        this.metadataUpdate = FlowKt.transformLatest(FlowKt__DistinctKt.distinctUntilChangedBy$FlowKt__DistinctKt(new ReadonlySharedFlow(deviceItemInteractor.mutableDeviceItemUpdate), new BluetoothDeviceMetadataInteractor$$ExternalSyntheticLambda0(), FlowKt__DistinctKt.defaultAreEquivalent), new BluetoothDeviceMetadataInteractor$special$$inlined$flatMapLatest$1(null, this));
    }
}
