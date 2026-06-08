package com.android.systemui.keyguard.ui.binder;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.view.RemoteAnimationTarget;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.domain.interactor.KeyguardSurfaceBehindInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardSurfaceBehindModel;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSurfaceBehindParamsApplier {
    public final ValueAnimator alphaAnimator;
    public float animatedAlpha;
    public final FloatValueHolder animatedTranslationY;
    public float animatingFromTranslationY;
    public final SpringForce defaultSpring;
    public final Executor executor;
    public final KeyguardSurfaceBehindInteractor interactor;
    public final StatusBarKeyguardViewManager keyguardViewController;
    public final float roundedCornerRadius;
    public final RemoteAnimationTarget surfaceBehind;
    public final SpringAnimation translateYSpring;
    public final KeyguardSurfaceBehindModel viewParams;
    public final Matrix matrix = new Matrix();
    public final float[] tmpFloat = new float[9];

    public KeyguardSurfaceBehindParamsApplier(Executor executor, StatusBarKeyguardViewManager statusBarKeyguardViewManager, KeyguardSurfaceBehindInteractor keyguardSurfaceBehindInteractor, Context context) {
        this.executor = executor;
        this.keyguardViewController = statusBarKeyguardViewManager;
        this.interactor = keyguardSurfaceBehindInteractor;
        SpringForce springForce = new SpringForce();
        springForce.setStiffness(675.0f);
        this.defaultSpring = springForce;
        this.animatingFromTranslationY = Float.NaN;
        FloatValueHolder floatValueHolder = new FloatValueHolder();
        floatValueHolder.mValue = 0.0f;
        this.animatedTranslationY = floatValueHolder;
        SpringAnimation springAnimation = new SpringAnimation(floatValueHolder);
        springAnimation.mSpring = springForce;
        KeyguardSurfaceBehindParamsApplier$translateYSpring$1$1 keyguardSurfaceBehindParamsApplier$translateYSpring$1$1 = new KeyguardSurfaceBehindParamsApplier$translateYSpring$1$1();
        keyguardSurfaceBehindParamsApplier$translateYSpring$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        springAnimation.addUpdateListener(keyguardSurfaceBehindParamsApplier$translateYSpring$1$1);
        KeyguardSurfaceBehindParamsApplier$translateYSpring$1$2 keyguardSurfaceBehindParamsApplier$translateYSpring$1$2 = new KeyguardSurfaceBehindParamsApplier$translateYSpring$1$2();
        keyguardSurfaceBehindParamsApplier$translateYSpring$1$2.this$0 = this;
        VarHandle.storeStoreFence();
        springAnimation.addEndListener(keyguardSurfaceBehindParamsApplier$translateYSpring$1$2);
        this.translateYSpring = springAnimation;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(125L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.ALPHA_IN);
        KeyguardSurfaceBehindParamsApplier$alphaAnimator$1$1 keyguardSurfaceBehindParamsApplier$alphaAnimator$1$1 = new KeyguardSurfaceBehindParamsApplier$alphaAnimator$1$1();
        keyguardSurfaceBehindParamsApplier$alphaAnimator$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(keyguardSurfaceBehindParamsApplier$alphaAnimator$1$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.keyguard.ui.binder.KeyguardSurfaceBehindParamsApplier$alphaAnimator$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.this$0.updateIsAnimatingSurface();
            }
        });
        this.alphaAnimator = valueAnimatorOfFloat;
        this.roundedCornerRadius = context.getResources().getDimensionPixelSize(R.dimen.seekbar_thumb_exclusion_max_size);
        this.viewParams = new KeyguardSurfaceBehindModel(0.0f, 31);
    }

    public final void applyToSurfaceBehind() {
        RemoteAnimationTarget remoteAnimationTarget = this.surfaceBehind;
        if (remoteAnimationTarget != null) {
            Executor executor = this.executor;
            KeyguardSurfaceBehindParamsApplier$applyToSurfaceBehind$1$1 keyguardSurfaceBehindParamsApplier$applyToSurfaceBehind$1$1 = new KeyguardSurfaceBehindParamsApplier$applyToSurfaceBehind$1$1();
            keyguardSurfaceBehindParamsApplier$applyToSurfaceBehind$1$1.this$0 = this;
            keyguardSurfaceBehindParamsApplier$applyToSurfaceBehind$1$1.$target = remoteAnimationTarget;
            VarHandle.storeStoreFence();
            executor.execute(keyguardSurfaceBehindParamsApplier$applyToSurfaceBehind$1$1);
        }
    }

    public final void updateIsAnimatingSurface() {
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(this.translateYSpring.mRunning || this.alphaAnimator.isRunning(), this.interactor.repository._isAnimatingSurface, null);
    }
}
