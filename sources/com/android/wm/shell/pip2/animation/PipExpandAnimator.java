package com.android.wm.shell.pip2.animation;

import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipExpandAnimator extends ValueAnimator {
    public Rect mAnimatedRect;
    public Runnable mAnimationEndCallback;
    public Runnable mAnimationStartCallback;
    public AnonymousClass1 mAnimatorListener;
    public AnonymousClass2 mAnimatorUpdateListener;
    public Rect mBaseBounds;
    public Rect mEndBounds;
    public SurfaceControl.Transaction mFinishTransaction;
    public RectEvaluator mInsetEvaluator;
    public Boolean mIsPipInDesktopMode;
    public SurfaceControl mLeash;
    public PipSurfaceTransactionHelper mPipSurfaceTransactionHelper;
    public int mRotation;
    public Rect mSourceRectHintInsets;
    public Rect mStartBounds;
    public SurfaceControl.Transaction mStartTransaction;
    public PipSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
    public Rect mZeroInsets;

    /* JADX INFO: renamed from: com.android.wm.shell.pip2.animation.PipExpandAnimator$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ PipExpandAnimator this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            SurfaceControl.Transaction transaction = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) this.this$0.mSurfaceControlTransactionFactory).getTransaction();
            PipExpandAnimator.m2641$$Nest$monExpandAnimationUpdate(this.this$0, transaction, this.this$0.getAnimatedFraction());
            transaction.apply();
        }
    }

    /* JADX INFO: renamed from: -$$Nest$monExpandAnimationUpdate, reason: not valid java name */
    public static void m2641$$Nest$monExpandAnimationUpdate(PipExpandAnimator pipExpandAnimator, SurfaceControl.Transaction transaction, float f) {
        Rect rectEvaluate = pipExpandAnimator.mInsetEvaluator.evaluate(f, pipExpandAnimator.mSourceRectHintInsets, pipExpandAnimator.mZeroInsets);
        int i = pipExpandAnimator.mRotation;
        if (i == 0) {
            PipSurfaceTransactionHelper pipSurfaceTransactionHelper = pipExpandAnimator.mPipSurfaceTransactionHelper;
            SurfaceControl surfaceControl = pipExpandAnimator.mLeash;
            Rect rect = pipExpandAnimator.mBaseBounds;
            Rect rect2 = pipExpandAnimator.mAnimatedRect;
            pipSurfaceTransactionHelper.mTmpDestinationRect.set(rect);
            pipSurfaceTransactionHelper.mTmpDestinationRect.offsetTo(0, 0);
            pipSurfaceTransactionHelper.mTmpDestinationRect.inset(rectEvaluate);
            float fMax = Math.max(rect2.width() / rect.width(), rect2.height() / rect.height());
            pipSurfaceTransactionHelper.mTmpTransform.setScale(fMax, fMax);
            transaction.setMatrix(surfaceControl, pipSurfaceTransactionHelper.mTmpTransform, pipSurfaceTransactionHelper.mTmpFloat9).setCrop(surfaceControl, pipSurfaceTransactionHelper.mTmpDestinationRect).setPosition(surfaceControl, rect2.left - (rectEvaluate.left * fMax), rect2.top - (rectEvaluate.top * fMax));
        } else {
            Rect rect3 = pipExpandAnimator.mStartBounds;
            Rect rect4 = pipExpandAnimator.mEndBounds;
            int i2 = rect4.left;
            float f2 = ((i2 - r7) * f) + rect3.left;
            int i3 = rect4.top;
            float f3 = ((i3 - r4) * f) + rect3.top;
            float f4 = f * (i == 1 ? 90.0f : -90.0f);
            PipSurfaceTransactionHelper pipSurfaceTransactionHelper2 = pipExpandAnimator.mPipSurfaceTransactionHelper;
            SurfaceControl surfaceControl2 = pipExpandAnimator.mLeash;
            Rect rect5 = pipExpandAnimator.mBaseBounds;
            Rect rect6 = pipExpandAnimator.mAnimatedRect;
            pipSurfaceTransactionHelper2.mTmpDestinationRect.set(rect5);
            pipSurfaceTransactionHelper2.mTmpDestinationRect.inset(rectEvaluate);
            int iWidth = pipSurfaceTransactionHelper2.mTmpDestinationRect.width();
            int iHeight = pipSurfaceTransactionHelper2.mTmpDestinationRect.height();
            int iWidth2 = rect6.width();
            int iHeight2 = rect6.height();
            float f5 = iWidth <= iHeight ? iWidth2 / iWidth : iHeight2 / iHeight;
            Rect rect7 = pipSurfaceTransactionHelper2.mTmpDestinationRect;
            rect7.set(0, 0, iWidth2, iHeight2);
            rect7.scale(1.0f / f5);
            rect7.offset(rectEvaluate.left, rectEvaluate.top);
            pipSurfaceTransactionHelper2.mTmpTransform.setScale(f5, f5);
            pipSurfaceTransactionHelper2.mTmpTransform.postTranslate(f2 - (rectEvaluate.left * f5), f3 - (rectEvaluate.top * f5));
            pipSurfaceTransactionHelper2.mTmpTransform.postRotate(f4);
            transaction.setMatrix(surfaceControl2, pipSurfaceTransactionHelper2.mTmpTransform, pipSurfaceTransactionHelper2.mTmpFloat9).setCrop(surfaceControl2, rect7);
        }
        pipExpandAnimator.mPipSurfaceTransactionHelper.round(transaction, pipExpandAnimator.mLeash, true);
        transaction.setShadowRadius(pipExpandAnimator.mLeash, 0.0f);
    }

    public void setSurfaceControlTransactionFactory(PipSurfaceTransactionHelper.SurfaceControlTransactionFactory surfaceControlTransactionFactory) {
        this.mSurfaceControlTransactionFactory = surfaceControlTransactionFactory;
    }
}
