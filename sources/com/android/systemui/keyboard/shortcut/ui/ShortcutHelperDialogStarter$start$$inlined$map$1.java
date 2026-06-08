package com.android.systemui.keyboard.shortcut.ui;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutHelperDialogStarter$start$$inlined$map$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ ShortcutHelperDialogStarter this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$start$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ ShortcutHelperDialogStarter this$0;

        /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$start$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            boolean Z$0;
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

        /* JADX WARN: Removed duplicated region for block: B:31:0x00aa A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00ab A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter r0 = r9.this$0
                boolean r1 = r11 instanceof com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$start$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r11
                com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$start$$inlined$map$1$2$1 r1 = (com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$start$$inlined$map$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$start$$inlined$map$1$2$1 r1 = new com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$start$$inlined$map$1$2$1
                r1.<init>(r11)
            L1a:
                java.lang.Object r11 = r1.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r3 = r1.label
                r4 = 2
                r5 = 1
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                r7 = 0
                if (r3 == 0) goto L55
                if (r3 == r5) goto L3f
                if (r3 != r4) goto L37
                java.lang.Object r9 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r1.L$1
                com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$start$$inlined$map$1$2$1 r9 = (com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$start$$inlined$map$1.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                return r6
            L37:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L3f:
                int r9 = r1.I$0
                java.lang.Object r10 = r1.L$5
                kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
                java.lang.Object r10 = r1.L$4
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                java.lang.Object r0 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r0 = r1.L$1
                com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$start$$inlined$map$1$2$1 r0 = (com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$start$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                kotlin.ResultKt.throwOnFailure(r11)
                goto L87
            L55:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r9 = r9.$this_unsafeFlow
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                r11 = 0
                if (r10 == 0) goto L8b
                kotlinx.coroutines.CoroutineDispatcher r3 = r0.mainDispatcher
                com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$start$1$1 r8 = new com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$start$1$1
                r8.<init>(r0, r7)
                r1.L$0 = r7
                r1.L$1 = r7
                r1.L$2 = r7
                r1.L$3 = r7
                r1.L$4 = r9
                r1.L$5 = r7
                r1.I$0 = r11
                r1.Z$0 = r10
                r1.I$1 = r11
                r1.label = r5
                java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r3, r8, r1)
                if (r10 != r2) goto L85
                goto Laa
            L85:
                r10 = r9
                r9 = r11
            L87:
                r11 = r9
                r9 = r10
            L89:
                r10 = r6
                goto L94
            L8b:
                com.android.systemui.statusbar.phone.ComponentSystemUIDialog r10 = r0.dialog
                if (r10 == 0) goto L93
                r10.dismiss()
                goto L89
            L93:
                r10 = r7
            L94:
                r1.L$0 = r7
                r1.L$1 = r7
                r1.L$2 = r7
                r1.L$3 = r7
                r1.L$4 = r7
                r1.L$5 = r7
                r1.I$0 = r11
                r1.label = r4
                java.lang.Object r9 = r9.emit(r10, r1)
                if (r9 != r2) goto Lab
            Laa:
                return r2
            Lab:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$start$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        ShortcutHelperDialogStarter shortcutHelperDialogStarter = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = shortcutHelperDialogStarter;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
