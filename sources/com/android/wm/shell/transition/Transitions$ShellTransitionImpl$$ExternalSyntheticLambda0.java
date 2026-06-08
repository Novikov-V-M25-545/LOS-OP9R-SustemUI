package com.android.wm.shell.transition;

import android.util.Pair;
import android.window.RemoteTransition;
import android.window.TransitionFilter;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Transitions$ShellTransitionImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Transitions.ShellTransitionImpl f$0;
    public /* synthetic */ TransitionFilter f$1;
    public /* synthetic */ RemoteTransition f$2;

    public /* synthetic */ Transitions$ShellTransitionImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Transitions.ShellTransitionImpl shellTransitionImpl = this.f$0;
                TransitionFilter transitionFilter = this.f$1;
                RemoteTransition remoteTransition = this.f$2;
                RemoteTransitionHandler remoteTransitionHandler = shellTransitionImpl.this$0.mRemoteTransitionHandler;
                remoteTransitionHandler.getClass();
                remoteTransitionHandler.handleDeath(remoteTransition.asBinder(), null);
                remoteTransitionHandler.mTakeoverFilters.add(new Pair(transitionFilter, remoteTransition));
                break;
            default:
                Transitions.ShellTransitionImpl shellTransitionImpl2 = this.f$0;
                TransitionFilter transitionFilter2 = this.f$1;
                RemoteTransition remoteTransition2 = this.f$2;
                RemoteTransitionHandler remoteTransitionHandler2 = shellTransitionImpl2.this$0.mRemoteTransitionHandler;
                remoteTransitionHandler2.getClass();
                remoteTransitionHandler2.handleDeath(remoteTransition2.asBinder(), null);
                remoteTransitionHandler2.mFilters.add(new Pair(transitionFilter2, remoteTransition2));
                break;
        }
    }
}
