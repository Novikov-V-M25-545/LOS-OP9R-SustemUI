package com.android.systemui.statusbar.policy;

import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RemoteInputView$$ExternalSyntheticLambda1 implements Animator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RemoteInputView f$0;
    public /* synthetic */ ValueAnimator f$1;

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                RemoteInputView remoteInputView = this.f$0;
                ValueAnimator valueAnimator = this.f$1;
                Object obj = RemoteInputView.VIEW_TAG;
                remoteInputView.setFocusAnimationScaleY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                RemoteInputView remoteInputView2 = this.f$0;
                ValueAnimator valueAnimator2 = this.f$1;
                Object obj2 = RemoteInputView.VIEW_TAG;
                remoteInputView2.setFocusAnimationScaleY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                break;
        }
    }
}
