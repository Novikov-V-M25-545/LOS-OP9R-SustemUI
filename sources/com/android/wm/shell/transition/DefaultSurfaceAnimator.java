package com.android.wm.shell.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Insets;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.transition.TransitionAnimationHelper;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DefaultSurfaceAnimator {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class AnimationAdapter implements ValueAnimator.AnimatorUpdateListener {
        public Choreographer mChoreographer;
        public final SurfaceControl mLeash;
        public SurfaceControl.Transaction mTransaction;

        public AnimationAdapter(SurfaceControl surfaceControl) {
            Objects.requireNonNull(surfaceControl, "leash is null in AnimationAdapter constructor");
            this.mLeash = surfaceControl;
        }

        public abstract void applyTransformation(long j, ValueAnimator valueAnimator);

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            applyTransformation(valueAnimator.getAnimatedFraction() >= 1.0f ? valueAnimator.getDuration() : Math.min(valueAnimator.getDuration(), valueAnimator.getCurrentPlayTime()), valueAnimator);
            if (this.mChoreographer == null) {
                this.mChoreographer = Choreographer.getInstance();
            }
            this.mTransaction.setFrameTimelineVsync(this.mChoreographer.getVsyncId());
            this.mTransaction.apply();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultAnimationAdapter extends AnimationAdapter {
        public Animation mAnim;
        public Rect mAnimClipRect;
        public Rect mClipRect;
        public float mCornerRadius;
        public float[] mMatrix;
        public Point mPosition;
        public TransitionAnimationHelper.RoundedContentPerDisplay mRoundedContentBounds;
        public Transformation mTransformation;
        public int mWindowBottom;

        @Override // com.android.wm.shell.transition.DefaultSurfaceAnimator.AnimationAdapter
        public final void applyTransformation(long j, ValueAnimator valueAnimator) {
            boolean z;
            Transformation transformation = this.mTransformation;
            SurfaceControl.Transaction transaction = this.mTransaction;
            SurfaceControl surfaceControl = this.mLeash;
            transformation.clear();
            this.mAnim.getTransformation(j, transformation);
            if (this.mPosition != null) {
                Matrix matrix = transformation.getMatrix();
                Point point = this.mPosition;
                matrix.postTranslate(point.x, point.y);
            }
            transaction.setMatrix(surfaceControl, transformation.getMatrix(), this.mMatrix);
            transaction.setAlpha(surfaceControl, transformation.getAlpha());
            Rect rect = this.mClipRect;
            if (rect != null) {
                TransitionAnimationHelper.RoundedContentPerDisplay roundedContentPerDisplay = this.mRoundedContentBounds;
                if (roundedContentPerDisplay != null) {
                    rect.bottom = Math.min(roundedContentPerDisplay.mBounds.bottom, this.mWindowBottom);
                }
                this.mAnimClipRect.set(this.mClipRect);
                boolean z2 = true;
                if (transformation.hasClipRect()) {
                    this.mAnimClipRect.intersectUnchecked(transformation.getClipRect());
                    z = true;
                } else {
                    z = false;
                }
                Insets insets = transformation.getInsets();
                Insets insets2 = Insets.NONE;
                Insets insetsMin = Insets.min(insets, insets2);
                if (!insetsMin.equals(insets2)) {
                    this.mAnimClipRect.inset(insetsMin);
                    z = true;
                }
                if (this.mCornerRadius <= 0.0f || !this.mAnim.hasRoundedCorners()) {
                    z2 = z;
                } else {
                    transaction.setCornerRadius(surfaceControl, this.mCornerRadius);
                }
                if (z2) {
                    transaction.setWindowCrop(surfaceControl, this.mAnimClipRect);
                }
            }
        }
    }

    public static void buildSurfaceAnimation(ArrayList arrayList, Animation animation, SurfaceControl surfaceControl, Runnable runnable, TransactionPool transactionPool, ShellExecutor shellExecutor, Point point, float f, Rect rect, TransitionAnimationHelper.RoundedContentPerDisplay roundedContentPerDisplay) {
        DefaultAnimationAdapter defaultAnimationAdapter = new DefaultAnimationAdapter(surfaceControl);
        defaultAnimationAdapter.mTransformation = new Transformation();
        defaultAnimationAdapter.mMatrix = new float[9];
        defaultAnimationAdapter.mAnim = animation;
        if (point == null || (point.x == 0 && point.y == 0)) {
            point = null;
        }
        defaultAnimationAdapter.mPosition = point;
        Rect rect2 = (rect == null || rect.isEmpty()) ? null : rect;
        defaultAnimationAdapter.mClipRect = rect2;
        defaultAnimationAdapter.mAnimClipRect = rect2 != null ? new Rect() : null;
        defaultAnimationAdapter.mCornerRadius = f;
        defaultAnimationAdapter.mWindowBottom = rect != null ? rect.bottom : 0;
        defaultAnimationAdapter.mRoundedContentBounds = roundedContentPerDisplay;
        VarHandle.storeStoreFence();
        buildSurfaceAnimation(arrayList, animation, runnable, transactionPool, shellExecutor, defaultAnimationAdapter);
    }

    public static void buildSurfaceAnimation(ArrayList arrayList, Animation animation, Runnable runnable, TransactionPool transactionPool, ShellExecutor shellExecutor, final AnimationAdapter animationAdapter) {
        SurfaceControl.Transaction transactionAcquire = transactionPool.acquire();
        animationAdapter.mTransaction = transactionAcquire;
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.overrideDurationScale(1.0f);
        valueAnimatorOfFloat.setDuration(animation.computeDurationHint());
        final DefaultSurfaceAnimator$$ExternalSyntheticLambda0 defaultSurfaceAnimator$$ExternalSyntheticLambda0 = new DefaultSurfaceAnimator$$ExternalSyntheticLambda0();
        defaultSurfaceAnimator$$ExternalSyntheticLambda0.f$0 = transactionPool;
        defaultSurfaceAnimator$$ExternalSyntheticLambda0.f$1 = transactionAcquire;
        defaultSurfaceAnimator$$ExternalSyntheticLambda0.f$2 = shellExecutor;
        defaultSurfaceAnimator$$ExternalSyntheticLambda0.f$3 = arrayList;
        defaultSurfaceAnimator$$ExternalSyntheticLambda0.f$4 = runnable;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(animationAdapter);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.transition.DefaultSurfaceAnimator.1
            public boolean mFinished;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                onFinish();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                onFinish();
            }

            public final void onFinish() {
                if (this.mFinished) {
                    return;
                }
                this.mFinished = true;
                if (valueAnimatorOfFloat.getAnimatedFraction() < 1.0f) {
                    valueAnimatorOfFloat.setCurrentFraction(1.0f);
                }
                defaultSurfaceAnimator$$ExternalSyntheticLambda0.accept(valueAnimatorOfFloat);
                valueAnimatorOfFloat.removeUpdateListener(animationAdapter);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        arrayList.add(valueAnimatorOfFloat);
    }
}
