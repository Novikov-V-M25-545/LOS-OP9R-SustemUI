package com.android.wm.shell.windowdecor;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ResizeVeil$hideVeil$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SurfaceControl $background;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ValueAnimator $this_apply;
    public /* synthetic */ ResizeVeil this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                ((SurfaceControl.Transaction) this.this$0.surfaceControlTransactionSupplier.get()).setAlpha(this.$background, ((Float) this.$this_apply.getAnimatedValue()).floatValue()).apply();
                break;
            default:
                ((SurfaceControl.Transaction) this.this$0.surfaceControlTransactionSupplier.get()).setAlpha(this.$background, ((Float) this.$this_apply.getAnimatedValue()).floatValue()).apply();
                break;
        }
    }
}
