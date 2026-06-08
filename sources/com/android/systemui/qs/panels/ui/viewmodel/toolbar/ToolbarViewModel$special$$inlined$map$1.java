package com.android.systemui.qs.panels.ui.viewmodel.toolbar;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ToolbarViewModel$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ ToolbarViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ ToolbarViewModel this$0;

        /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            int I$2;
            int I$3;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
            /*
                r11 = this;
                com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel r2 = r11.this$0
                boolean r0 = r13 instanceof com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L16
                r0 = r13
                com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$special$$inlined$map$1$2$1 r0 = (com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r1 & r3
                if (r4 == 0) goto L16
                int r1 = r1 - r3
                r0.label = r1
            L14:
                r13 = r0
                goto L1c
            L16:
                com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$special$$inlined$map$1$2$1 r0 = new com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$special$$inlined$map$1$2$1
                r0.<init>(r13)
                goto L14
            L1c:
                java.lang.Object r0 = r13.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r7 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r13.label
                r8 = 0
                r9 = 2
                if (r1 == 0) goto L67
                r11 = 1
                if (r1 == r11) goto L40
                if (r1 != r9) goto L38
                java.lang.Object r11 = r13.L$3
                kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
                java.lang.Object r11 = r13.L$1
                com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$special$$inlined$map$1$2$1 r11 = (com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r11
                kotlin.ResultKt.throwOnFailure(r0)
                goto La8
            L38:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L40:
                int r12 = r13.I$0
                java.lang.Object r1 = r13.L$7
                com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel$SettingsActionViewModel r1 = (com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel.SettingsActionViewModel) r1
                java.lang.Object r1 = r13.L$6
                com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel$SettingsActionViewModel r1 = (com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel.SettingsActionViewModel) r1
                java.lang.Object r2 = r13.L$5
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r2 = r13.L$4
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                java.lang.Object r3 = r13.L$3
                kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
                java.lang.Object r3 = r13.L$1
                com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$special$$inlined$map$1$2$1 r3 = (com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r3
                kotlin.ResultKt.throwOnFailure(r0)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L88
                r8 = r11
                goto L88
            L67:
                kotlin.ResultKt.throwOnFailure(r0)
                kotlinx.coroutines.flow.FlowCollector r11 = r11.$this_unsafeFlow
                java.lang.Number r12 = (java.lang.Number) r12
                r12.intValue()
                com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel$SettingsActionViewModel r12 = new com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel$SettingsActionViewModel
                android.view.ContextThemeWrapper r10 = r2.qsThemedContext
                com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$settingsButtonViewModel$2$1 r0 = new com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$settingsButtonViewModel$2$1
                java.lang.String r5 = "onSettingsButtonClicked(Lcom/android/systemui/animation/Expandable;)V"
                r6 = 0
                r1 = 1
                java.lang.Class<com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel> r3 = com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel.class
                java.lang.String r4 = "onSettingsButtonClicked"
                r0.<init>(r1, r2, r3, r4, r5, r6)
                r12.<init>(r10, r0)
                r2 = r11
                r1 = r12
                r12 = r8
            L88:
                r11 = 0
                if (r8 != 0) goto L8c
                goto L8d
            L8c:
                r1 = r11
            L8d:
                r13.L$0 = r11
                r13.L$1 = r11
                r13.L$2 = r11
                r13.L$3 = r11
                r13.L$4 = r11
                r13.L$5 = r11
                r13.L$6 = r11
                r13.L$7 = r11
                r13.I$0 = r12
                r13.label = r9
                java.lang.Object r11 = r2.emit(r1, r13)
                if (r11 != r7) goto La8
                return r7
            La8:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ ToolbarViewModel$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                ToolbarViewModel toolbarViewModel = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = toolbarViewModel;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            default:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                ToolbarViewModel toolbarViewModel2 = this.this$0;
                ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2 toolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2 = new ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2();
                toolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                toolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2.this$0 = toolbarViewModel2;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(toolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
        }
    }
}
