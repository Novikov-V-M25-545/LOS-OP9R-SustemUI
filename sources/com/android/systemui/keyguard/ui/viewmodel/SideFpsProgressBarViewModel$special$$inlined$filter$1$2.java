package com.android.systemui.keyguard.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SideFpsProgressBarViewModel$special$$inlined$filter$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$filter$1$2$1, reason: invalid class name */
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
            return SideFpsProgressBarViewModel$special$$inlined$filter$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$filter$1$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$filter$1$2$1 r0 = (com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$filter$1$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$filter$1$2$1 r0 = new com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$filter$1$2$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            java.lang.Object r4 = r0.L$1
            com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$filter$1$2$1 r4 = (com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$filter$1$2.AnonymousClass1) r4
            kotlin.ResultKt.throwOnFailure(r6)
            goto L6c
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.FlowCollector r4 = r4.$this_unsafeFlow
            r6 = r5
            com.android.systemui.keyguard.shared.model.FingerprintAuthenticationStatus r6 = (com.android.systemui.keyguard.shared.model.FingerprintAuthenticationStatus) r6
            boolean r2 = r6 instanceof com.android.systemui.keyguard.shared.model.AcquiredFingerprintAuthenticationStatus
            if (r2 == 0) goto L57
            com.android.systemui.keyguard.shared.model.AcquiredFingerprintAuthenticationStatus r6 = (com.android.systemui.keyguard.shared.model.AcquiredFingerprintAuthenticationStatus) r6
            com.android.systemui.biometrics.shared.model.AuthenticationReason r6 = r6.authenticationReason
            com.android.systemui.biometrics.shared.model.AuthenticationReason$DeviceEntryAuthentication r2 = com.android.systemui.biometrics.shared.model.AuthenticationReason.DeviceEntryAuthentication.INSTANCE
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L57
            com.android.systemui.biometrics.shared.model.AuthenticationReason$BiometricPromptAuthentication r2 = com.android.systemui.biometrics.shared.model.AuthenticationReason.BiometricPromptAuthentication.INSTANCE
            boolean r6 = r6.equals(r2)
            if (r6 == 0) goto L6c
        L57:
            r6 = 0
            r0.L$0 = r6
            r0.L$1 = r6
            r0.L$2 = r6
            r0.L$3 = r6
            r6 = 0
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L6c
            return r1
        L6c:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$filter$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
