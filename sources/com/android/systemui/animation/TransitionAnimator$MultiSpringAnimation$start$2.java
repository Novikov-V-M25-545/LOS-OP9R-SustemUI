package com.android.systemui.animation;

import android.view.Choreographer;
import com.android.systemui.animation.TransitionAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransitionAnimator$MultiSpringAnimation$start$2 implements Choreographer.FrameCallback {
    public /* synthetic */ TransitionAnimator.MultiSpringAnimation this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.this$0.initAndStartSprings(j / 1000000);
    }
}
