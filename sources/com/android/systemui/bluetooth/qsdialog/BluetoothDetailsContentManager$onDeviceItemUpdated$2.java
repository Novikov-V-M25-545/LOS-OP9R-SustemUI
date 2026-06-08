package com.android.systemui.bluetooth.qsdialog;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BluetoothDetailsContentManager$onDeviceItemUpdated$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ List $deviceItem;
    final /* synthetic */ boolean $showPairNewDevice;
    final /* synthetic */ boolean $showSeeAll;
    int I$0;
    long J$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BluetoothDetailsContentManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothDetailsContentManager$onDeviceItemUpdated$2(BluetoothDetailsContentManager bluetoothDetailsContentManager, List list, boolean z, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bluetoothDetailsContentManager;
        this.$deviceItem = list;
        this.$showSeeAll = z;
        this.$showPairNewDevice = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BluetoothDetailsContentManager$onDeviceItemUpdated$2 bluetoothDetailsContentManager$onDeviceItemUpdated$2 = new BluetoothDetailsContentManager$onDeviceItemUpdated$2(this.this$0, this.$deviceItem, this.$showSeeAll, this.$showPairNewDevice, continuation);
        bluetoothDetailsContentManager$onDeviceItemUpdated$2.L$0 = obj;
        return bluetoothDetailsContentManager$onDeviceItemUpdated$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothDetailsContentManager$onDeviceItemUpdated$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$onDeviceItemUpdated$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
