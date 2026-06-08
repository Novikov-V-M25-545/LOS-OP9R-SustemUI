package com.android.wm.shell.splitscreen;

import android.animation.ValueAnimator;
import android.view.Choreographer;
import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda5 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ StageCoordinator f$0;
    public /* synthetic */ SurfaceControl f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        StageCoordinator stageCoordinator = this.f$0;
        SurfaceControl surfaceControl = this.f$1;
        SurfaceControl.Transaction transaction = this.f$2;
        if (surfaceControl != null) {
            stageCoordinator.getClass();
            if (surfaceControl.isValid()) {
                transaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
                transaction.setAlpha(surfaceControl, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                transaction.apply();
                return;
            }
        }
        stageCoordinator.mDividerFadeInAnimator.cancel();
    }
}
