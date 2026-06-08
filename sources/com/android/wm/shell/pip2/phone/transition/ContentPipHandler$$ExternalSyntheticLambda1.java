package com.android.wm.shell.pip2.phone.transition;

import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ContentPipHandler$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ ContentPipHandler f$0;

    @Override // java.lang.Runnable
    public final void run() {
        ContentPipHandler contentPipHandler = this.f$0;
        PipTransitionState pipTransitionState = contentPipHandler.mPipTransitionState;
        if (pipTransitionState.mState != 3 && ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
            ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -7434099645659007585L, 0, String.valueOf(pipTransitionState));
        }
        pipTransitionState.setState(4, null);
        Transitions.TransitionFinishCallback transitionFinishCallback = contentPipHandler.mFinishCallback;
        if (transitionFinishCallback != null) {
            contentPipHandler.mFinishCallback = null;
            transitionFinishCallback.onTransitionFinished(null);
        }
    }
}
