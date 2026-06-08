package com.android.systemui.statusbar.policy.bluetooth.data.repository;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.statusbar.policy.BluetoothControllerImpl;
import com.android.systemui.statusbar.policy.BluetoothControllerImpl$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.policy.BluetoothControllerImpl$$ExternalSyntheticLambda1;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BluetoothRepositoryImpl {
    public final CoroutineDispatcher bgDispatcher;
    public final ReadonlyStateFlow connectedDevices;
    public final LocalBluetoothManager localBluetoothManager;
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.bluetooth.data.repository.BluetoothRepositoryImpl$fetchConnectionStatusInBackground$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ConnectionStatusFetchedCallback $callback;
        final /* synthetic */ Collection $currentDevices;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Collection collection, ConnectionStatusFetchedCallback connectionStatusFetchedCallback, Continuation continuation) {
            super(2, continuation);
            this.$currentDevices = collection;
            this.$callback = connectionStatusFetchedCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BluetoothRepositoryImpl.this.new AnonymousClass1(this.$currentDevices, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BluetoothRepositoryImpl bluetoothRepositoryImpl = BluetoothRepositoryImpl.this;
                Collection collection = this.$currentDevices;
                this.label = 1;
                obj = BuildersKt.withContext(bluetoothRepositoryImpl.bgDispatcher, new BluetoothRepositoryImpl$fetchConnectionStatus$2(bluetoothRepositoryImpl, collection, null), this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ConnectionStatusModel connectionStatusModel = (ConnectionStatusModel) obj;
            BluetoothControllerImpl bluetoothControllerImpl = ((BluetoothControllerImpl$$ExternalSyntheticLambda0) this.$callback).f$0;
            List list = connectionStatusModel.connectedDevices;
            int i2 = connectionStatusModel.maxConnectionState;
            synchronized (bluetoothControllerImpl.mConnectedDevices) {
                bluetoothControllerImpl.mConnectedDevices.clear();
                bluetoothControllerImpl.mConnectedDevices.addAll(list);
            }
            if (i2 != bluetoothControllerImpl.mConnectionState) {
                bluetoothControllerImpl.mConnectionState = i2;
                bluetoothControllerImpl.mHandler.sendEmptyMessage(2);
            }
            Executor executor = bluetoothControllerImpl.mBackgroundExecutor;
            BluetoothControllerImpl$$ExternalSyntheticLambda1 bluetoothControllerImpl$$ExternalSyntheticLambda1 = new BluetoothControllerImpl$$ExternalSyntheticLambda1();
            bluetoothControllerImpl$$ExternalSyntheticLambda1.f$0 = bluetoothControllerImpl;
            VarHandle.storeStoreFence();
            executor.execute(bluetoothControllerImpl$$ExternalSyntheticLambda1);
            int batteryLevel = !bluetoothControllerImpl.mConnectedDevices.isEmpty() ? ((CachedBluetoothDevice) ((ArrayList) bluetoothControllerImpl.mConnectedDevices).get(0)).mDevice.getBatteryLevel() : -1;
            if (batteryLevel != bluetoothControllerImpl.mBatteryLevel) {
                bluetoothControllerImpl.mBatteryLevel = batteryLevel;
                bluetoothControllerImpl.mHandler.sendEmptyMessage(2);
            }
            return Unit.INSTANCE;
        }
    }

    public BluetoothRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, LocalBluetoothManager localBluetoothManager) {
        this.scope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.localBluetoothManager = localBluetoothManager;
        this.connectedDevices = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new BluetoothRepositoryImpl$connectedDevices$1(this, null)), new BluetoothRepositoryImpl$connectedDevices$2(this, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), EmptyList.INSTANCE);
    }

    public final void fetchConnectionStatusInBackground(Collection collection, BluetoothControllerImpl$$ExternalSyntheticLambda0 bluetoothControllerImpl$$ExternalSyntheticLambda0) {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(collection, bluetoothControllerImpl$$ExternalSyntheticLambda0, null), 7);
    }
}
