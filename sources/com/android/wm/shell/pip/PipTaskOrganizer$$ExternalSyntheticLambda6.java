package com.android.wm.shell.pip;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTaskOrganizer$$ExternalSyntheticLambda6 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ PipTaskOrganizer f$0;
    public /* synthetic */ SurfaceControl f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        PipTaskOrganizer pipTaskOrganizer = this.f$0;
        SurfaceControl surfaceControl = this.f$1;
        if (pipTaskOrganizer.mPipTransitionState.mState == 0) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3979649941011313715L, 0, "PipTaskOrganizer");
            }
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            return;
        }
        if (surfaceControl.isValid()) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            SurfaceControl.Transaction transaction = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) pipTaskOrganizer.mSurfaceControlTransactionFactory).getTransaction();
            transaction.setAlpha(surfaceControl, fFloatValue);
            transaction.apply();
        }
    }
}
