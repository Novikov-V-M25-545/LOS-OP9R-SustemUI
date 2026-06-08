package com.android.wm.shell.pip2.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.SurfaceControl;
import com.android.wm.shell.R;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipAlphaAnimator extends ValueAnimator {
    public Runnable mAnimationEndCallback;
    public final AnonymousClass1 mAnimatorListener;
    public final AnonymousClass2 mAnimatorUpdateListener;
    public final int mDirection;
    public final SurfaceControl.Transaction mFinishTransaction;
    public final SurfaceControl mLeash;
    public final SurfaceControl.Transaction mStartTransaction;
    public PipSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
    public final PipSurfaceTransactionHelper mSurfaceTransactionHelper;

    /* JADX INFO: renamed from: com.android.wm.shell.pip2.animation.PipAlphaAnimator$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ PipAlphaAnimator this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            PipAlphaAnimator.m2640$$Nest$monAlphaAnimationUpdate(this.this$0, ((Float) valueAnimator.getAnimatedValue()).floatValue(), ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) this.this$0.mSurfaceControlTransactionFactory).getTransaction());
        }
    }

    /* JADX INFO: renamed from: -$$Nest$monAlphaAnimationUpdate, reason: not valid java name */
    public static void m2640$$Nest$monAlphaAnimationUpdate(PipAlphaAnimator pipAlphaAnimator, float f, SurfaceControl.Transaction transaction) {
        transaction.setAlpha(pipAlphaAnimator.mLeash, f);
        pipAlphaAnimator.mSurfaceTransactionHelper.round(transaction, pipAlphaAnimator.mLeash, true);
        pipAlphaAnimator.mSurfaceTransactionHelper.shadow(transaction, pipAlphaAnimator.mLeash, pipAlphaAnimator.mDirection == 0);
        transaction.apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.animation.Animator$AnimatorListener, com.android.wm.shell.pip2.animation.PipAlphaAnimator$1] */
    public PipAlphaAnimator(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, int i) {
        ?? r0 = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip2.animation.PipAlphaAnimator.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                PipAlphaAnimator pipAlphaAnimator = PipAlphaAnimator.this;
                SurfaceControl.Transaction transaction3 = pipAlphaAnimator.mFinishTransaction;
                if (transaction3 != null) {
                    PipAlphaAnimator.m2640$$Nest$monAlphaAnimationUpdate(pipAlphaAnimator, pipAlphaAnimator.mDirection == 0 ? 1.0f : 0.0f, transaction3);
                    PipAlphaAnimator.this.mFinishTransaction.apply();
                }
                Runnable runnable = PipAlphaAnimator.this.mAnimationEndCallback;
                if (runnable != null) {
                    runnable.run();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                PipAlphaAnimator pipAlphaAnimator = PipAlphaAnimator.this;
                SurfaceControl.Transaction transaction3 = pipAlphaAnimator.mStartTransaction;
                if (transaction3 != null) {
                    PipAlphaAnimator.m2640$$Nest$monAlphaAnimationUpdate(pipAlphaAnimator, pipAlphaAnimator.mDirection == 0 ? 0.0f : 1.0f, transaction3);
                    PipAlphaAnimator.this.mStartTransaction.apply();
                }
            }
        };
        this.mAnimatorListener = r0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAnimatorUpdateListener = anonymousClass2;
        this.mLeash = surfaceControl;
        this.mStartTransaction = transaction;
        this.mFinishTransaction = transaction2;
        this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mDirection = i;
        setFloatValues(i == 0 ? 0.0f : 1.0f, i != 0 ? 0.0f : 1.0f);
        this.mSurfaceControlTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();
        setDuration(context.getResources().getInteger(R.integer.config_pipEnterAnimationDuration));
        addListener(r0);
        addUpdateListener(anonymousClass2);
    }

    public void setSurfaceControlTransactionFactory(PipSurfaceTransactionHelper.SurfaceControlTransactionFactory surfaceControlTransactionFactory) {
        this.mSurfaceControlTransactionFactory = surfaceControlTransactionFactory;
    }
}
