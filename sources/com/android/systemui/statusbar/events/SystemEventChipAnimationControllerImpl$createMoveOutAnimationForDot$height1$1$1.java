package com.android.systemui.statusbar.events;

import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1 implements Animator.AnimatorUpdateListener {
    public /* synthetic */ int $chipVerticalCenter;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ValueAnimator $this_apply;
    public /* synthetic */ SystemEventChipAnimationControllerImpl this$0;

    public /* synthetic */ SystemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                SystemEventChipAnimationControllerImpl.access$updateAnimatedViewBoundsHeight(this.this$0, ((Integer) this.$this_apply.getAnimatedValue()).intValue(), this.$chipVerticalCenter);
                break;
            default:
                SystemEventChipAnimationControllerImpl.access$updateAnimatedViewBoundsHeight(this.this$0, ((Integer) this.$this_apply.getAnimatedValue()).intValue(), this.$chipVerticalCenter);
                break;
        }
    }
}
