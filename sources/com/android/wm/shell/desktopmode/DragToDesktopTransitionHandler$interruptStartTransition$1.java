package com.android.wm.shell.desktopmode;

import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DragToDesktopTransitionHandler$interruptStartTransition$1 implements Runnable {
    public /* synthetic */ DragToDesktopTransitionHandler.TransitionState $state;
    public /* synthetic */ DragToDesktopTransitionHandler this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Transitions.TransitionFinishCallback startTransitionFinishCb = this.$state.getStartTransitionFinishCb();
        if (startTransitionFinishCb != null) {
            startTransitionFinishCb.onTransitionFinished(null);
        }
        this.this$0.transitionState = null;
    }
}
