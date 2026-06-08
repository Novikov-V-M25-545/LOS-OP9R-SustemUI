package com.android.wm.shell.shared.startingsurface;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.window.SplashScreenView;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.startingsurface.SplashScreenExitAnimationUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplashScreenExitAnimationUtils$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ ViewGroup f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ SplashScreenExitAnimationUtils.RadialVanishAnimation f$7;
    public /* synthetic */ SplashScreenExitAnimationUtils.ShiftUpAnimation f$8;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View iconView;
        View brandingView;
        int i = this.f$0;
        int i2 = this.f$1;
        ViewGroup viewGroup = this.f$2;
        float f = this.f$3;
        float f2 = this.f$4;
        int i3 = this.f$5;
        int i4 = this.f$6;
        SplashScreenExitAnimationUtils.RadialVanishAnimation radialVanishAnimation = this.f$7;
        SplashScreenExitAnimationUtils.ShiftUpAnimation shiftUpAnimation = this.f$8;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float interpolation = ((PathInterpolator) SplashScreenExitAnimationUtils.ICON_INTERPOLATOR).getInterpolation(SplashScreenExitAnimationUtils.getProgress(fFloatValue, i2, 0L, i));
        if (viewGroup instanceof SplashScreenView) {
            SplashScreenView splashScreenView = (SplashScreenView) viewGroup;
            iconView = splashScreenView.getIconView();
            brandingView = splashScreenView.getBrandingView();
        } else {
            iconView = null;
            brandingView = null;
        }
        if (iconView != null) {
            iconView.setAlpha((1.0f - interpolation) * f);
        }
        if (brandingView != null) {
            brandingView.setAlpha((1.0f - interpolation) * f2);
        }
        float progress = SplashScreenExitAnimationUtils.getProgress(fFloatValue, i2, i3, i4);
        if (radialVanishAnimation.mVanishPaint.getShader() != null) {
            float interpolation2 = ((PathInterpolator) SplashScreenExitAnimationUtils.MASK_RADIUS_INTERPOLATOR).getInterpolation(progress);
            float interpolation3 = ((PathInterpolator) Interpolators.ALPHA_OUT).getInterpolation(progress);
            float f3 = (radialVanishAnimation.mFinishRadius * interpolation2) + 0;
            radialVanishAnimation.mVanishMatrix.setScale(f3, f3);
            Matrix matrix = radialVanishAnimation.mVanishMatrix;
            Point point = radialVanishAnimation.mCircleCenter;
            matrix.postTranslate(point.x, point.y);
            radialVanishAnimation.mVanishPaint.getShader().setLocalMatrix(radialVanishAnimation.mVanishMatrix);
            radialVanishAnimation.mVanishPaint.setAlpha(Math.round(interpolation3 * 255.0f));
            radialVanishAnimation.postInvalidate();
        }
        if (shiftUpAnimation != null) {
            TransactionPool transactionPool = shiftUpAnimation.mTransactionPool;
            SurfaceControl surfaceControl = shiftUpAnimation.mFirstWindowSurface;
            if (surfaceControl != null && surfaceControl.isValid() && shiftUpAnimation.mSplashScreenView.isAttachedToWindow()) {
                float interpolation4 = ((PathInterpolator) SplashScreenExitAnimationUtils.SHIFT_UP_INTERPOLATOR).getInterpolation(progress);
                float f4 = shiftUpAnimation.mFromYDelta;
                float fM = AndroidFlingSpline$$ExternalSyntheticOutline0.m(shiftUpAnimation.mToYDelta, f4, interpolation4, f4);
                shiftUpAnimation.mOccludeHoleView.setTranslationY(fM);
                shiftUpAnimation.mTmpTransform.setTranslate(0.0f, fM);
                SurfaceControl.Transaction transactionAcquire = transactionPool.acquire();
                transactionAcquire.setFrameTimelineVsync(Choreographer.getSfInstance().getVsyncId());
                Matrix matrix2 = shiftUpAnimation.mTmpTransform;
                Rect rect = shiftUpAnimation.mFirstWindowFrame;
                matrix2.postTranslate(rect.left, rect.top + shiftUpAnimation.mMainWindowShiftLength);
                shiftUpAnimation.mApplier.scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(shiftUpAnimation.mFirstWindowSurface).withMatrix(shiftUpAnimation.mTmpTransform).withMergeTransaction(transactionAcquire).build()});
                transactionPool.release(transactionAcquire);
            }
        }
    }
}
