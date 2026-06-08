package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothAdapter;
import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BluetoothAutoOnRepository$isAutoOnSupported$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ BluetoothAutoOnRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothAutoOnRepository$isAutoOnSupported$2(BluetoothAutoOnRepository bluetoothAutoOnRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bluetoothAutoOnRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BluetoothAutoOnRepository$isAutoOnSupported$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothAutoOnRepository$isAutoOnSupported$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean zIsAutoOnSupported = false;
        try {
            BluetoothAdapter bluetoothAdapter = this.this$0.bluetoothAdapter;
            if (bluetoothAdapter != null) {
                zIsAutoOnSupported = bluetoothAdapter.isAutoOnSupported();
            }
        } catch (Exception e) {
            Log.e("BluetoothAutoOnRepository", "Error calling isAutoOnSupported", e);
        } catch (NoSuchMethodError e2) {
            Log.e("BluetoothAutoOnRepository", "Non-existed api isAutoOnSupported", e2);
        }
        return Boolean.valueOf(zIsAutoOnSupported);
    }
}
