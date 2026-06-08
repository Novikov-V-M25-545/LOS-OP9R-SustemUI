package com.android.wm.shell.windowdecor.viewholder;

import android.animation.Animator;
import com.android.wm.shell.windowdecor.viewholder.AppHandleAnimator;
import kotlin.jvm.functions.Function1;
import kotlin.text.HexExtensionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHandleAnimator$ColorAnimator$newAnimator$lambda$3$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.$r8$classId;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                if (AppHandleAnimator.DEBUG_ANIMATOR_STEPS) {
                    AppHandleAnimator.ColorAnimator colorAnimator = (AppHandleAnimator.ColorAnimator) this.this$0;
                    Object[] objArr = {HexExtensionsKt.toHexString$default(animator.hashCode())};
                    colorAnimator.getClass();
                    AppHandleAnimator.ColorAnimator.logD("end: animator=ValueAnimator@%s", objArr);
                }
                AppHandleAnimator.ColorAnimator colorAnimator2 = (AppHandleAnimator.ColorAnimator) this.this$0;
                colorAnimator2.currentAnimator = null;
                colorAnimator2.currentTarget = null;
                break;
            default:
                ((Function1) this.this$0).invoke(animator);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i = this.$r8$classId;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.$r8$classId;
    }

    private final void onAnimationCancel$com$android$wm$shell$windowdecor$viewholder$AppHandleAnimator$ColorAnimator$newAnimator$lambda$3$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationCancel$com$android$wm$shell$windowdecor$viewholder$AppHandleAnimator$VisibilityAnimator$newAnimator$lambda$1$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$wm$shell$windowdecor$viewholder$AppHandleAnimator$ColorAnimator$newAnimator$lambda$3$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$wm$shell$windowdecor$viewholder$AppHandleAnimator$VisibilityAnimator$newAnimator$lambda$1$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$wm$shell$windowdecor$viewholder$AppHandleAnimator$ColorAnimator$newAnimator$lambda$3$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$wm$shell$windowdecor$viewholder$AppHandleAnimator$VisibilityAnimator$newAnimator$lambda$1$$inlined$doOnEnd$1(Animator animator) {
    }
}
