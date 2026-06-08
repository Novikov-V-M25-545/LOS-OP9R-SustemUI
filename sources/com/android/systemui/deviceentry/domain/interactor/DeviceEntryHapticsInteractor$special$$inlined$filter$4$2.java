package com.android.systemui.deviceentry.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryHapticsInteractor$special$$inlined$filter$4$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ DeviceEntryHapticsInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$4$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return DeviceEntryHapticsInteractor$special$$inlined$filter$4$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$4$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$4$2$1 r0 = (com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$4$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$4$2$1 r0 = new com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$4$2$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            java.lang.Object r6 = r0.L$1
            com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$4$2$1 r6 = (com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$4$2.AnonymousClass1) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7d
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
            r2 = r7
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r4 = r2.component1()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.lang.Object r2 = r2.component2()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r5 = 0
            if (r4 == 0) goto L5b
            if (r2 != 0) goto L59
            goto L5b
        L59:
            r2 = r5
            goto L5c
        L5b:
            r2 = r3
        L5c:
            if (r2 != 0) goto L67
            com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor r6 = r6.this$0
            com.android.keyguard.logging.BiometricUnlockLogger r6 = r6.logger
            java.lang.String r4 = "Skip error haptic. Power button is down."
            r6.d(r4)
        L67:
            if (r2 == 0) goto L7d
            r6 = 0
            r0.L$0 = r6
            r0.L$1 = r6
            r0.L$2 = r6
            r0.L$3 = r6
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r6 = r8.emit(r7, r0)
            if (r6 != r1) goto L7d
            return r1
        L7d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$4$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
