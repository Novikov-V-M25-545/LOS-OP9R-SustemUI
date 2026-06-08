package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogSliderViewModel$special$$inlined$mapNotNull$1 implements Flow {
    public /* synthetic */ StateFlowImpl $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel$special$$inlined$mapNotNull$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel$special$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel$special$$inlined$mapNotNull$1$2$1 r0 = (com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel$special$$inlined$mapNotNull$1$2$1 r0 = new com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel$special$$inlined$mapNotNull$1$2$1
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L3b
                if (r2 != r3) goto L33
                java.lang.Object r4 = r0.L$4
                java.lang.Integer r4 = (java.lang.Integer) r4
                java.lang.Object r4 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                java.lang.Object r4 = r0.L$1
                com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel$special$$inlined$mapNotNull$1$2$1 r4 = (com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L6a
            L33:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L3b:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r4 = r4.$this_unsafeFlow
                com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel$VolumeUpdate r5 = (com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel.VolumeUpdate) r5
                r6 = 0
                if (r5 == 0) goto L51
                float r5 = r5.volume
                int r5 = kotlin.math.MathKt.roundToInt(r5)
                java.lang.Integer r2 = new java.lang.Integer
                r2.<init>(r5)
                goto L52
            L51:
                r2 = r6
            L52:
                if (r2 == 0) goto L6a
                r0.L$0 = r6
                r0.L$1 = r6
                r0.L$2 = r6
                r0.L$3 = r6
                r0.L$4 = r6
                r5 = 0
                r0.I$0 = r5
                r0.label = r3
                java.lang.Object r4 = r4.emit(r2, r0)
                if (r4 != r1) goto L6a
                return r1
            L6a:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel$special$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        StateFlowImpl stateFlowImpl = this.$this_unsafeTransform$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        VarHandle.storeStoreFence();
        stateFlowImpl.collect(anonymousClass2, continuation);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }
}
