package com.android.systemui.controls;

import android.view.animation.DecelerateInterpolator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TooltipManager$show$1 implements Runnable {
    public /* synthetic */ int $x;
    public /* synthetic */ int $y;
    public /* synthetic */ TooltipManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.layout.getLocationOnScreen(new int[2]);
        this.this$0.layout.setTranslationX((this.$x - r1[0]) - (r2.getWidth() / 2));
        this.this$0.layout.setTranslationY((this.$y - r1[1]) - 0);
        if (this.this$0.layout.getAlpha() == 0.0f) {
            this.this$0.layout.animate().alpha(1.0f).withLayer().setStartDelay(500L).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
        }
    }
}
