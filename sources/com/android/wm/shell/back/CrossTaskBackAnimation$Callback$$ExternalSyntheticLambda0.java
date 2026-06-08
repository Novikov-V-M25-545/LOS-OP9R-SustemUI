package com.android.wm.shell.back;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.animation.DecelerateInterpolator;
import android.window.BackEvent;
import android.window.BackProgressAnimator;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CrossTaskBackAnimation$Callback$$ExternalSyntheticLambda0 implements BackProgressAnimator.ProgressCallback {
    public /* synthetic */ CrossTaskBackAnimation f$0;

    public final void onProgressUpdate(BackEvent backEvent) {
        CrossTaskBackAnimation crossTaskBackAnimation = this.f$0;
        if (!crossTaskBackAnimation.mBackInProgress) {
            crossTaskBackAnimation.mBackInProgress = true;
        }
        float progress = backEvent.getProgress();
        crossTaskBackAnimation.mTouchPos.set(backEvent.getTouchX(), backEvent.getTouchY());
        float interpolation = crossTaskBackAnimation.mProgressInterpolator.getInterpolation(progress);
        ProgressVelocityTracker progressVelocityTracker = crossTaskBackAnimation.mVelocityTracker;
        long frameTimeMillis = backEvent.getFrameTimeMillis();
        float f = interpolation * 100.0f;
        if (progressVelocityTracker.downTime == -1) {
            progressVelocityTracker.downTime = frameTimeMillis;
        }
        progressVelocityTracker.velocityTracker.addMovement(MotionEvent.obtain(progressVelocityTracker.downTime, frameTimeMillis, 2, f, 0.0f, 0));
        if (crossTaskBackAnimation.mEnteringTarget == null || crossTaskBackAnimation.mClosingTarget == null) {
            return;
        }
        crossTaskBackAnimation.mGestureProgress = interpolation;
        float touchY = backEvent.getTouchY();
        int iWidth = crossTaskBackAnimation.mStartTaskRect.width();
        int iHeight = crossTaskBackAnimation.mStartTaskRect.height();
        float fMapRange = CrossTaskBackAnimation.mapRange(interpolation, 1.0f, 0.8f);
        float f2 = iWidth;
        float f3 = fMapRange * f2;
        float f4 = iHeight;
        float f5 = fMapRange * f4;
        float f6 = touchY - crossTaskBackAnimation.mInitialTouchPos.y;
        float f7 = f4 / 2.0f;
        float f8 = f4 - f5;
        float fMax = (f8 * 0.5f) + (Math.max(0.0f, (f8 / 2.0f) - crossTaskBackAnimation.mVerticalMargin) * ((DecelerateInterpolator) crossTaskBackAnimation.mVerticalMoveInterpolator).getInterpolation(Math.min(f7, Math.abs(f6)) / f7) * (f6 < 0.0f ? -1.0f : 1.0f));
        float fM = crossTaskBackAnimation.mIsRightEdge ? AndroidFlingSpline$$ExternalSyntheticOutline0.m(f2, f3, 0.5f, f3) : f2 - (interpolation * crossTaskBackAnimation.mVerticalMargin);
        float f9 = fM - f3;
        float f10 = f5 + fMax;
        crossTaskBackAnimation.mClosingCurrentRect.set(f9, fMax, fM, f10);
        RectF rectF = crossTaskBackAnimation.mEnteringCurrentRect;
        float f11 = crossTaskBackAnimation.mInterWindowMargin;
        rectF.set((f9 - f3) - f11, fMax, f9 - f11, f10);
        crossTaskBackAnimation.applyTransform(crossTaskBackAnimation.mClosingTarget.leash, crossTaskBackAnimation.mClosingCurrentRect, crossTaskBackAnimation.mCornerRadius);
        crossTaskBackAnimation.applyTransform(crossTaskBackAnimation.mEnteringTarget.leash, crossTaskBackAnimation.mEnteringCurrentRect, crossTaskBackAnimation.mCornerRadius);
        crossTaskBackAnimation.applyTransaction$1();
        crossTaskBackAnimation.mBackground.customizeStatusBarAppearance((int) fMax);
    }
}
