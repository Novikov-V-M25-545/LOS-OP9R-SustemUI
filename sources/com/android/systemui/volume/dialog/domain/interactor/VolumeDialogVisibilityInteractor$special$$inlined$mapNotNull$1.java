package com.android.systemui.volume.dialog.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1 implements Flow {
    public /* synthetic */ ChannelLimitedFlowMerge $this_unsafeTransform$inlined;
    public /* synthetic */ VolumeDialogVisibilityInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ VolumeDialogVisibilityInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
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
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1$2$1 r0 = (com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1$2$1 r0 = new com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1$2$1
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 0
                if (r2 == 0) goto L62
                r6 = 1
                if (r2 == r6) goto L3c
                if (r2 != r3) goto L34
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$1
                com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1$2$1 r6 = (com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto Lb0
            L34:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L3c:
                int r6 = r0.I$0
                java.lang.Object r7 = r0.L$6
                com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel r7 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel) r7
                java.lang.Object r2 = r0.L$5
                com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel r2 = (com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel) r2
                java.lang.Object r2 = r0.L$4
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r2 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                java.lang.Object r5 = r0.L$1
                com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1$2$1 r5 = (com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 == 0) goto L5f
                r7 = r4
                goto L95
            L5f:
                com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel$Visible r7 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel.Visible) r7
                goto L95
            L62:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r2 = r6.$this_unsafeFlow
                com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel r7 = (com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel) r7
                boolean r6 = r7 instanceof com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel.DismissRequested
                if (r6 == 0) goto L78
                com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel$Dismissed r6 = new com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel$Dismissed
                com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel$DismissRequested r7 = (com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel.DismissRequested) r7
                int r7 = r7.reason
                r6.<init>(r7)
            L76:
                r7 = r6
                goto L94
            L78:
                boolean r6 = r7 instanceof com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel.ShowRequested
                if (r6 == 0) goto L93
                com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel$Visible r6 = new com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel$Visible
                com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel$ShowRequested r7 = (com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel.ShowRequested) r7
                int r8 = r7.reason
                boolean r5 = r7.keyguardLocked
                int r7 = r7.lockTaskModeState
                r6.<init>()
                r6.reason = r8
                r6.keyguardLocked = r5
                r6.lockTaskModeState = r7
                java.lang.invoke.VarHandle.storeStoreFence()
                goto L76
            L93:
                r7 = r4
            L94:
                r6 = 0
            L95:
                if (r7 == 0) goto Lb0
                r0.L$0 = r4
                r0.L$1 = r4
                r0.L$2 = r4
                r0.L$3 = r4
                r0.L$4 = r4
                r0.L$5 = r4
                r0.L$6 = r4
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r6 = r2.emit(r7, r0)
                if (r6 != r1) goto Lb0
                return r1
            Lb0:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        ChannelLimitedFlowMerge channelLimitedFlowMerge = this.$this_unsafeTransform$inlined;
        VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = volumeDialogVisibilityInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = channelLimitedFlowMerge.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
