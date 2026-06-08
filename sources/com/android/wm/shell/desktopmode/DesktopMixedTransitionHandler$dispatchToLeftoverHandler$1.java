package com.android.wm.shell.desktopmode;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopMixedTransitionHandler$dispatchToLeftoverHandler$1 implements Transitions.TransitionFinishCallback {
    public /* synthetic */ Transitions.TransitionFinishCallback $finishCallback;

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        this.$finishCallback.onTransitionFinished(windowContainerTransaction);
    }
}
