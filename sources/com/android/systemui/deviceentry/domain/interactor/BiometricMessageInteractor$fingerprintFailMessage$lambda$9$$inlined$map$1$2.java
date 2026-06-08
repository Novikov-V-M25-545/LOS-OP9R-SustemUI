package com.android.systemui.deviceentry.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ boolean $isUdfps$inlined;
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ BiometricMessageInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1$2$1, reason: invalid class name */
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
            return BiometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor r0 = r5.this$0
            boolean r1 = r7 instanceof com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1$2.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r7
            com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1$2$1 r1 = (com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1$2.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1$2$1 r1 = new com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1$2$1
            r1.<init>(r7)
        L1a:
            java.lang.Object r7 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L39
            if (r3 != r4) goto L31
            java.lang.Object r5 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            java.lang.Object r5 = r1.L$1
            com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1$2$1 r5 = (com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1$2.AnonymousClass1) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L79
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.FlowCollector r7 = r5.$this_unsafeFlow
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.getClass()
            com.android.systemui.deviceentry.shared.model.FingerprintFailureMessage r6 = new com.android.systemui.deviceentry.shared.model.FingerprintFailureMessage
            boolean r5 = r5.$isUdfps$inlined
            if (r5 == 0) goto L53
            android.content.res.Resources r5 = r0.resources
            r0 = 17040475(0x104045b, float:2.4247696E-38)
            java.lang.String r5 = r5.getString(r0)
            goto L5c
        L53:
            android.content.res.Resources r5 = r0.resources
            r0 = 17040459(0x104044b, float:2.424765E-38)
            java.lang.String r5 = r5.getString(r0)
        L5c:
            r6.<init>(r5)
            r6.msg = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r5 = 0
            r1.L$0 = r5
            r1.L$1 = r5
            r1.L$2 = r5
            r1.L$3 = r5
            r5 = 0
            r1.I$0 = r5
            r1.label = r4
            java.lang.Object r5 = r7.emit(r6, r1)
            if (r5 != r2) goto L79
            return r2
        L79:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
