package com.android.systemui.volume.dialog.domain.interactor;

import com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VolumeDialogCsdWarningInteractor$csdWarning$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ VolumeDialogCsdWarningModel $model;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogCsdWarningInteractor$csdWarning$2$1(VolumeDialogCsdWarningModel volumeDialogCsdWarningModel, Continuation continuation) {
        super(2, continuation);
        this.$model = volumeDialogCsdWarningModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VolumeDialogCsdWarningInteractor$csdWarning$2$1 volumeDialogCsdWarningInteractor$csdWarning$2$1 = new VolumeDialogCsdWarningInteractor$csdWarning$2$1(this.$model, continuation);
        volumeDialogCsdWarningInteractor$csdWarning$2$1.L$0 = obj;
        return volumeDialogCsdWarningInteractor$csdWarning$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumeDialogCsdWarningInteractor$csdWarning$2$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
    
        if (r0.emit(null, r7) != r1) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r7.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L27
            if (r2 == r5) goto L23
            if (r2 == r4) goto L1f
            if (r2 != r3) goto L17
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5d
        L17:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1f:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L51
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L40
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel r8 = r7.$model
            com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel$Visible r8 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel.Visible) r8
            int r8 = r8.warning
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r8)
            r7.L$0 = r0
            r7.label = r5
            java.lang.Object r8 = r0.emit(r2, r7)
            if (r8 != r1) goto L40
            goto L5c
        L40:
            com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel r8 = r7.$model
            com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel$Visible r8 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel.Visible) r8
            long r5 = r8.duration
            r7.L$0 = r0
            r7.label = r4
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.m2668delayVtjQ1oo(r5, r7)
            if (r8 != r1) goto L51
            goto L5c
        L51:
            r8 = 0
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r7 = r0.emit(r8, r7)
            if (r7 != r1) goto L5d
        L5c:
            return r1
        L5d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCsdWarningInteractor$csdWarning$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
