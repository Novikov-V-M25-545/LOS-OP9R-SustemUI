package com.android.systemui.statusbar.policy.bluetooth.data.repository;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class BluetoothRepositoryImpl$connectedDevices$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ BluetoothRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.bluetooth.data.repository.BluetoothRepositoryImpl$connectedDevices$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ BluetoothRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BluetoothRepositoryImpl bluetoothRepositoryImpl, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothRepositoryImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BluetoothRepositoryImpl bluetoothRepositoryImpl = this.this$0;
                this.label = 1;
                if (BuildersKt.withContext(bluetoothRepositoryImpl.bgDispatcher, new BluetoothRepositoryImpl$getCurrentConnectedDevices$2(bluetoothRepositoryImpl, null), this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothRepositoryImpl$connectedDevices$2(BluetoothRepositoryImpl bluetoothRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bluetoothRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BluetoothRepositoryImpl$connectedDevices$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BluetoothRepositoryImpl$connectedDevices$2 bluetoothRepositoryImpl$connectedDevices$2 = (BluetoothRepositoryImpl$connectedDevices$2) create((FlowCollector) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        bluetoothRepositoryImpl$connectedDevices$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        BluetoothRepositoryImpl bluetoothRepositoryImpl = this.this$0;
        CoroutineTracingKt.launchTraced$default(bluetoothRepositoryImpl.scope, null, null, null, new AnonymousClass1(bluetoothRepositoryImpl, null), 7);
        return Unit.INSTANCE;
    }
}
