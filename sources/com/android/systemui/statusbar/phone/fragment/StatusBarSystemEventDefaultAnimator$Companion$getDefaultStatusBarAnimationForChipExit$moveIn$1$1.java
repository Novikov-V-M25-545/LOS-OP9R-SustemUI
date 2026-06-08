package com.android.systemui.statusbar.phone.fragment;

import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$moveIn$1$1 implements Animator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 $setX;
    public /* synthetic */ int $targetTranslation;
    public /* synthetic */ ValueAnimator $this_apply;

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                this.$setX.invoke(Float.valueOf(((Float) this.$this_apply.getAnimatedValue()).floatValue() * this.$targetTranslation));
                break;
            default:
                this.$setX.invoke(Float.valueOf(-(((Float) this.$this_apply.getAnimatedValue()).floatValue() * this.$targetTranslation)));
                break;
        }
    }
}
