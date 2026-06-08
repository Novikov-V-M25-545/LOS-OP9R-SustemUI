package com.android.wm.shell.windowdecor;

import android.animation.Animator;
import com.android.wm.shell.windowdecor.MaximizeMenu;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MaximizeMenu$MaximizeMenuView$animateOpenMenu$$inlined$addListener$default$1 implements Animator.AnimatorListener {
    public /* synthetic */ Function0 $onEnd$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MaximizeMenu.MaximizeMenuView this$0;

    public /* synthetic */ MaximizeMenu$MaximizeMenuView$animateOpenMenu$$inlined$addListener$default$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.$r8$classId;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.sizeToggleButton.setLayerType(1, null);
                this.this$0.sizeToggleButtonText.setLayerType(1, null);
                this.this$0.immersiveToggleButton.setLayerType(1, null);
                this.this$0.immersiveToggleButtonText.setLayerType(1, null);
                ((MaximizeMenu$$ExternalSyntheticLambda0) this.$onEnd$inlined).invoke();
                break;
            default:
                this.this$0.sizeToggleButton.setLayerType(1, null);
                this.this$0.sizeToggleButtonText.setLayerType(1, null);
                this.this$0.immersiveToggleButton.setLayerType(1, null);
                this.this$0.immersiveToggleButtonText.setLayerType(1, null);
                ((MaximizeMenu$$ExternalSyntheticLambda1) this.$onEnd$inlined).invoke();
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

    private final void onAnimationCancel$com$android$wm$shell$windowdecor$MaximizeMenu$MaximizeMenuView$animateCloseMenu$$inlined$addListener$default$1(Animator animator) {
    }

    private final void onAnimationCancel$com$android$wm$shell$windowdecor$MaximizeMenu$MaximizeMenuView$animateOpenMenu$$inlined$addListener$default$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$wm$shell$windowdecor$MaximizeMenu$MaximizeMenuView$animateCloseMenu$$inlined$addListener$default$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$wm$shell$windowdecor$MaximizeMenu$MaximizeMenuView$animateOpenMenu$$inlined$addListener$default$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$wm$shell$windowdecor$MaximizeMenu$MaximizeMenuView$animateCloseMenu$$inlined$addListener$default$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$wm$shell$windowdecor$MaximizeMenu$MaximizeMenuView$animateOpenMenu$$inlined$addListener$default$1(Animator animator) {
    }
}
