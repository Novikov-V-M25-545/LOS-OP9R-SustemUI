package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.os.IBinder;
import com.android.wm.shell.transition.Transitions;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CloseDesktopTaskTransitionHandler$startAnimation$onAnimFinish$1$1 implements Runnable {
    public /* synthetic */ List $animations;
    public /* synthetic */ Animator $animator;
    public /* synthetic */ Transitions.TransitionFinishCallback $finishCallback;
    public /* synthetic */ IBinder $transition;
    public /* synthetic */ CloseDesktopTaskTransitionHandler this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.$animations.remove(this.$animator);
        if (this.$animations.isEmpty()) {
            this.this$0.runningAnimations.remove(this.$transition);
            this.$finishCallback.onTransitionFinished(null);
            this.this$0.interactionJankMonitor.end(122);
        }
    }
}
