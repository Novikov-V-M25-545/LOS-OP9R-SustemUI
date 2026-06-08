package com.android.wm.shell.pip2.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.PictureInPictureParams;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PipAppIconOverlay;
import com.android.wm.shell.pip2.phone.PipTransition$$ExternalSyntheticLambda4;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipEnterAnimator extends ValueAnimator {
    public final Rect mAnimatedRect;
    public PipTransition$$ExternalSyntheticLambda4 mAnimationEndCallback;
    public PipTransition$$ExternalSyntheticLambda4 mAnimationStartCallback;
    public final AnonymousClass1 mAnimatorListener;
    public final AnonymousClass2 mAnimatorUpdateListener;
    public PipAppIconOverlay mContentOverlay;
    public final Rect mEndBounds;
    public final SurfaceControl.Transaction mFinishTransaction;
    public final Rect mInitCrop;
    public final PointF mInitPos;
    public final PointF mInitScale;
    public final SurfaceControl mLeash;
    public final float[] mMatrixTmp;
    public PipAppIconOverlaySupplier mPipAppIconOverlaySupplier;
    public final RectEvaluator mRectEvaluator;
    public final int mRotation;
    public final SurfaceControl.Transaction mStartTransaction;
    public PipSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
    public final PipSurfaceTransactionHelper mSurfaceTransactionHelper;
    public final Matrix mTransformTensor;

    /* JADX INFO: renamed from: com.android.wm.shell.pip2.animation.PipEnterAnimator$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ PipEnterAnimator this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            SurfaceControl.Transaction transaction = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) this.this$0.mSurfaceControlTransactionFactory).getTransaction();
            this.this$0.onEnterAnimationUpdate(this.this$0.getAnimatedFraction(), transaction);
            transaction.apply();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    interface PipAppIconOverlaySupplier {
        PipAppIconOverlay get(Context context, Rect rect, Rect rect2, ActivityInfo activityInfo, int i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.animation.Animator$AnimatorListener, com.android.wm.shell.pip2.animation.PipEnterAnimator$1] */
    public PipEnterAnimator(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect, int i) {
        Rect rect2 = new Rect();
        this.mAnimatedRect = rect2;
        Rect rect3 = new Rect();
        this.mEndBounds = rect3;
        this.mTransformTensor = new Matrix();
        this.mMatrixTmp = new float[9];
        this.mInitScale = new PointF();
        this.mInitPos = new PointF();
        this.mInitCrop = new Rect();
        ?? r2 = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip2.animation.PipEnterAnimator.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                PipEnterAnimator pipEnterAnimator = PipEnterAnimator.this;
                SurfaceControl.Transaction transaction3 = pipEnterAnimator.mFinishTransaction;
                if (transaction3 != null) {
                    pipEnterAnimator.onEnterAnimationUpdate(1.0f, transaction3);
                }
                PipTransition$$ExternalSyntheticLambda4 pipTransition$$ExternalSyntheticLambda4 = PipEnterAnimator.this.mAnimationEndCallback;
                if (pipTransition$$ExternalSyntheticLambda4 != null) {
                    pipTransition$$ExternalSyntheticLambda4.run();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                PipTransition$$ExternalSyntheticLambda4 pipTransition$$ExternalSyntheticLambda4 = PipEnterAnimator.this.mAnimationStartCallback;
                if (pipTransition$$ExternalSyntheticLambda4 != null) {
                    pipTransition$$ExternalSyntheticLambda4.run();
                }
                PipEnterAnimator pipEnterAnimator = PipEnterAnimator.this;
                SurfaceControl.Transaction transaction3 = pipEnterAnimator.mStartTransaction;
                if (transaction3 != null) {
                    pipEnterAnimator.onEnterAnimationUpdate(0.0f, transaction3);
                    PipEnterAnimator.this.mStartTransaction.apply();
                }
            }
        };
        this.mAnimatorListener = r2;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAnimatorUpdateListener = anonymousClass2;
        this.mLeash = surfaceControl;
        this.mStartTransaction = transaction;
        this.mFinishTransaction = transaction2;
        this.mRectEvaluator = new RectEvaluator(rect2);
        rect3.set(rect);
        this.mRotation = i;
        this.mSurfaceControlTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();
        PipEnterAnimator$$ExternalSyntheticLambda0 pipEnterAnimator$$ExternalSyntheticLambda0 = new PipEnterAnimator$$ExternalSyntheticLambda0();
        pipEnterAnimator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPipAppIconOverlaySupplier = pipEnterAnimator$$ExternalSyntheticLambda0;
        this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        setDuration(context.getResources().getInteger(R.integer.config_pipEnterAnimationDuration));
        setFloatValues(0.0f, 1.0f);
        setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        addListener(r2);
        addUpdateListener(anonymousClass2);
    }

    public final void onEnterAnimationUpdate(float f, SurfaceControl.Transaction transaction) {
        PointF pointF = this.mInitScale;
        PointF pointF2 = this.mInitPos;
        Rect rect = this.mInitCrop;
        float f2 = 1.0f - f;
        float f3 = ((pointF.x - 1.0f) * f2) + 1.0f;
        float fM = AndroidFlingSpline$$ExternalSyntheticOutline0.m(pointF.y, 1.0f, f2, 1.0f);
        float f4 = pointF2.x;
        Rect rect2 = this.mEndBounds;
        float fM2 = AndroidFlingSpline$$ExternalSyntheticOutline0.m(rect2.left, f4, f, f4);
        float f5 = pointF2.y;
        float fM3 = AndroidFlingSpline$$ExternalSyntheticOutline0.m(rect2.top, f5, f, f5);
        int i = this.mRotation;
        if (i == 3) {
            i = -1;
        }
        Rect rect3 = new Rect(this.mEndBounds);
        rect3.offsetTo(0, 0);
        this.mRectEvaluator.evaluate(f, rect, rect3);
        transaction.setCrop(this.mLeash, this.mAnimatedRect);
        this.mTransformTensor.reset();
        this.mTransformTensor.setScale(f3, fM);
        this.mTransformTensor.postTranslate(fM2, fM3);
        this.mTransformTensor.postRotate((-i) * 90.0f * f);
        transaction.setMatrix(this.mLeash, this.mTransformTensor, this.mMatrixTmp);
        this.mSurfaceTransactionHelper.round(transaction, this.mLeash, true);
        this.mSurfaceTransactionHelper.shadow(transaction, this.mLeash, true);
        PipAppIconOverlay pipAppIconOverlay = this.mContentOverlay;
        if (pipAppIconOverlay != null) {
            float f6 = 1.0f / f3;
            Rect rect4 = this.mEndBounds;
            pipAppIconOverlay.mTmpTransform.reset();
            pipAppIconOverlay.mTmpTransform.setScale(f6, f6);
            float f7 = pipAppIconOverlay.mOverlayHalfSize * f6;
            pipAppIconOverlay.mTmpTransform.postTranslate((rect4.width() / 2.0f) - f7, (rect4.height() / 2.0f) - f7);
            transaction.setMatrix(pipAppIconOverlay.mLeash, pipAppIconOverlay.mTmpTransform, pipAppIconOverlay.mTmpFloat9).setAlpha(pipAppIconOverlay.mLeash, f < 0.5f ? 0.0f : (f - 0.5f) * 2.0f);
        }
    }

    public final void setAppIconContentOverlay(Context context, Rect rect, Rect rect2, ActivityInfo activityInfo, int i) {
        SurfaceControl.Transaction transaction = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) this.mSurfaceControlTransactionFactory).getTransaction();
        PipAppIconOverlay pipAppIconOverlay = this.mContentOverlay;
        if (pipAppIconOverlay != null) {
            pipAppIconOverlay.detach(transaction);
        }
        PipAppIconOverlay pipAppIconOverlay2 = this.mPipAppIconOverlaySupplier.get(context, rect, rect2, activityInfo, i);
        this.mContentOverlay = pipAppIconOverlay2;
        if (pipAppIconOverlay2 != null) {
            pipAppIconOverlay2.attach(transaction, this.mLeash);
        }
    }

    public final void setEnterStartState(TransitionInfo.Change change) {
        PictureInPictureParams pictureInPictureParams;
        PointF pointF = this.mInitScale;
        PointF pointF2 = this.mInitPos;
        Rect rect = this.mInitCrop;
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect endAbsBounds = change.getEndAbsBounds();
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        Rect sourceRectHint = (taskInfo == null || (pictureInPictureParams = taskInfo.pictureInPictureParams) == null) ? null : pictureInPictureParams.getSourceRectHint();
        if (sourceRectHint == null) {
            sourceRectHint = new Rect(startAbsBounds);
            sourceRectHint.offsetTo(0, 0);
        }
        float fWidth = endAbsBounds.width() / sourceRectHint.width();
        float fHeight = endAbsBounds.height() / sourceRectHint.height();
        float f = 1.0f / fWidth;
        float f2 = 1.0f / fHeight;
        float f3 = 0;
        pointF.set(f, f2);
        pointF2.set((f3 * f) + startAbsBounds.left + sourceRectHint.left, (f3 * f2) + startAbsBounds.top + sourceRectHint.top);
        rect.left = PipUtils.roundOut(f3 - (sourceRectHint.left * fWidth));
        rect.top = PipUtils.roundOut(f3 - (sourceRectHint.top * fHeight));
        rect.right = PipUtils.roundOut((startAbsBounds.width() * fWidth) + rect.left);
        rect.bottom = PipUtils.roundOut((startAbsBounds.height() * fHeight) + rect.top);
    }

    public void setPipAppIconOverlaySupplier(PipAppIconOverlaySupplier pipAppIconOverlaySupplier) {
        this.mPipAppIconOverlaySupplier = pipAppIconOverlaySupplier;
    }

    public void setSurfaceControlTransactionFactory(PipSurfaceTransactionHelper.SurfaceControlTransactionFactory surfaceControlTransactionFactory) {
        this.mSurfaceControlTransactionFactory = surfaceControlTransactionFactory;
    }
}
