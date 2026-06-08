package com.android.systemui.statusbar.chips.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OngoingActivityChipsViewModel$special$$inlined$map$3$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ OngoingActivityChipsViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$3$2$1, reason: invalid class name */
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
            return OngoingActivityChipsViewModel$special$$inlined$map$3$2.this.emit(null, this);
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
            boolean r0 = r13 instanceof com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$3$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r13
            com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$3$2$1 r0 = (com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$3$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$3$2$1 r0 = new com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$3$2$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r11 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
            java.lang.Object r11 = r0.L$1
            com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$3$2$1 r11 = (com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$3$2.AnonymousClass1) r11
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lc4
        L30:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L38:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlinx.coroutines.flow.FlowCollector r11 = r11.$this_unsafeFlow
            com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$ChipBundle r12 = (com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel.ChipBundle) r12
            java.lang.String r13 = com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel.TAG
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r5 = r12.screenRecord
            com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r6 = r12.shareToApp
            com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r7 = r12.castToOtherDevice
            com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r8 = r12.call
            com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel[] r5 = new com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel[]{r5, r6, r7, r8}
            java.util.List r5 = java.util.Arrays.asList(r5)
            java.util.List r7 = r12.notifs
            java.util.List r5 = kotlin.collections.CollectionsKt.plus(r7, r5)
            java.util.Iterator r5 = r5.iterator()
            r7 = 3
        L6b:
            boolean r8 = r5.hasNext()
            r9 = 0
            if (r8 == 0) goto Lab
            java.lang.Object r8 = r5.next()
            com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r8 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel) r8
            boolean r10 = r8 instanceof com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active
            if (r10 == 0) goto L9d
            boolean r10 = r8.equals(r6)
            if (r10 == 0) goto L89
            com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r10 = r12.screenRecord
            boolean r10 = r10 instanceof com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active
            if (r10 == 0) goto L89
            r9 = r3
        L89:
            if (r7 <= 0) goto L99
            if (r9 != 0) goto L99
            r13.add(r8)
            com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Active r8 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active) r8
            boolean r8 = r8.isHidden
            if (r8 != 0) goto L6b
            int r7 = r7 + (-1)
            goto L6b
        L99:
            r2.add(r8)
            goto L6b
        L9d:
            boolean r9 = r8 instanceof com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Inactive
            if (r9 == 0) goto La5
            r4.add(r8)
            goto L6b
        La5:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        Lab:
            com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel r12 = new com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel
            r12.<init>(r13, r2, r4)
            r13 = 0
            r0.L$0 = r13
            r0.L$1 = r13
            r0.L$2 = r13
            r0.L$3 = r13
            r0.I$0 = r9
            r0.label = r3
            java.lang.Object r11 = r11.emit(r12, r0)
            if (r11 != r1) goto Lc4
            return r1
        Lc4:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$3$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
