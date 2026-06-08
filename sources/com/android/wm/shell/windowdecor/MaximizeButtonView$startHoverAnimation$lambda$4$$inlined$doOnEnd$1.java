package com.android.wm.shell.windowdecor;

import android.animation.Animator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MaximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MaximizeButtonView this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.$r8$classId;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                MaximizeButtonView maximizeButtonView = this.this$0;
                int i = MaximizeButtonView.$r8$clinit;
                maximizeButtonView.getProgressBar().setVisibility(4);
                Function0 function0 = this.this$0.onHoverAnimationFinishedListener;
                if (function0 == null) {
                    function0 = null;
                }
                function0.invoke();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i = this.$r8$classId;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                break;
            default:
                MaximizeButtonView maximizeButtonView = this.this$0;
                int i = MaximizeButtonView.$r8$clinit;
                maximizeButtonView.getProgressBar().setProgress(0, false);
                this.this$0.getProgressBar().setVisibility(0);
                break;
        }
    }

    private final void onAnimationCancel$com$android$wm$shell$windowdecor$MaximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationCancel$com$android$wm$shell$windowdecor$MaximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnStart$1(Animator animator) {
    }

    private final void onAnimationEnd$com$android$wm$shell$windowdecor$MaximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnStart$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$wm$shell$windowdecor$MaximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$wm$shell$windowdecor$MaximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnStart$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$wm$shell$windowdecor$MaximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnEnd$1(Animator animator) {
    }
}
