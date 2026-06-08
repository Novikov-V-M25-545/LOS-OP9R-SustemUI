package com.android.wm.shell.transition;

import android.window.DesktopExperienceFlags;
import android.window.RemoteTransition;
import android.window.StartingWindowRemovalInfo;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Transitions$ShellTransitionImpl$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ Transitions$ShellTransitionImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Transitions.ShellTransitionImpl shellTransitionImpl = (Transitions.ShellTransitionImpl) this.f$0;
                shellTransitionImpl.this$0.mRemoteTransitionHandler.removeFiltered((RemoteTransition) this.f$1);
                break;
            case 1:
                Transitions.ShellTransitionImpl shellTransitionImpl2 = (Transitions.ShellTransitionImpl) this.f$0;
                FocusTransitionListener focusTransitionListener = (FocusTransitionListener) this.f$1;
                FocusTransitionObserver focusTransitionObserver = shellTransitionImpl2.this$0.mFocusTransitionObserver;
                focusTransitionObserver.getClass();
                if (DesktopExperienceFlags.ENABLE_DISPLAY_FOCUS_IN_SHELL_TRANSITIONS.isTrue()) {
                    focusTransitionObserver.mLocalListeners.remove(focusTransitionListener);
                    break;
                }
                break;
            default:
                Transitions.TransitionPlayerImpl transitionPlayerImpl = (Transitions.TransitionPlayerImpl) this.f$0;
                Transitions.this.mOrganizer.removeStartingWindow((StartingWindowRemovalInfo) this.f$1);
                break;
        }
    }
}
