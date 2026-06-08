package com.android.systemui.keyguard.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ Ref$ObjectRef $startState$inlined;
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ BouncerToGoneFlows this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2$1, reason: invalid class name */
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
            return BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2$1 r0 = (com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2$1 r0 = new com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r8 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
            java.lang.Object r8 = r0.L$1
            com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2$1 r8 = (com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2.AnonymousClass1) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L98
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows r2 = r8.this$0
            kotlin.jvm.internal.Ref$ObjectRef r8 = r8.$startState$inlined
            java.lang.Object r8 = r8.element
            com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$StartState r8 = (com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows.StartState) r8
            r2.getClass()
            float r2 = (float) r3
            float r2 = r2 - r9
            boolean r9 = r8.willRunDismissFromKeyguard
            float r4 = r8.shadeNotifAlpha
            float r5 = r8.shadeBehindAlpha
            boolean r6 = r8.isShadeExpanded
            if (r9 == 0) goto L63
            if (r6 == 0) goto L63
            com.android.systemui.keyguard.shared.model.ScrimAlpha r8 = new com.android.systemui.keyguard.shared.model.ScrimAlpha
            float r5 = r5 * r2
            float r4 = r4 * r2
            r8.<init>(r3, r5, r4)
            goto L83
        L63:
            r7 = 0
            if (r9 == 0) goto L6f
            if (r6 != 0) goto L6f
            com.android.systemui.keyguard.shared.model.ScrimAlpha r8 = new com.android.systemui.keyguard.shared.model.ScrimAlpha
            r9 = 7
            r8.<init>(r9, r7, r7)
            goto L83
        L6f:
            boolean r9 = r8.leaveShadeOpen
            if (r9 == 0) goto L79
            com.android.systemui.keyguard.shared.model.ScrimAlpha r8 = new com.android.systemui.keyguard.shared.model.ScrimAlpha
            r8.<init>(r3, r5, r4)
            goto L83
        L79:
            com.android.systemui.keyguard.shared.model.ScrimAlpha r9 = new com.android.systemui.keyguard.shared.model.ScrimAlpha
            float r8 = r8.bouncerBehindAlpha
            float r8 = r8 * r2
            r2 = 5
            r9.<init>(r2, r8, r7)
            r8 = r9
        L83:
            r9 = 0
            r0.L$0 = r9
            r0.L$1 = r9
            r0.L$2 = r9
            r0.L$3 = r9
            r9 = 0
            r0.I$0 = r9
            r0.label = r3
            java.lang.Object r8 = r10.emit(r8, r0)
            if (r8 != r1) goto L98
            return r1
        L98:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
