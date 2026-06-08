package com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordChipViewModel$special$$inlined$map$2 implements Flow {
    public /* synthetic */ SafeFlow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2$2$1, reason: invalid class name */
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
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2$2$1 r0 = (com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2$2$1 r0 = new com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2$2$1 r7 = (com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L87
            L2f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L37:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
                com.android.systemui.util.kotlin.WithPrev r8 = (com.android.systemui.util.kotlin.WithPrev) r8
                java.lang.Object r9 = r8.previousValue
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r9 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel) r9
                java.lang.Object r8 = r8.newValue
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r8 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel) r8
                boolean r2 = r9 instanceof com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active
                if (r2 == 0) goto L72
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Active r9 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active) r9
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Content r9 = r9.content
                boolean r2 = r9 instanceof com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content.Timer
                if (r2 == 0) goto L72
                boolean r2 = r8 instanceof com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active
                if (r2 == 0) goto L72
                r2 = r8
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Active r2 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active) r2
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Content r4 = r2.content
                boolean r5 = r4 instanceof com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content.Timer
                if (r5 == 0) goto L72
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Content$Timer r4 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content.Timer) r4
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Content$Timer r9 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content.Timer) r9
                long r8 = r9.startTimeMs
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Content$Timer$1 r5 = r4.timeSource
                boolean r4 = r4.isEventInFuture
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Content$Timer r6 = new com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Content$Timer
                r6.<init>(r8, r5, r4)
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Active r8 = com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active.copy$default(r2, r6)
            L72:
                r9 = 0
                r0.L$0 = r9
                r0.L$1 = r9
                r0.L$2 = r9
                r0.L$3 = r9
                r9 = 0
                r0.I$0 = r9
                r0.label = r3
                java.lang.Object r7 = r7.emit(r8, r0)
                if (r7 != r1) goto L87
                return r1
            L87:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        SafeFlow safeFlow = this.$this_unsafeTransform$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        VarHandle.storeStoreFence();
        Object objCollect = safeFlow.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
