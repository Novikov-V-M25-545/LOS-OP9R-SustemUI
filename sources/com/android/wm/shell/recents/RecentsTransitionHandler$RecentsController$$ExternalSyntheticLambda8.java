package com.android.wm.shell.recents;

import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda8 implements Transitions.TransitionFinishCallback {
    public /* synthetic */ RecentsTransitionHandler.RecentsController f$0;
    public /* synthetic */ Transitions.TransitionFinishCallback f$1;

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        RecentsTransitionHandler.RecentsController recentsController = this.f$0;
        Transitions.TransitionFinishCallback transitionFinishCallback = this.f$1;
        int i = RecentsTransitionHandler.RecentsController.$r8$clinit;
        recentsController.getClass();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 6127017363858667288L, 1, Long.valueOf(recentsController.mInstanceId));
        }
        recentsController.mFinishCB = transitionFinishCallback;
        recentsController.finishInner(true, false, null, "takeOverAnimation");
    }
}
