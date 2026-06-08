package com.android.systemui.volume.dialog.ui.binder;

import android.app.Dialog;
import android.view.View;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VolumeDialogViewBinder$animateVisibility$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SpringAnimation $animation;
    final /* synthetic */ Dialog $dialog;
    final /* synthetic */ Ref$ObjectRef $junkListener;
    final /* synthetic */ View $view;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VolumeDialogViewBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogViewBinder$animateVisibility$1(VolumeDialogViewBinder volumeDialogViewBinder, Ref$ObjectRef ref$ObjectRef, SpringAnimation springAnimation, View view, Dialog dialog, Continuation continuation) {
        super(2, continuation);
        this.this$0 = volumeDialogViewBinder;
        this.$junkListener = ref$ObjectRef;
        this.$animation = springAnimation;
        this.$view = view;
        this.$dialog = dialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VolumeDialogViewBinder$animateVisibility$1 volumeDialogViewBinder$animateVisibility$1 = new VolumeDialogViewBinder$animateVisibility$1(this.this$0, this.$junkListener, this.$animation, this.$view, this.$dialog, continuation);
        volumeDialogViewBinder$animateVisibility$1.L$0 = obj;
        return volumeDialogViewBinder$animateVisibility$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumeDialogViewBinder$animateVisibility$1) create((VolumeDialogVisibilityModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0087, code lost:
    
        if (com.android.systemui.volume.dialog.ui.utils.SuspendAnimatorsKt.suspendAnimate$default(r9, 1.0f, null, r8, 2) == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e9, code lost:
    
        if (com.android.systemui.volume.dialog.ui.utils.SuspendAnimatorsKt.suspendAnimate$default(r9, 0.0f, null, r8, 2) == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00eb, code lost:
    
        return r1;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder$animateVisibility$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
