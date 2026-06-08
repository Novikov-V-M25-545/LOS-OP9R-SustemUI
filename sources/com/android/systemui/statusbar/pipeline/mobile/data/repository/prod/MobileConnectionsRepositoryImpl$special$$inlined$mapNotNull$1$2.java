package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ MobileConnectionsRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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
            return MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl r0 = r7.this$0
            boolean r1 = r9 instanceof com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$1$2.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r9
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$1$2$1 r1 = (com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$1$2.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$1$2$1 r1 = new com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$1$2$1
            r1.<init>(r9)
        L1a:
            java.lang.Object r9 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            r5 = 1
            if (r3 == 0) goto L3f
            if (r3 != r5) goto L37
            java.lang.Object r7 = r1.L$4
            kotlin.Unit r7 = (kotlin.Unit) r7
            java.lang.Object r7 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
            java.lang.Object r7 = r1.L$1
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$1$2$1 r7 = (com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$1$2.AnonymousClass1) r7
            kotlin.ResultKt.throwOnFailure(r9)
            return r4
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
            com.android.systemui.util.kotlin.WithPrev r8 = (com.android.systemui.util.kotlin.WithPrev) r8
            java.lang.Object r9 = r8.previousValue
            java.lang.Integer r9 = (java.lang.Integer) r9
            java.lang.Object r8 = r8.newValue
            java.lang.Integer r8 = (java.lang.Integer) r8
            r3 = 0
            if (r9 == 0) goto L82
            if (r8 != 0) goto L54
            goto L82
        L54:
            android.telephony.SubscriptionManager r6 = r0.subscriptionManager
            int r9 = r9.intValue()
            android.telephony.SubscriptionInfo r9 = r6.getActiveSubscriptionInfo(r9)
            if (r9 == 0) goto L65
            android.os.ParcelUuid r9 = r9.getGroupUuid()
            goto L66
        L65:
            r9 = r3
        L66:
            android.telephony.SubscriptionManager r0 = r0.subscriptionManager
            int r8 = r8.intValue()
            android.telephony.SubscriptionInfo r8 = r0.getActiveSubscriptionInfo(r8)
            if (r8 == 0) goto L77
            android.os.ParcelUuid r8 = r8.getGroupUuid()
            goto L78
        L77:
            r8 = r3
        L78:
            if (r9 == 0) goto L82
            boolean r8 = r9.equals(r8)
            if (r8 == 0) goto L82
            r8 = r4
            goto L83
        L82:
            r8 = r3
        L83:
            if (r8 == 0) goto L9b
            r1.L$0 = r3
            r1.L$1 = r3
            r1.L$2 = r3
            r1.L$3 = r3
            r1.L$4 = r3
            r9 = 0
            r1.I$0 = r9
            r1.label = r5
            java.lang.Object r7 = r7.emit(r8, r1)
            if (r7 != r2) goto L9b
            return r2
        L9b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
