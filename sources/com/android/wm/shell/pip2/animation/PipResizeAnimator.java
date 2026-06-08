package com.android.wm.shell.pip2.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipResizeAnimator extends ValueAnimator {
    public final Rect mAnimatedRect;
    public Runnable mAnimationEndCallback;
    public final AnonymousClass1 mAnimatorListener;
    public final AnonymousClass2 mAnimatorUpdateListener;
    public final Rect mBaseBounds;
    public final float mDelta;
    public final Rect mEndBounds;
    public final SurfaceControl.Transaction mFinishTx;
    public final SurfaceControl mLeash;
    public final Rect mStartBounds;
    public final SurfaceControl.Transaction mStartTx;
    public PipSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
    public final PipSurfaceTransactionHelper mSurfaceTransactionHelper;

    /* JADX INFO: renamed from: com.android.wm.shell.pip2.animation.PipResizeAnimator$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ PipResizeAnimator this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            SurfaceControl.Transaction transaction = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) this.this$0.mSurfaceControlTransactionFactory).getTransaction();
            float animatedFraction = 1.0f - this.this$0.getAnimatedFraction();
            PipResizeAnimator pipResizeAnimator = this.this$0;
            PipResizeAnimator.m2642$$Nest$smsetBoundsAndRotation(transaction, pipResizeAnimator.mLeash, pipResizeAnimator.mBaseBounds, pipResizeAnimator.mAnimatedRect, animatedFraction * pipResizeAnimator.mDelta, pipResizeAnimator.mSurfaceTransactionHelper);
            transaction.apply();
        }
    }

    /* JADX INFO: renamed from: -$$Nest$smsetBoundsAndRotation, reason: not valid java name */
    public static void m2642$$Nest$smsetBoundsAndRotation(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Rect rect, Rect rect2, float f, PipSurfaceTransactionHelper pipSurfaceTransactionHelper) {
        Matrix matrix = new Matrix();
        float fWidth = rect2.width() / rect.width();
        matrix.setScale(fWidth, rect2.height() / rect.height());
        matrix.postTranslate(rect2.left, rect2.top);
        matrix.postRotate(f, rect2.centerX(), rect2.centerY());
        transaction.setMatrix(surfaceControl, matrix, new float[9]).setCornerRadius(surfaceControl, pipSurfaceTransactionHelper.mCornerRadius / fWidth);
        pipSurfaceTransactionHelper.shadow(transaction, surfaceControl, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.animation.Animator$AnimatorListener, com.android.wm.shell.pip2.animation.PipResizeAnimator$1] */
    public PipResizeAnimator(PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect, Rect rect2, Rect rect3, int i, float f) {
        Rect rect4 = new Rect();
        this.mBaseBounds = rect4;
        Rect rect5 = new Rect();
        this.mStartBounds = rect5;
        Rect rect6 = new Rect();
        this.mEndBounds = rect6;
        Rect rect7 = new Rect();
        this.mAnimatedRect = rect7;
        ?? r4 = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip2.animation.PipResizeAnimator.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                PipResizeAnimator pipResizeAnimator = PipResizeAnimator.this;
                SurfaceControl.Transaction transaction3 = pipResizeAnimator.mFinishTx;
                if (transaction3 != null) {
                    PipResizeAnimator.m2642$$Nest$smsetBoundsAndRotation(transaction3, pipResizeAnimator.mLeash, pipResizeAnimator.mBaseBounds, pipResizeAnimator.mEndBounds, 0.0f, pipResizeAnimator.mSurfaceTransactionHelper);
                }
                Runnable runnable = PipResizeAnimator.this.mAnimationEndCallback;
                if (runnable != null) {
                    runnable.run();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                PipResizeAnimator.this.getClass();
                PipResizeAnimator pipResizeAnimator = PipResizeAnimator.this;
                SurfaceControl.Transaction transaction3 = pipResizeAnimator.mStartTx;
                if (transaction3 != null) {
                    PipResizeAnimator.m2642$$Nest$smsetBoundsAndRotation(transaction3, pipResizeAnimator.mLeash, pipResizeAnimator.mBaseBounds, pipResizeAnimator.mStartBounds, pipResizeAnimator.mDelta, pipResizeAnimator.mSurfaceTransactionHelper);
                    PipResizeAnimator.this.mStartTx.apply();
                }
            }
        };
        this.mAnimatorListener = r4;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAnimatorUpdateListener = anonymousClass2;
        this.mLeash = surfaceControl;
        this.mStartTx = transaction;
        this.mFinishTx = transaction2;
        this.mSurfaceControlTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();
        rect4.set(rect);
        rect5.set(rect2);
        rect7.set(rect2);
        rect6.set(rect3);
        this.mDelta = f;
        this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        RectEvaluator rectEvaluator = new RectEvaluator(rect7);
        setObjectValues(rect2, rect3);
        setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        addListener(r4);
        addUpdateListener(anonymousClass2);
        setEvaluator(rectEvaluator);
        setDuration(i);
    }

    public void setSurfaceControlTransactionFactory(PipSurfaceTransactionHelper.SurfaceControlTransactionFactory surfaceControlTransactionFactory) {
        this.mSurfaceControlTransactionFactory = surfaceControlTransactionFactory;
    }
}
