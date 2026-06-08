package com.android.wm.shell.bubbles;

import android.graphics.PointF;
import android.view.View;
import com.android.wm.shell.shared.animation.Interpolators;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StackEducationView$show$2 implements Runnable {
    public /* synthetic */ boolean $isStackOnLeft;
    public /* synthetic */ int $stackPadding;
    public /* synthetic */ PointF $stackPosition;
    public /* synthetic */ StackEducationView this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.requestFocus();
        View view = (View) this.this$0.view$delegate.getValue();
        boolean z = this.$isStackOnLeft;
        StackEducationView stackEducationView = this.this$0;
        int i = this.$stackPadding;
        PointF pointF = this.$stackPosition;
        if (z) {
            view.setPadding(stackEducationView.positioner.mBubbleSize + i, view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
            view.setTranslationX(0.0f);
        } else {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), stackEducationView.positioner.mBubbleSize + i, view.getPaddingBottom());
            view.setTranslationX((stackEducationView.positioner.mScreenRect.right - view.getWidth()) - i);
        }
        view.setTranslationY((pointF.y + (stackEducationView.positioner.mBubbleSize / 2)) - (view.getHeight() / 2));
        this.this$0.animate().setDuration(200L).setInterpolator(Interpolators.FAST_OUT_SLOW_IN).alpha(1.0f);
    }
}
