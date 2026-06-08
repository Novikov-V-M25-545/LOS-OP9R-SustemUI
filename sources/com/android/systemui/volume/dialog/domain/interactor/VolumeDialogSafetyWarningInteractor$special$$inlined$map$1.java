package com.android.systemui.volume.dialog.domain.interactor;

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
public final class VolumeDialogSafetyWarningInteractor$special$$inlined$map$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ VolumeDialogVisibilityInteractor $visibilityInteractor$inlined;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogSafetyWarningInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ VolumeDialogVisibilityInteractor $visibilityInteractor$inlined;

        /* JADX INFO: renamed from: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogSafetyWarningInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00b2, code lost:
        
            if (r9.emit(r7, r0) != r1) goto L31;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.android.systemui.volume.dialog.domain.interactor.VolumeDialogSafetyWarningInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.systemui.volume.dialog.domain.interactor.VolumeDialogSafetyWarningInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.volume.dialog.domain.interactor.VolumeDialogSafetyWarningInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.volume.dialog.domain.interactor.VolumeDialogSafetyWarningInteractor$special$$inlined$map$1$2$1 r0 = new com.android.systemui.volume.dialog.domain.interactor.VolumeDialogSafetyWarningInteractor$special$$inlined$map$1$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L56
                if (r2 == r4) goto L3c
                if (r2 != r3) goto L34
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.android.systemui.volume.dialog.domain.interactor.VolumeDialogSafetyWarningInteractor$special$$inlined$map$1$2$1 r7 = (com.android.systemui.volume.dialog.domain.interactor.VolumeDialogSafetyWarningInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto Lb5
            L34:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3c:
                int r7 = r0.I$0
                java.lang.Object r8 = r0.L$6
                com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel r8 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel) r8
                java.lang.Object r8 = r0.L$5
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                java.lang.Object r8 = r0.L$4
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r2 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                java.lang.Object r2 = r0.L$1
                com.android.systemui.volume.dialog.domain.interactor.VolumeDialogSafetyWarningInteractor$special$$inlined$map$1$2$1 r2 = (com.android.systemui.volume.dialog.domain.interactor.VolumeDialogSafetyWarningInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r2
                kotlin.ResultKt.throwOnFailure(r9)
                goto L8e
            L56:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel r8 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel) r8
                com.android.systemui.volume.dialog.shared.model.VolumeDialogSafetyWarningModel r8 = r8.isShowingSafetyWarning
                boolean r2 = r8 instanceof com.android.systemui.volume.dialog.shared.model.VolumeDialogSafetyWarningModel.Visible
                r6 = 0
                if (r2 == 0) goto L93
                com.android.systemui.volume.dialog.shared.model.VolumeDialogSafetyWarningModel$Visible r8 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogSafetyWarningModel.Visible) r8
                int r8 = r8.flags
                r8 = r8 & 1025(0x401, float:1.436E-42)
                if (r8 != 0) goto L98
                com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor r7 = r7.$visibilityInteractor$inlined
                kotlinx.coroutines.flow.ReadonlyStateFlow r7 = r7.dialogVisibility
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r0.L$4 = r9
                r0.L$5 = r5
                r0.L$6 = r5
                r0.I$0 = r6
                r0.I$1 = r6
                r0.label = r4
                java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.first(r0, r7)
                if (r7 != r1) goto L8b
                goto Lb4
            L8b:
                r8 = r9
                r9 = r7
                r7 = r6
            L8e:
                boolean r4 = r9 instanceof com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel.Visible
                r6 = r7
                r9 = r8
                goto L98
            L93:
                boolean r7 = r8 instanceof com.android.systemui.volume.dialog.shared.model.VolumeDialogSafetyWarningModel.Invisible
                if (r7 == 0) goto Lb8
                r4 = r6
            L98:
                java.lang.Boolean r7 = java.lang.Boolean.valueOf(r4)
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r0.L$4 = r5
                r0.L$5 = r5
                r0.L$6 = r5
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r7 = r9.emit(r7, r0)
                if (r7 != r1) goto Lb5
            Lb4:
                return r1
            Lb5:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            Lb8:
                kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
                r7.<init>()
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogSafetyWarningInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor = this.$visibilityInteractor$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.$visibilityInteractor$inlined = volumeDialogVisibilityInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
