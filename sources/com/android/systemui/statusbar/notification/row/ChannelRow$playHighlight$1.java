package com.android.systemui.statusbar.notification.row;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ChannelRow$playHighlight$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ChannelRow this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
