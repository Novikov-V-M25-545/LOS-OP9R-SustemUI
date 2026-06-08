package com.android.systemui.bluetooth.qsdialog;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BluetoothAutoOnRepository$isAutoOn$1$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ BluetoothAutoOnRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothAutoOnRepository$isAutoOn$1$2(BluetoothAutoOnRepository bluetoothAutoOnRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bluetoothAutoOnRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BluetoothAutoOnRepository$isAutoOn$1$2 bluetoothAutoOnRepository$isAutoOn$1$2 = new BluetoothAutoOnRepository$isAutoOn$1$2(this.this$0, continuation);
        bluetoothAutoOnRepository$isAutoOn$1$2.L$0 = obj;
        return bluetoothAutoOnRepository$isAutoOn$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothAutoOnRepository$isAutoOn$1$2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
    
        if (r0.emit(r7, r6) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.Object r0 = r6.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r6.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L25
            if (r2 == r4) goto L1d
            if (r2 != r3) goto L15
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4b
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1d:
            java.lang.Object r0 = r6.L$1
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3e
        L25:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnRepository r7 = r6.this$0
            r6.L$0 = r5
            r6.L$1 = r0
            r6.label = r4
            kotlinx.coroutines.CoroutineDispatcher r2 = r7.backgroundDispatcher
            com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnRepository$isAutoOnEnabled$2 r4 = new com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnRepository$isAutoOnEnabled$2
            r4.<init>(r7, r5)
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r6)
            if (r7 != r1) goto L3e
            goto L4a
        L3e:
            r6.L$0 = r5
            r6.L$1 = r5
            r6.label = r3
            java.lang.Object r6 = r0.emit(r7, r6)
            if (r6 != r1) goto L4b
        L4a:
            return r1
        L4b:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnRepository$isAutoOn$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
