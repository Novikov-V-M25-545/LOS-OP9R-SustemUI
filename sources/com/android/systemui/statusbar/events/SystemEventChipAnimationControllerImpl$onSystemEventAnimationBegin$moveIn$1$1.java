package com.android.systemui.statusbar.events;

import android.view.View;
import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 implements Animator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ValueAnimator $this_apply;
    public /* synthetic */ SystemEventChipAnimationControllerImpl this$0;

    public /* synthetic */ SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        View contentView;
        View contentView2;
        switch (this.$r8$classId) {
            case 0:
                SystemEventChipAnimationControllerImpl.access$updateAnimatedViewBoundsWidth(this.this$0, ((Integer) this.$this_apply.getAnimatedValue()).intValue());
                break;
            case 1:
                Object obj = this.this$0.currentAnimatedView;
                if (obj != null) {
                    ((View) obj).setAlpha(((Float) this.$this_apply.getAnimatedValue()).floatValue());
                }
                break;
            case 2:
                BackgroundAnimatableView backgroundAnimatableView = this.this$0.currentAnimatedView;
                if (backgroundAnimatableView != null && (contentView = backgroundAnimatableView.getContentView()) != null) {
                    contentView.setAlpha(((Float) this.$this_apply.getAnimatedValue()).floatValue());
                    break;
                }
                break;
            case 3:
                SystemEventChipAnimationControllerImpl systemEventChipAnimationControllerImpl = this.this$0;
                if (systemEventChipAnimationControllerImpl.currentAnimatedView != null) {
                    SystemEventChipAnimationControllerImpl.access$updateAnimatedViewBoundsWidth(systemEventChipAnimationControllerImpl, ((Integer) this.$this_apply.getAnimatedValue()).intValue());
                }
                break;
            case 4:
                ValueAnimator valueAnimator = this.$this_apply;
                SystemEventChipAnimationControllerImpl systemEventChipAnimationControllerImpl2 = this.this$0;
                int iIntValue = systemEventChipAnimationControllerImpl2.animationDirection == 1 ? ((Integer) valueAnimator.getAnimatedValue()).intValue() : -((Integer) valueAnimator.getAnimatedValue()).intValue();
                Object obj2 = systemEventChipAnimationControllerImpl2.currentAnimatedView;
                if (obj2 != null) {
                    ((View) obj2).setTranslationX(iIntValue);
                }
                break;
            case 5:
                SystemEventChipAnimationControllerImpl.access$updateAnimatedViewBoundsWidth(this.this$0, ((Integer) this.$this_apply.getAnimatedValue()).intValue());
                break;
            case 6:
                SystemEventChipAnimationControllerImpl.access$updateAnimatedViewBoundsWidth(this.this$0, ((Integer) this.$this_apply.getAnimatedValue()).intValue());
                break;
            case 7:
                Object obj3 = this.this$0.currentAnimatedView;
                if (obj3 != null) {
                    ((View) obj3).setAlpha(((Float) this.$this_apply.getAnimatedValue()).floatValue());
                }
                break;
            default:
                BackgroundAnimatableView backgroundAnimatableView2 = this.this$0.currentAnimatedView;
                if (backgroundAnimatableView2 != null && (contentView2 = backgroundAnimatableView2.getContentView()) != null) {
                    contentView2.setAlpha(((Float) this.$this_apply.getAnimatedValue()).floatValue());
                    break;
                }
                break;
        }
    }
}
