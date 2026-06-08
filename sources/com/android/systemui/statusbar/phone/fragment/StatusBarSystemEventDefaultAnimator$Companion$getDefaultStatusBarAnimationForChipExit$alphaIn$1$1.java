package com.android.systemui.statusbar.phone.fragment;

import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$alphaIn$1$1 implements Animator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 $setAlpha;
    public /* synthetic */ ValueAnimator $this_apply;

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                this.$setAlpha.invoke((Float) this.$this_apply.getAnimatedValue());
                break;
            default:
                this.$setAlpha.invoke((Float) this.$this_apply.getAnimatedValue());
                break;
        }
    }
}
