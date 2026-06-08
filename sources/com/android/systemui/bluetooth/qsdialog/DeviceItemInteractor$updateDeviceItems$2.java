package com.android.systemui.bluetooth.qsdialog;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DeviceItemInteractor$updateDeviceItems$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ DeviceFetchTrigger $trigger;
    long J$0;
    private /* synthetic */ Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ DeviceItemInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceItemInteractor$updateDeviceItems$2(DeviceItemInteractor deviceItemInteractor, DeviceFetchTrigger deviceFetchTrigger, Context context, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceItemInteractor;
        this.$trigger = deviceFetchTrigger;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceItemInteractor$updateDeviceItems$2 deviceItemInteractor$updateDeviceItems$2 = new DeviceItemInteractor$updateDeviceItems$2(this.this$0, this.$trigger, this.$context, continuation);
        deviceItemInteractor$updateDeviceItems$2.L$0 = obj;
        return deviceItemInteractor$updateDeviceItems$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceItemInteractor$updateDeviceItems$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00dc A[EDGE_INSN: B:60:0x00dc->B:46:0x00dc BREAK  A[LOOP:0: B:30:0x00a3->B:45:0x00da], SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.DeviceItemInteractor$updateDeviceItems$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
