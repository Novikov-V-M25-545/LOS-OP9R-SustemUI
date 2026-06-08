package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VolumeDialogSliderIconProvider$getAudioSharingIcon$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $isMuted;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ VolumeDialogSliderIconProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogSliderIconProvider$getAudioSharingIcon$1(boolean z, VolumeDialogSliderIconProvider volumeDialogSliderIconProvider, Continuation continuation) {
        super(2, continuation);
        this.$isMuted = z;
        this.this$0 = volumeDialogSliderIconProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VolumeDialogSliderIconProvider$getAudioSharingIcon$1 volumeDialogSliderIconProvider$getAudioSharingIcon$1 = new VolumeDialogSliderIconProvider$getAudioSharingIcon$1(this.$isMuted, this.this$0, continuation);
        volumeDialogSliderIconProvider$getAudioSharingIcon$1.L$0 = obj;
        return volumeDialogSliderIconProvider$getAudioSharingIcon$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumeDialogSliderIconProvider$getAudioSharingIcon$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
    
        if (r0.emit(r4, r8) == r1) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r8.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L27
            if (r2 == r4) goto L21
            if (r2 != r3) goto L19
            java.lang.Object r8 = r8.L$1
            android.graphics.drawable.Drawable r8 = (android.graphics.drawable.Drawable) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6a
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L21:
            int r2 = r8.I$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4d
        L27:
            kotlin.ResultKt.throwOnFailure(r9)
            boolean r9 = r8.$isMuted
            if (r9 == 0) goto L33
            r9 = 2131233180(0x7f08099c, float:1.808249E38)
        L31:
            r2 = r9
            goto L37
        L33:
            r9 = 2131233179(0x7f08099b, float:1.8082488E38)
            goto L31
        L37:
            com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider r9 = r8.this$0
            kotlin.coroutines.CoroutineContext r6 = r9.uiBackgroundContext
            com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider$getAudioSharingIcon$1$drawable$1 r7 = new com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider$getAudioSharingIcon$1$drawable$1
            r7.<init>(r9, r2, r5)
            r8.L$0 = r0
            r8.I$0 = r2
            r8.label = r4
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r6, r7, r8)
            if (r9 != r1) goto L4d
            goto L69
        L4d:
            android.graphics.drawable.Drawable r9 = (android.graphics.drawable.Drawable) r9
            com.android.systemui.common.shared.model.Icon$Loaded r4 = new com.android.systemui.common.shared.model.Icon$Loaded
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r2)
            r7 = 8
            r4.<init>(r9, r5, r6, r7)
            r8.L$0 = r5
            r8.L$1 = r5
            r8.I$0 = r2
            r8.label = r3
            java.lang.Object r8 = r0.emit(r4, r8)
            if (r8 != r1) goto L6a
        L69:
            return r1
        L6a:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider$getAudioSharingIcon$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
