package com.android.systemui.statusbar.chips.ui.viewmodel;

import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ChronometerState {
    public ParcelableSnapshotMutableLongState currentTimeMillis$delegate;
    public DerivedSnapshotState currentTimeText$delegate;
    public long eventTimeMillis;
    public boolean isEventInFuture;
    public OngoingActivityChipModel.Content.Timer.AnonymousClass1 timeSource;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            ChronometerState.this.run(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run(kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r9 = this;
            androidx.compose.runtime.ParcelableSnapshotMutableLongState r0 = r9.currentTimeMillis$delegate
            boolean r1 = r10 instanceof com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r10
            com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState$run$1 r1 = (com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState$run$1 r1 = new com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState$run$1
            r1.<init>(r10)
        L1a:
            java.lang.Object r10 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L2e
            if (r3 != r4) goto L26
            goto L2e
        L26:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L2e:
            kotlin.ResultKt.throwOnFailure(r10)
        L31:
            com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Content$Timer$1 r10 = r9.timeSource
            long r5 = r10.getCurrentTime()
            r0.setLongValue(r5)
            long r5 = r9.eventTimeMillis
            long r7 = r0.getLongValue()
            long r5 = r5 - r7
            long r5 = java.lang.Math.abs(r5)
            r7 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 % r7
            long r7 = r7 - r5
            r1.J$0 = r5
            r1.label = r4
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r7, r1)
            if (r10 != r2) goto L31
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState.run(kotlin.coroutines.jvm.internal.ContinuationImpl):void");
    }
}
