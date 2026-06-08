package com.android.systemui.statusbar.policy.bluetooth.data.repository;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.CachedBluetoothDeviceManager;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class BluetoothRepositoryImpl$getCurrentConnectedDevices$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ BluetoothRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothRepositoryImpl$getCurrentConnectedDevices$2(BluetoothRepositoryImpl bluetoothRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bluetoothRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BluetoothRepositoryImpl$getCurrentConnectedDevices$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothRepositoryImpl$getCurrentConnectedDevices$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CachedBluetoothDeviceManager cachedBluetoothDeviceManager;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LocalBluetoothManager localBluetoothManager = this.this$0.localBluetoothManager;
        if (localBluetoothManager == null || (cachedBluetoothDeviceManager = localBluetoothManager.mCachedDeviceManager) == null) {
            return EmptyList.INSTANCE;
        }
        Collection cachedDevicesCopy = cachedBluetoothDeviceManager.getCachedDevicesCopy();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : cachedDevicesCopy) {
            if (((CachedBluetoothDevice) obj2).isConnected()) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
