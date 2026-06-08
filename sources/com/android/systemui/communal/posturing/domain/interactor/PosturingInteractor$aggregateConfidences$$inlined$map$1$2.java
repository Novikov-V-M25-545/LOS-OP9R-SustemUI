package com.android.systemui.communal.posturing.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PosturingInteractor$aggregateConfidences$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;

    /* JADX INFO: renamed from: com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$aggregateConfidences$$inlined$map$1$2$1, reason: invalid class name */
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
            return PosturingInteractor$aggregateConfidences$$inlined$map$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r18, kotlin.coroutines.Continuation r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r19
            boolean r2 = r1 instanceof com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$aggregateConfidences$$inlined$map$1$2.AnonymousClass1
            if (r2 == 0) goto L17
            r2 = r1
            com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$aggregateConfidences$$inlined$map$1$2$1 r2 = (com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$aggregateConfidences$$inlined$map$1$2.AnonymousClass1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$aggregateConfidences$$inlined$map$1$2$1 r2 = new com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$aggregateConfidences$$inlined$map$1$2$1
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L3c
            if (r4 != r5) goto L34
            java.lang.Object r0 = r2.L$3
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r0 = r2.L$1
            com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$aggregateConfidences$$inlined$map$1$2$1 r0 = (com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$aggregateConfidences$$inlined$map$1$2.AnonymousClass1) r0
            kotlin.ResultKt.throwOnFailure(r1)
            goto Lb7
        L34:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3c:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.flow.FlowCollector r0 = r0.$this_unsafeFlow
            r1 = r18
            java.util.List r1 = (java.util.List) r1
            com.android.systemui.communal.posturing.domain.model.AggregatedConfidenceState r4 = new com.android.systemui.communal.posturing.domain.model.AggregatedConfidenceState
            java.util.List r1 = kotlin.collections.CollectionsKt.toList(r1)
            r4.<init>()
            r4.rawWindow = r1
            boolean r6 = r1.isEmpty()
            r7 = 0
            if (r6 == 0) goto L59
            goto L87
        L59:
            java.util.Iterator r1 = r1.iterator()
            r9 = r7
        L5e:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L76
            java.lang.Object r6 = r1.next()
            com.android.systemui.communal.posturing.shared.model.ConfidenceLevel r6 = (com.android.systemui.communal.posturing.shared.model.ConfidenceLevel) r6
            boolean r11 = r6 instanceof com.android.systemui.communal.posturing.shared.model.ConfidenceLevel.Negative
            if (r11 == 0) goto L6f
            goto L87
        L6f:
            float r6 = r6.getConfidence()
            double r11 = (double) r6
            double r9 = r9 + r11
            goto L5e
        L76:
            java.util.List r1 = r4.rawWindow
            int r1 = r1.size()
            double r6 = (double) r1
            double r11 = r9 / r6
            r13 = 0
            r15 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r7 = kotlin.ranges.RangesKt.coerceIn(r11, r13, r15)
        L87:
            r4.avgConfidence = r7
            java.util.List r1 = r4.rawWindow
            java.lang.Object r1 = kotlin.collections.CollectionsKt.lastOrNull(r1)
            com.android.systemui.communal.posturing.shared.model.ConfidenceLevel r1 = (com.android.systemui.communal.posturing.shared.model.ConfidenceLevel) r1
            r6 = 0
            if (r1 == 0) goto L9d
            boolean r7 = r1 instanceof com.android.systemui.communal.posturing.shared.model.ConfidenceLevel.Negative
            if (r7 == 0) goto L99
            goto L9d
        L99:
            float r6 = r1.getConfidence()
        L9d:
            r4.latestConfidence = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r1 = 0
            r2.L$0 = r1
            r2.L$1 = r1
            r2.L$2 = r1
            r2.L$3 = r1
            r1 = 0
            r2.I$0 = r1
            r2.label = r5
            java.lang.Object r0 = r0.emit(r4, r2)
            if (r0 != r3) goto Lb7
            return r3
        Lb7:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$aggregateConfidences$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
