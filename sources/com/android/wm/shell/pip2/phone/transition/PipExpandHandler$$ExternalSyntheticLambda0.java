package com.android.wm.shell.pip2.phone.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.RectEvaluator;
import android.content.Context;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipExpandAnimator;
import com.android.wm.shell.pip2.phone.transition.PipExpandHandler;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipExpandHandler$$ExternalSyntheticLambda0 implements PipExpandHandler.PipExpandAnimatorSupplier {
    @Override // com.android.wm.shell.pip2.phone.transition.PipExpandHandler.PipExpandAnimatorSupplier
    public final PipExpandAnimator get(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect, Rect rect2, Rect rect3, Rect rect4, int i, Boolean bool) {
        PipExpandAnimator pipExpandAnimator = new PipExpandAnimator();
        Rect rect5 = new Rect();
        pipExpandAnimator.mBaseBounds = rect5;
        Rect rect6 = new Rect();
        pipExpandAnimator.mStartBounds = rect6;
        Rect rect7 = new Rect();
        pipExpandAnimator.mEndBounds = rect7;
        Rect rect8 = new Rect();
        Rect rect9 = new Rect();
        pipExpandAnimator.mSourceRectHintInsets = rect9;
        pipExpandAnimator.mZeroInsets = new Rect(0, 0, 0, 0);
        Rect rect10 = new Rect();
        pipExpandAnimator.mAnimatedRect = rect10;
        PipExpandAnimator.AnonymousClass1 anonymousClass1 = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip2.animation.PipExpandAnimator.1
            public AnonymousClass1() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                PipExpandAnimator pipExpandAnimator2 = PipExpandAnimator.this;
                SurfaceControl.Transaction transaction3 = pipExpandAnimator2.mFinishTransaction;
                if (transaction3 != null) {
                    PipExpandAnimator.m2641$$Nest$monExpandAnimationUpdate(pipExpandAnimator2, transaction3, 1.0f);
                    if (!PipExpandAnimator.this.mIsPipInDesktopMode.booleanValue()) {
                        PipExpandAnimator pipExpandAnimator3 = PipExpandAnimator.this;
                        PipSurfaceTransactionHelper pipSurfaceTransactionHelper2 = pipExpandAnimator3.mPipSurfaceTransactionHelper;
                        SurfaceControl.Transaction transaction4 = pipExpandAnimator3.mFinishTransaction;
                        SurfaceControl surfaceControl2 = pipExpandAnimator3.mLeash;
                        pipSurfaceTransactionHelper2.getClass();
                        transaction4.setCornerRadius(surfaceControl2, 0.0f);
                    }
                }
                Runnable runnable = PipExpandAnimator.this.mAnimationEndCallback;
                if (runnable != null) {
                    runnable.run();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                Runnable runnable = PipExpandAnimator.this.mAnimationStartCallback;
                if (runnable != null) {
                    runnable.run();
                }
                PipExpandAnimator pipExpandAnimator2 = PipExpandAnimator.this;
                SurfaceControl.Transaction transaction3 = pipExpandAnimator2.mStartTransaction;
                if (transaction3 != null) {
                    PipExpandAnimator.m2641$$Nest$monExpandAnimationUpdate(pipExpandAnimator2, transaction3, 0.0f);
                    PipExpandAnimator.this.mStartTransaction.apply();
                }
            }
        };
        pipExpandAnimator.mAnimatorListener = anonymousClass1;
        PipExpandAnimator.AnonymousClass2 anonymousClass2 = new PipExpandAnimator.AnonymousClass2();
        anonymousClass2.this$0 = pipExpandAnimator;
        VarHandle.storeStoreFence();
        pipExpandAnimator.mAnimatorUpdateListener = anonymousClass2;
        pipExpandAnimator.mLeash = surfaceControl;
        pipExpandAnimator.mStartTransaction = transaction;
        pipExpandAnimator.mFinishTransaction = transaction2;
        rect5.set(rect);
        rect6.set(rect2);
        rect10.set(rect2);
        rect7.set(rect3);
        RectEvaluator rectEvaluator = new RectEvaluator(rect10);
        pipExpandAnimator.mInsetEvaluator = new RectEvaluator(new Rect());
        pipExpandAnimator.mPipSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        pipExpandAnimator.mRotation = i;
        pipExpandAnimator.mIsPipInDesktopMode = bool;
        if (rect4 == null || rect4.isEmpty()) {
            rect8.set(PipUtils.getPseudoSourceRectHint(rect5, rect6.width() / rect6.height()));
            rect8.offsetTo(rect5.left, rect5.top);
        } else {
            rect8.set(rect4);
        }
        rect9.set(rect8.left - rect5.left, rect8.top - rect5.top, rect5.right - rect8.right, rect5.bottom - rect8.bottom);
        pipExpandAnimator.mSurfaceControlTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();
        pipExpandAnimator.setDuration(context.getResources().getInteger(R.integer.config_pipEnterAnimationDuration));
        pipExpandAnimator.setObjectValues(rect2, rect3);
        pipExpandAnimator.setEvaluator(rectEvaluator);
        pipExpandAnimator.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        pipExpandAnimator.addListener(anonymousClass1);
        pipExpandAnimator.addUpdateListener(anonymousClass2);
        VarHandle.storeStoreFence();
        return pipExpandAnimator;
    }
}
