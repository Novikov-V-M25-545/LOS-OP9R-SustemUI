package com.android.wm.shell.desktopmode;

import android.animation.ValueAnimator;
import android.view.Choreographer;
import android.window.TransitionInfo;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeMoveToDisplayTransitionHandler$startAnimation$1$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ TransitionInfo.Change $it;
    public /* synthetic */ DesktopModeMoveToDisplayTransitionHandler this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.animationTransaction.setAlpha(this.$it.getLeash(), ((Float) valueAnimator.getAnimatedValue()).floatValue()).setFrameTimeline(Choreographer.getInstance().getVsyncId()).apply();
    }
}
