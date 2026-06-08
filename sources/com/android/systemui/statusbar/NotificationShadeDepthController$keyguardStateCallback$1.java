package com.android.systemui.statusbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.android.app.animation.Interpolators;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationShadeDepthController$keyguardStateCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ NotificationShadeDepthController this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardFadingAwayChanged() {
        final NotificationShadeDepthController notificationShadeDepthController = this.this$0;
        KeyguardStateController keyguardStateController = notificationShadeDepthController.keyguardStateController;
        if (((KeyguardStateControllerImpl) keyguardStateController).mKeyguardFadingAway && notificationShadeDepthController.biometricUnlockController.mMode == 1) {
            Animator animator = notificationShadeDepthController.keyguardAnimator;
            if (animator != null) {
                animator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(notificationShadeDepthController.dozeParameters.mAlwaysOnPolicy.wallpaperFadeOutDuration);
            valueAnimatorOfFloat.setStartDelay(((KeyguardStateControllerImpl) keyguardStateController).mKeyguardFadingAwayDelay);
            valueAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
            NotificationShadeDepthController$keyguardStateCallback$1$onKeyguardFadingAwayChanged$1$1 notificationShadeDepthController$keyguardStateCallback$1$onKeyguardFadingAwayChanged$1$1 = new NotificationShadeDepthController$keyguardStateCallback$1$onKeyguardFadingAwayChanged$1$1();
            notificationShadeDepthController$keyguardStateCallback$1$onKeyguardFadingAwayChanged$1$1.this$0 = notificationShadeDepthController;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(notificationShadeDepthController$keyguardStateCallback$1$onKeyguardFadingAwayChanged$1$1);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.NotificationShadeDepthController$keyguardStateCallback$1$onKeyguardFadingAwayChanged$1$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    NotificationShadeDepthController notificationShadeDepthController2 = notificationShadeDepthController;
                    notificationShadeDepthController2.keyguardAnimator = null;
                    notificationShadeDepthController2.setWakeAndUnlockBlurRadius(0.0f);
                }
            });
            valueAnimatorOfFloat.start();
            notificationShadeDepthController.keyguardAnimator = valueAnimatorOfFloat;
        }
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        Animator animator;
        NotificationShadeDepthController notificationShadeDepthController = this.this$0;
        if (!((KeyguardStateControllerImpl) notificationShadeDepthController.keyguardStateController).mShowing || (animator = notificationShadeDepthController.keyguardAnimator) == null) {
            return;
        }
        animator.cancel();
    }
}
