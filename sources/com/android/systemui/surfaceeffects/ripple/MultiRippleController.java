package com.android.systemui.surfaceeffects.ripple;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiRippleController {
    public MultiRippleView multipleRippleView;

    /* JADX INFO: renamed from: com.android.systemui.surfaceeffects.ripple.MultiRippleController$play$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ RippleAnimation $rippleAnimation;
        public /* synthetic */ MultiRippleController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.multipleRippleView.ripples.remove(this.$rippleAnimation);
        }
    }

    public final void play(RippleAnimation rippleAnimation) {
        MultiRippleView multiRippleView = this.multipleRippleView;
        if (multiRippleView.ripples.size() >= 10) {
            return;
        }
        multiRippleView.ripples.add(rippleAnimation);
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$rippleAnimation = rippleAnimation;
        VarHandle.storeStoreFence();
        if (!rippleAnimation.animator.isRunning()) {
            rippleAnimation.animator.setDuration(1500L);
            ValueAnimator valueAnimator = rippleAnimation.animator;
            RippleAnimation$play$1 rippleAnimation$play$1 = new RippleAnimation$play$1();
            rippleAnimation$play$1.this$0 = rippleAnimation;
            VarHandle.storeStoreFence();
            valueAnimator.addUpdateListener(rippleAnimation$play$1);
            rippleAnimation.animator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.surfaceeffects.ripple.RippleAnimation$play$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    anonymousClass1.run();
                }
            });
            rippleAnimation.animator.start();
        }
        multiRippleView.invalidate();
    }
}
