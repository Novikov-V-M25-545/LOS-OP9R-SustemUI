package com.android.wm.shell.windowdecor.tiling;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTilingDividerWindowManager$showDividerBar$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SurfaceControl.Transaction $dividerAnimatorT;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ValueAnimator $this_apply;
    public /* synthetic */ DesktopTilingDividerWindowManager this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                this.$dividerAnimatorT.setAlpha(this.this$0.leash, ((Float) this.$this_apply.getAnimatedValue()).floatValue()).apply();
                break;
            default:
                this.$dividerAnimatorT.setAlpha(this.this$0.leash, ((Float) this.$this_apply.getAnimatedValue()).floatValue()).apply();
                break;
        }
    }
}
