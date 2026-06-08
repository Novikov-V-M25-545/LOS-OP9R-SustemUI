package com.android.systemui.display.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayStateRepositoryImpl$special$$inlined$map$6$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ DisplayStateRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.display.data.repository.DisplayStateRepositoryImpl$special$$inlined$map$6$2$1, reason: invalid class name */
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
            return DisplayStateRepositoryImpl$special$$inlined$map$6$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.display.data.repository.DisplayStateRepositoryImpl$special$$inlined$map$6$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.display.data.repository.DisplayStateRepositoryImpl$special$$inlined$map$6$2$1 r0 = (com.android.systemui.display.data.repository.DisplayStateRepositoryImpl$special$$inlined$map$6$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.display.data.repository.DisplayStateRepositoryImpl$special$$inlined$map$6$2$1 r0 = new com.android.systemui.display.data.repository.DisplayStateRepositoryImpl$special$$inlined$map$6$2$1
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
            com.android.systemui.display.data.repository.DisplayStateRepositoryImpl$special$$inlined$map$6$2$1 r4 = (com.android.systemui.display.data.repository.DisplayStateRepositoryImpl$special$$inlined$map$6$2.AnonymousClass1) r4
            kotlin.ResultKt.throwOnFailure(r6)
            goto L7d
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.FlowCollector r6 = r4.$this_unsafeFlow
            android.view.DisplayInfo r5 = (android.view.DisplayInfo) r5
            com.android.systemui.display.data.repository.DisplayStateRepositoryImpl r4 = r4.this$0
            int r2 = r5.logicalWidth
            int r5 = r5.logicalHeight
            int r5 = java.lang.Math.min(r2, r5)
            android.content.Context r4 = r4.context
            android.content.res.Resources r4 = r4.getResources()
            android.content.res.Configuration r4 = r4.getConfiguration()
            int r4 = r4.densityDpi
            float r4 = (float) r4
            r2 = 160(0xa0, float:2.24E-43)
            float r2 = (float) r2
            float r4 = r4 / r2
            float r5 = (float) r5
            float r5 = r5 / r4
            r4 = 1142292480(0x44160000, float:600.0)
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            r5 = 0
            if (r4 < 0) goto L64
            r4 = r3
            goto L65
        L64:
            r4 = r5
        L65:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.L$3 = r2
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r4 = r6.emit(r4, r0)
            if (r4 != r1) goto L7d
            return r1
        L7d:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.display.data.repository.DisplayStateRepositoryImpl$special$$inlined$map$6$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
