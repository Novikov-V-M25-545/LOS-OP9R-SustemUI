package com.android.wm.shell.transition;

import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultMixedHandler$$ExternalSyntheticLambda5 implements Transitions.TransitionFinishCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ DefaultMixedHandler$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        switch (this.$r8$classId) {
            case 0:
                DefaultMixedHandler defaultMixedHandler = (DefaultMixedHandler) this.f$0;
                DefaultMixedHandler$$ExternalSyntheticLambda4 defaultMixedHandler$$ExternalSyntheticLambda4 = (DefaultMixedHandler$$ExternalSyntheticLambda4) this.f$1;
                defaultMixedHandler.mPipHandler.mShellTaskOrganizer.applyTransaction(windowContainerTransaction);
                defaultMixedHandler$$ExternalSyntheticLambda4.onTransitionFinished(null);
                break;
            default:
                DefaultMixedHandler.MixedTransition mixedTransition = (DefaultMixedHandler.MixedTransition) this.f$0;
                TransitionInfo transitionInfo = (TransitionInfo) this.f$1;
                mixedTransition.mInFlightSubAnimations--;
                if (mixedTransition.mInfo != null && ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -1915658714613334671L, 21, Long.valueOf(r1.getDebugId()), Long.valueOf(transitionInfo.getDebugId()), Long.valueOf(mixedTransition.mInFlightSubAnimations));
                }
                mixedTransition.joinFinishArgs(windowContainerTransaction);
                if (mixedTransition.mInFlightSubAnimations == 0) {
                    mixedTransition.mFinishCB.onTransitionFinished(mixedTransition.mFinishWCT);
                }
                break;
        }
    }
}
