package com.android.systemui.keyguard.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$3$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ DeviceEntrySideFpsOverlayInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$3$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$3$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor r7 = r6.this$0
            com.android.keyguard.KeyguardUpdateMonitor r0 = r7.keyguardUpdateMonitor
            boolean r1 = r8 instanceof com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$3$2.AnonymousClass1
            if (r1 == 0) goto L17
            r1 = r8
            com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$3$2$1 r1 = (com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$3$2.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.label = r2
            goto L1c
        L17:
            com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$3$2$1 r1 = new com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$3$2$1
            r1.<init>(r8)
        L1c:
            java.lang.Object r8 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L3b
            if (r3 != r4) goto L33
            java.lang.Object r6 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            java.lang.Object r6 = r1.L$1
            com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$3$2$1 r6 = (com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$3$2.AnonymousClass1) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8c
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
            com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor r8 = r7.primaryBouncerInteractor
            boolean r3 = r8.isBouncerShowing()
            r5 = 0
            if (r3 == 0) goto L73
            com.android.systemui.bouncer.data.repository.KeyguardBouncerRepositoryImpl r8 = r8.repository
            boolean r8 = r8.isPrimaryBouncerStartingDisappearAnimation()
            if (r8 != 0) goto L73
            android.content.Context r7 = r7.context
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2131034195(0x7f050053, float:1.76789E38)
            boolean r7 = r7.getBoolean(r8)
            if (r7 == 0) goto L73
            boolean r7 = r0.isFingerprintDetectionRunning()
            if (r7 == 0) goto L73
            r0.getClass()
            android.hardware.biometrics.BiometricSourceType r7 = android.hardware.biometrics.BiometricSourceType.FINGERPRINT
            boolean r7 = r0.isUnlockingWithBiometricAllowed(r7)
            if (r7 == 0) goto L73
            r7 = r4
            goto L74
        L73:
            r7 = r5
        L74:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            r8 = 0
            r1.L$0 = r8
            r1.L$1 = r8
            r1.L$2 = r8
            r1.L$3 = r8
            r1.I$0 = r5
            r1.label = r4
            java.lang.Object r6 = r6.emit(r7, r1)
            if (r6 != r2) goto L8c
            return r2
        L8c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$3$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
