package com.android.systemui.bluetooth.qsdialog;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothAutoOnInteractor {
    public final BluetoothAutoOnRepository bluetoothAutoOnRepository;
    public final Flow isEnabled;

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor$setEnabled$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return BluetoothAutoOnInteractor.this.setEnabled(false, this);
        }
    }

    public BluetoothAutoOnInteractor(BluetoothAutoOnRepository bluetoothAutoOnRepository) {
        this.bluetoothAutoOnRepository = bluetoothAutoOnRepository;
        this.isEnabled = bluetoothAutoOnRepository.isAutoOn;
    }

    public final Object isAutoOnSupported(ContinuationImpl continuationImpl) {
        BluetoothAutoOnRepository bluetoothAutoOnRepository = this.bluetoothAutoOnRepository;
        return BuildersKt.withContext(bluetoothAutoOnRepository.backgroundDispatcher, new BluetoothAutoOnRepository$isAutoOnSupported$2(bluetoothAutoOnRepository, null), continuationImpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object setEnabled(boolean r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor$setEnabled$1 r0 = (com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor$setEnabled$1 r0 = new com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor$setEnabled$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r8)
            return r5
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            boolean r7 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L48
        L3a:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.Z$0 = r7
            r0.label = r4
            java.lang.Object r8 = r6.isAutoOnSupported(r0)
            if (r8 != r1) goto L48
            goto L70
        L48:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L58
            java.lang.String r6 = "BluetoothAutoOnInteractor"
            java.lang.String r7 = "Trying to set toggle value while feature not available."
            android.util.Log.e(r6, r7)
            return r5
        L58:
            r0.Z$0 = r7
            r0.label = r3
            com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnRepository r6 = r6.bluetoothAutoOnRepository
            kotlinx.coroutines.CoroutineDispatcher r8 = r6.backgroundDispatcher
            com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnRepository$setAutoOn$2 r2 = new com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnRepository$setAutoOn$2
            r3 = 0
            r2.<init>(r6, r7, r3)
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r6 != r1) goto L6d
            goto L6e
        L6d:
            r6 = r5
        L6e:
            if (r6 != r1) goto L71
        L70:
            return r1
        L71:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor.setEnabled(boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
