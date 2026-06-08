package com.android.wm.shell.onehanded;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.animation.BaseInterpolator;
import android.window.WindowContainerToken;
import androidx.compose.foundation.MarqueeSpacing$Companion$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OneHandedAnimationController {
    public HashMap mAnimatorMap;
    public OneHandedInterpolator mInterpolator;
    public OneHandedSurfaceTransactionHelper mSurfaceTransactionHelper;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OneHandedInterpolator extends BaseInterpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            return (float) ((Math.sin((((double) ((f - 4.0f) / 4.0f)) * 6.283185307179586d) / 4.0d) * Math.pow(2.0d, (-10.0f) * f)) + 1.0d);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class OneHandedTransitionAnimator extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {
        public float mCurrentValue;
        public float mEndValue;
        public SurfaceControl mLeash;
        public List mOneHandedAnimationCallbacks;
        public float mStartValue;
        public MarqueeSpacing$Companion$$ExternalSyntheticLambda0 mSurfaceControlTransactionFactory;
        public OneHandedSurfaceTransactionHelper mSurfaceTransactionHelper;
        public WindowContainerToken mToken;
        public int mTransitionDirection;

        /* JADX INFO: renamed from: com.android.wm.shell.onehanded.OneHandedAnimationController$OneHandedTransitionAnimator$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 extends OneHandedTransitionAnimator {
            public Rect mTmpRect;
        }

        public static OneHandedTransitionAnimator ofYOffset(WindowContainerToken windowContainerToken, SurfaceControl surfaceControl, float f, float f2, Rect rect) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.mOneHandedAnimationCallbacks = new ArrayList();
            anonymousClass1.mLeash = surfaceControl;
            anonymousClass1.mToken = windowContainerToken;
            anonymousClass1.mStartValue = f;
            anonymousClass1.mEndValue = f2;
            anonymousClass1.addListener(anonymousClass1);
            anonymousClass1.addUpdateListener(anonymousClass1);
            anonymousClass1.mSurfaceControlTransactionFactory = new MarqueeSpacing$Companion$$ExternalSyntheticLambda0();
            anonymousClass1.mTransitionDirection = 0;
            anonymousClass1.mTmpRect = new Rect(rect);
            VarHandle.storeStoreFence();
            return anonymousClass1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.mCurrentValue = this.mEndValue;
            List list = this.mOneHandedAnimationCallbacks;
            OneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0 oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0 = new OneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0(0);
            oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((ArrayList) list).forEach(oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0);
            this.mOneHandedAnimationCallbacks.clear();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.mCurrentValue = this.mEndValue;
            getClass();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            List list = this.mOneHandedAnimationCallbacks;
            OneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2 oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2 = new OneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2(0);
            oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2.f$0 = this;
            oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2.f$1 = transaction;
            VarHandle.storeStoreFence();
            ((ArrayList) list).forEach(oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2);
            this.mOneHandedAnimationCallbacks.clear();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.mCurrentValue = this.mStartValue;
            List list = this.mOneHandedAnimationCallbacks;
            OneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0 oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0 = new OneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0(1);
            oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((ArrayList) list).forEach(oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            getClass();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            List list = this.mOneHandedAnimationCallbacks;
            OneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2 oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2 = new OneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2(1);
            oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2.f$0 = this;
            oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2.f$1 = transaction;
            VarHandle.storeStoreFence();
            ((ArrayList) list).forEach(oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2);
            SurfaceControl surfaceControl = this.mLeash;
            float animatedFraction = valueAnimator.getAnimatedFraction();
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) this;
            float f = anonymousClass1.mStartValue;
            float f2 = (anonymousClass1.mEndValue * animatedFraction) + ((1.0f - animatedFraction) * f) + 0.5f;
            Rect rect = anonymousClass1.mTmpRect;
            int i = rect.left;
            int iRound = Math.round(f2) + rect.top;
            Rect rect2 = anonymousClass1.mTmpRect;
            rect.set(i, iRound, rect2.right, Math.round(f2) + rect2.bottom);
            anonymousClass1.mCurrentValue = f2;
            OneHandedSurfaceTransactionHelper oneHandedSurfaceTransactionHelper = anonymousClass1.mSurfaceTransactionHelper;
            Rect rect3 = anonymousClass1.mTmpRect;
            oneHandedSurfaceTransactionHelper.getClass();
            transaction.setWindowCrop(surfaceControl, rect3.width(), rect3.height());
            if (oneHandedSurfaceTransactionHelper.mEnableCornerRadius) {
                transaction.setCornerRadius(surfaceControl, oneHandedSurfaceTransactionHelper.mCornerRadius);
            }
            transaction.setPosition(surfaceControl, 0.0f, f2);
            transaction.apply();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }
}
