package com.android.systemui.qs.panels.ui.viewmodel.toolbar;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ ToolbarViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
            return ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r13
            com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2$1 r0 = (com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2$1 r0 = new com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r11 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
            java.lang.Object r11 = r0.L$1
            com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2$1 r11 = (com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2.AnonymousClass1) r11
            kotlin.ResultKt.throwOnFailure(r13)
            goto L6a
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlinx.coroutines.flow.FlowCollector r13 = r11.$this_unsafeFlow
            com.android.systemui.qs.footer.domain.model.SecurityButtonConfig r12 = (com.android.systemui.qs.footer.domain.model.SecurityButtonConfig) r12
            r2 = 0
            if (r12 == 0) goto L55
            com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$1$1$1 r4 = new com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$1$1$1
            com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel r6 = r11.this$0
            java.lang.String r9 = "onSecurityButtonClicked(Landroid/content/Context;Lcom/android/systemui/animation/Expandable;)V"
            r10 = 0
            r5 = 2
            java.lang.Class<com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel> r7 = com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel.class
            java.lang.String r8 = "onSecurityButtonClicked"
            r4.<init>(r5, r6, r7, r8, r9, r10)
            com.android.systemui.qs.footer.ui.viewmodel.FooterActionsSecurityButtonViewModel r11 = com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt.securityButtonViewModel(r12, r4)
            goto L56
        L55:
            r11 = r2
        L56:
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.L$3 = r2
            r12 = 0
            r0.I$0 = r12
            r0.label = r3
            java.lang.Object r11 = r13.emit(r11, r0)
            if (r11 != r1) goto L6a
            return r1
        L6a:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
