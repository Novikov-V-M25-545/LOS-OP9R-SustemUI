package com.android.systemui.volume.dialog.sliders.domain.interactor;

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
public final class VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ VolumeDialogSliderInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ VolumeDialogSliderInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r22, kotlin.coroutines.Continuation r23) {
            /*
                r21 = this;
                r0 = r21
                r1 = r23
                boolean r2 = r1 instanceof com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                if (r2 == 0) goto L17
                r2 = r1
                com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1$2$1 r2 = (com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L17
                int r3 = r3 - r4
                r2.label = r3
                goto L1c
            L17:
                com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1$2$1 r2 = new com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1$2$1
                r2.<init>(r1)
            L1c:
                java.lang.Object r1 = r2.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r4 = r2.label
                r5 = 1
                if (r4 == 0) goto L40
                if (r4 != r5) goto L38
                java.lang.Object r0 = r2.L$4
                com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel r0 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel) r0
                java.lang.Object r0 = r2.L$3
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r0 = r2.L$1
                com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1$2$1 r0 = (com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r0
                kotlin.ResultKt.throwOnFailure(r1)
                goto La8
            L38:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L40:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlinx.coroutines.flow.FlowCollector r1 = r0.$this_unsafeFlow
                r4 = r22
                com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel r4 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel) r4
                java.util.Map r4 = r4.streamModels
                com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor r0 = r0.this$0
                com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType r0 = r0.sliderType
                int r0 = r0.getAudioStream()
                java.lang.Object r0 = com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(r0, r4)
                com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel r0 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel) r0
                r4 = 0
                if (r0 == 0) goto L8f
                int r6 = r0.levelMax
                int r7 = r0.level
                int r8 = r0.levelMin
                if (r7 < r8) goto L66
                if (r7 <= r6) goto L90
            L66:
                int r13 = kotlin.ranges.RangesKt.coerceIn(r7, r8, r6)
                int r10 = r0.stream
                boolean r11 = r0.isDynamic
                boolean r12 = r0.isActive
                int r14 = r0.levelMin
                int r15 = r0.levelMax
                boolean r6 = r0.muted
                boolean r7 = r0.muteSupported
                int r8 = r0.name
                java.lang.String r9 = r0.remoteLabel
                boolean r0 = r0.routedToBluetooth
                r19 = r9
                com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel r9 = new com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel
                r20 = r0
                r16 = r6
                r17 = r7
                r18 = r8
                r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
                r0 = r9
                goto L90
            L8f:
                r0 = r4
            L90:
                if (r0 == 0) goto La8
                r2.L$0 = r4
                r2.L$1 = r4
                r2.L$2 = r4
                r2.L$3 = r4
                r2.L$4 = r4
                r4 = 0
                r2.I$0 = r4
                r2.label = r5
                java.lang.Object r0 = r1.emit(r0, r2)
                if (r0 != r3) goto La8
                return r3
            La8:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        VolumeDialogSliderInteractor volumeDialogSliderInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = volumeDialogSliderInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
