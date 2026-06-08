package com.android.systemui.keyguard.ui.binder;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.systemui.util.ui.AnimatedValue;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1 extends AnimatorListenerAdapter {
    public final /* synthetic */ AnimatedValue $isVisible;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1(AnimatedValue animatedValue, int i) {
        this.$r8$classId = i;
        this.$isVisible = animatedValue;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                AnimatedValue animatedValue = this.$isVisible;
                if (animatedValue instanceof AnimatedValue.Animating) {
                    ((AnimatedValue.Animating) animatedValue).onStopAnimating.invoke();
                }
                break;
            default:
                AnimatedValue animatedValue2 = this.$isVisible;
                if (animatedValue2 instanceof AnimatedValue.Animating) {
                    ((AnimatedValue.Animating) animatedValue2).onStopAnimating.invoke();
                }
                break;
        }
    }
}
