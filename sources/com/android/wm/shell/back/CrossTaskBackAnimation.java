package com.android.wm.shell.back;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.RemoteException;
import android.view.Choreographer;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.animation.Interpolator;
import android.window.BackMotionEvent;
import android.window.BackProgressAnimator;
import android.window.IOnBackInvokedCallback;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import com.android.internal.dynamicanimation.animation.FloatValueHolder;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.internal.dynamicanimation.animation.SpringForce;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.R;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CrossTaskBackAnimation extends ShellBackAnimation {
    public BackAnimationRunner mBackAnimationRunner;
    public boolean mBackInProgress;
    public BackAnimationBackground mBackground;
    public RectF mClosingCurrentRect;
    public Rect mClosingStartRect;
    public RemoteAnimationTarget mClosingTarget;
    public Context mContext;
    public float mCornerRadius;
    public RectF mEnteringCurrentRect;
    public Rect mEnteringStartRect;
    public RemoteAnimationTarget mEnteringTarget;
    public IRemoteAnimationFinishedCallback mFinishCallback;
    public float mGestureProgress;
    public PointF mInitialTouchPos;
    public float mInterWindowMargin;
    public boolean mIsRightEdge;
    public Interpolator mPostAnimationInterpolator;
    public FloatValueHolder mPostCommitFlingScale;
    public SpringForce mPostCommitFlingSpring;
    public BackProgressAnimator mProgressAnimator;
    public Interpolator mProgressInterpolator;
    public Rect mStartTaskRect;
    public int mStatusbarHeight;
    public float[] mTmpFloat9;
    public PointF mTouchPos;
    public SurfaceControl.Transaction mTransaction;
    public Matrix mTransformMatrix;
    public ProgressVelocityTracker mVelocityTracker;
    public float mVerticalMargin;
    public Interpolator mVerticalMoveInterpolator;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Callback extends IOnBackInvokedCallback.Default {
        public Callback() {
        }

        public final void onBackCancelled() {
            CrossTaskBackAnimation crossTaskBackAnimation = CrossTaskBackAnimation.this;
            BackProgressAnimator backProgressAnimator = crossTaskBackAnimation.mProgressAnimator;
            CrossTaskBackAnimation$Callback$$ExternalSyntheticLambda1 crossTaskBackAnimation$Callback$$ExternalSyntheticLambda1 = new CrossTaskBackAnimation$Callback$$ExternalSyntheticLambda1();
            crossTaskBackAnimation$Callback$$ExternalSyntheticLambda1.f$0 = crossTaskBackAnimation;
            VarHandle.storeStoreFence();
            backProgressAnimator.onBackCancelled(crossTaskBackAnimation$Callback$$ExternalSyntheticLambda1);
        }

        public final void onBackInvoked() {
            float f;
            CrossTaskBackAnimation.this.mProgressAnimator.reset();
            final CrossTaskBackAnimation crossTaskBackAnimation = CrossTaskBackAnimation.this;
            if (crossTaskBackAnimation.mEnteringTarget == null || crossTaskBackAnimation.mClosingTarget == null) {
                crossTaskBackAnimation.finishAnimation$1();
                return;
            }
            if (crossTaskBackAnimation.mGestureProgress < 0.1f) {
                f = -320.0f;
            } else {
                ProgressVelocityTracker progressVelocityTracker = crossTaskBackAnimation.mVelocityTracker;
                progressVelocityTracker.velocityTracker.computeCurrentVelocity(1000);
                f = -progressVelocityTracker.velocityTracker.getXVelocity();
            }
            SpringAnimation spring = new SpringAnimation(crossTaskBackAnimation.mPostCommitFlingScale, 100.0f).setStartVelocity(Math.max(-1000.0f, Math.min(0.0f, f))).setStartValue(100.0f).setMinimumVisibleChange(0.1f).setSpring(crossTaskBackAnimation.mPostCommitFlingSpring);
            spring.start();
            spring.doAnimationFrame(Choreographer.getInstance().getLastFrameTimeNanos() / 1000000);
            crossTaskBackAnimation.mEnteringCurrentRect.round(crossTaskBackAnimation.mEnteringStartRect);
            crossTaskBackAnimation.mClosingCurrentRect.round(crossTaskBackAnimation.mClosingStartRect);
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(500L);
            duration.setInterpolator(crossTaskBackAnimation.mPostAnimationInterpolator);
            CrossTaskBackAnimation$$ExternalSyntheticLambda0 crossTaskBackAnimation$$ExternalSyntheticLambda0 = new CrossTaskBackAnimation$$ExternalSyntheticLambda0();
            crossTaskBackAnimation$$ExternalSyntheticLambda0.f$0 = crossTaskBackAnimation;
            VarHandle.storeStoreFence();
            duration.addUpdateListener(crossTaskBackAnimation$$ExternalSyntheticLambda0);
            duration.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.back.CrossTaskBackAnimation.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    CrossTaskBackAnimation.this.mBackground.mCustomizer.customizeStatusBarAppearance(null);
                    CrossTaskBackAnimation.this.finishAnimation$1();
                }
            });
            duration.start();
        }

        public final void onBackProgressed(BackMotionEvent backMotionEvent) {
            CrossTaskBackAnimation.this.mProgressAnimator.onBackProgressed(backMotionEvent);
        }

        public final void onBackStarted(BackMotionEvent backMotionEvent) {
            CrossTaskBackAnimation.this.mProgressAnimator.removeOnBackCancelledFinishCallback();
            CrossTaskBackAnimation.this.mIsRightEdge = backMotionEvent.getSwipeEdge() == 1;
            CrossTaskBackAnimation.this.mInitialTouchPos.set(backMotionEvent.getTouchX(), backMotionEvent.getTouchY());
            CrossTaskBackAnimation crossTaskBackAnimation = CrossTaskBackAnimation.this;
            BackProgressAnimator backProgressAnimator = crossTaskBackAnimation.mProgressAnimator;
            CrossTaskBackAnimation$Callback$$ExternalSyntheticLambda0 crossTaskBackAnimation$Callback$$ExternalSyntheticLambda0 = new CrossTaskBackAnimation$Callback$$ExternalSyntheticLambda0();
            crossTaskBackAnimation$Callback$$ExternalSyntheticLambda0.f$0 = crossTaskBackAnimation;
            VarHandle.storeStoreFence();
            backProgressAnimator.onBackStarted(backMotionEvent, crossTaskBackAnimation$Callback$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Runner extends IRemoteAnimationRunner.Default {
        public Runner() {
        }

        public final void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            RemoteAnimationTarget remoteAnimationTarget;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -8349216159198398073L, 0, null);
            }
            for (RemoteAnimationTarget remoteAnimationTarget2 : remoteAnimationTargetArr) {
                int i2 = remoteAnimationTarget2.mode;
                if (i2 == 1) {
                    CrossTaskBackAnimation.this.mClosingTarget = remoteAnimationTarget2;
                }
                if (i2 == 0) {
                    CrossTaskBackAnimation.this.mEnteringTarget = remoteAnimationTarget2;
                }
            }
            CrossTaskBackAnimation crossTaskBackAnimation = CrossTaskBackAnimation.this;
            if (crossTaskBackAnimation.mEnteringTarget != null && (remoteAnimationTarget = crossTaskBackAnimation.mClosingTarget) != null) {
                crossTaskBackAnimation.mStartTaskRect.set(remoteAnimationTarget.windowConfiguration.getBounds());
                crossTaskBackAnimation.mStartTaskRect.offsetTo(0, 0);
                crossTaskBackAnimation.mStartTaskRect.inset(0, 0, 0, crossTaskBackAnimation.mClosingTarget.contentInsets.bottom);
                crossTaskBackAnimation.mBackground.ensureBackground(crossTaskBackAnimation.mClosingTarget.windowConfiguration.getBounds(), 4408122, crossTaskBackAnimation.mTransaction, crossTaskBackAnimation.mStatusbarHeight, null, 0.0f, crossTaskBackAnimation.mClosingTarget.taskInfo.getDisplayId());
                crossTaskBackAnimation.mInterWindowMargin = crossTaskBackAnimation.mContext.getResources().getDimension(R.dimen.cross_task_back_inter_window_margin);
                crossTaskBackAnimation.mVerticalMargin = crossTaskBackAnimation.mContext.getResources().getDimension(R.dimen.cross_task_back_vertical_margin);
            } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 2843564892737714090L, 0, null);
            }
            CrossTaskBackAnimation.this.mFinishCallback = iRemoteAnimationFinishedCallback;
        }
    }

    public static float mapRange(float f, float f2, float f3) {
        return AndroidFlingSpline$$ExternalSyntheticOutline0.m(f3, f2, f, f2);
    }

    public final void applyFlingScale(RectF rectF) {
        float fMin = Math.min(this.mPostCommitFlingScale.getValue() / 100.0f, 1.0f);
        if (fMin >= 1.0f) {
            return;
        }
        float f = rectF.right;
        float fHeight = (rectF.height() / 2.0f) + rectF.top;
        rectF.offset(-f, -fHeight);
        rectF.scale(fMin);
        rectF.offset(f, fHeight);
    }

    public final void applyTransaction$1() {
        this.mTransaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
        this.mTransaction.apply();
    }

    public final void applyTransform(SurfaceControl surfaceControl, RectF rectF, float f) {
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        float fWidth = rectF.width() / this.mStartTaskRect.width();
        this.mTransformMatrix.reset();
        this.mTransformMatrix.setScale(fWidth, fWidth);
        this.mTransformMatrix.postTranslate(rectF.left, rectF.top);
        this.mTransaction.setMatrix(surfaceControl, this.mTransformMatrix, this.mTmpFloat9).setWindowCrop(surfaceControl, this.mStartTaskRect).setCornerRadius(surfaceControl, f);
    }

    public final void finishAnimation$1() {
        RemoteAnimationTarget remoteAnimationTarget = this.mEnteringTarget;
        if (remoteAnimationTarget != null) {
            remoteAnimationTarget.leash.release();
            this.mEnteringTarget = null;
        }
        RemoteAnimationTarget remoteAnimationTarget2 = this.mClosingTarget;
        if (remoteAnimationTarget2 != null) {
            remoteAnimationTarget2.leash.release();
            this.mClosingTarget = null;
        }
        BackAnimationBackground backAnimationBackground = this.mBackground;
        if (backAnimationBackground != null) {
            SurfaceControl.Transaction transaction = this.mTransaction;
            SurfaceControl surfaceControl = backAnimationBackground.mBackgroundSurface;
            if (surfaceControl != null) {
                if (surfaceControl.isValid()) {
                    transaction.remove(backAnimationBackground.mBackgroundSurface);
                }
                backAnimationBackground.mBackgroundSurface = null;
                backAnimationBackground.mIsRequestingStatusBarAppearance = false;
            }
        }
        applyTransaction$1();
        this.mBackInProgress = false;
        this.mTransformMatrix.reset();
        this.mClosingCurrentRect.setEmpty();
        this.mInitialTouchPos.set(0.0f, 0.0f);
        this.mGestureProgress = 0.0f;
        ProgressVelocityTracker progressVelocityTracker = this.mVelocityTracker;
        progressVelocityTracker.velocityTracker.clear();
        progressVelocityTracker.downTime = -1L;
        IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.mFinishCallback;
        if (iRemoteAnimationFinishedCallback != null) {
            try {
                iRemoteAnimationFinishedCallback.onAnimationFinished();
            } catch (RemoteException unused) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[4]) {
                    ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -4706434252374524577L, 0, null);
                }
            }
            this.mFinishCallback = null;
        }
    }
}
