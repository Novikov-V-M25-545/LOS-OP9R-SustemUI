package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import com.android.wm.shell.transition.Transitions;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopMinimizationTransitionHandler$startAnimation$onAnimFinish$1$1 implements Runnable {
    public /* synthetic */ List $animations;
    public /* synthetic */ Animator $animator;
    public /* synthetic */ Transitions.TransitionFinishCallback $finishCallback;

    @Override // java.lang.Runnable
    public final void run() {
        this.$animations.remove(this.$animator);
        if (this.$animations.isEmpty()) {
            this.$finishCallback.onTransitionFinished(null);
        }
    }
}
