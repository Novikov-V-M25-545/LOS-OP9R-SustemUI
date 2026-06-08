package com.android.wm.shell.desktopmode;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.window.TransitionInfo;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CloseDesktopTaskTransitionHandler$createAlphaCloseAnimation$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ TransitionInfo.Change $change;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CloseDesktopTaskTransitionHandler this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                ((SurfaceControl.Transaction) this.this$0.transactionSupplier.get()).setAlpha(this.$change.getLeash(), ((Float) valueAnimator.getAnimatedValue()).floatValue()).apply();
                break;
            default:
                Rect rect = (Rect) valueAnimator.getAnimatedValue();
                float animatedFraction = 1 - (valueAnimator.getAnimatedFraction() * 0.050000012f);
                ((SurfaceControl.Transaction) this.this$0.transactionSupplier.get()).setPosition(this.$change.getLeash(), rect.left, rect.top).setScale(this.$change.getLeash(), animatedFraction, animatedFraction).setFrameTimeline(Choreographer.getInstance().getVsyncId()).apply();
                break;
        }
    }
}
