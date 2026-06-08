package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$map$1$2$1, reason: invalid class name */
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
            return StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$map$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) throws java.io.IOException {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$map$1$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r12
            com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$map$1$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$map$1$2$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r10 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
            java.lang.Object r10 = r0.L$1
            com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$map$1$2$1 r10 = (com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$map$1$2.AnonymousClass1) r10
            kotlin.ResultKt.throwOnFailure(r12)
            goto L7c
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlinx.coroutines.flow.FlowCollector r10 = r10.$this_unsafeFlow
            r4 = r11
            java.util.List r4 = (java.util.List) r4
            r11 = 0
            if (r4 == 0) goto L49
            boolean r12 = r4.isEmpty()
            if (r12 == 0) goto L49
            goto L5d
        L49:
            java.util.Iterator r12 = r4.iterator()
        L4d:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L5d
            java.lang.Object r2 = r12.next()
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L4d
            r12 = r11
            goto L68
        L5d:
            r8 = 0
            r9 = 62
            java.lang.String r5 = " "
            r6 = 0
            r7 = 0
            java.lang.String r12 = kotlin.collections.CollectionsKt.joinToString$default(r4, r5, r6, r7, r8, r9)
        L68:
            r0.L$0 = r11
            r0.L$1 = r11
            r0.L$2 = r11
            r0.L$3 = r11
            r11 = 0
            r0.I$0 = r11
            r0.label = r3
            java.lang.Object r10 = r10.emit(r12, r0)
            if (r10 != r1) goto L7c
            return r1
        L7c:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
