package com.android.wm.shell.back;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.RemoteAnimationTarget;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.window.BackEvent;
import android.window.BackProgressAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CrossActivityBackAnimation$Callback$onBackStarted$1 implements BackProgressAnimator.ProgressCallback {
    public /* synthetic */ CrossActivityBackAnimation this$0;

    public final void onProgressUpdate(BackEvent backEvent) {
        CrossActivityBackAnimation crossActivityBackAnimation = this.this$0;
        float interpolation = crossActivityBackAnimation.gestureInterpolator.getInterpolation(backEvent.getProgress());
        crossActivityBackAnimation.gestureProgress = interpolation;
        CrossActivityBackAnimationKt.setInterpolatedRectF(crossActivityBackAnimation.currentClosingRect, crossActivityBackAnimation.startClosingRect, crossActivityBackAnimation.targetClosingRect, interpolation);
        RectF rectF = crossActivityBackAnimation.currentClosingRect;
        float touchY = backEvent.getTouchY();
        int iHeight = crossActivityBackAnimation.backAnimRect.height();
        float f = touchY - crossActivityBackAnimation.initialTouchPos.y;
        float f2 = iHeight;
        float f3 = f2 / 2.0f;
        float fMax = Math.max(0.0f, ((f2 - rectF.height()) / 2.0f) - crossActivityBackAnimation.displayBoundsMargin) * ((DecelerateInterpolator) crossActivityBackAnimation.verticalMoveInterpolator).getInterpolation(Math.min(f3, Math.abs(f)) / f3) * (f < 0.0f ? -1 : 1);
        crossActivityBackAnimation.currentClosingRect.offset(0.0f, fMax);
        RemoteAnimationTarget remoteAnimationTarget = crossActivityBackAnimation.closingTarget;
        CrossActivityBackAnimation.applyTransform$default(crossActivityBackAnimation, remoteAnimationTarget != null ? remoteAnimationTarget.leash : null, crossActivityBackAnimation.currentClosingRect, 1.0f, null, 24);
        CrossActivityBackAnimationKt.setInterpolatedRectF(crossActivityBackAnimation.currentEnteringRect, crossActivityBackAnimation.startEnteringRect, crossActivityBackAnimation.targetEnteringRect, interpolation);
        if (crossActivityBackAnimation.getAllowEnteringYShift()) {
            crossActivityBackAnimation.currentEnteringRect.offset(0.0f, fMax);
        }
        Transformation preCommitEnteringBaseTransformation = crossActivityBackAnimation.getPreCommitEnteringBaseTransformation(interpolation);
        RemoteAnimationTarget remoteAnimationTarget2 = crossActivityBackAnimation.enteringTarget;
        CrossActivityBackAnimation.applyTransform$default(crossActivityBackAnimation, remoteAnimationTarget2 != null ? remoteAnimationTarget2.leash : null, crossActivityBackAnimation.currentEnteringRect, preCommitEnteringBaseTransformation != null ? preCommitEnteringBaseTransformation.getAlpha() : 1.0f, preCommitEnteringBaseTransformation, 16);
        crossActivityBackAnimation.applyTransaction();
        crossActivityBackAnimation.background.customizeStatusBarAppearance((int) crossActivityBackAnimation.currentClosingRect.top);
        ProgressVelocityTracker progressVelocityTracker = crossActivityBackAnimation.velocityTracker;
        long frameTimeMillis = backEvent.getFrameTimeMillis();
        if (progressVelocityTracker.downTime == -1) {
            progressVelocityTracker.downTime = frameTimeMillis;
        }
        progressVelocityTracker.velocityTracker.addMovement(MotionEvent.obtain(progressVelocityTracker.downTime, frameTimeMillis, 2, interpolation, 0.0f, 0));
    }
}
