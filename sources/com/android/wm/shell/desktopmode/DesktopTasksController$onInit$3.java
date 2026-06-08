package com.android.wm.shell.desktopmode;

import com.android.wm.shell.recents.RecentsTransitionStateListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$onInit$3 implements RecentsTransitionStateListener {
    public /* synthetic */ DesktopTasksController this$0;

    @Override // com.android.wm.shell.recents.RecentsTransitionStateListener
    public final void onTransitionStateChanged(int i) {
        DesktopTasksController desktopTasksController = this.this$0;
        DesktopTasksController.logV$4("Recents transition state changed: %s", i != 1 ? i != 2 ? i != 3 ? "UNKNOWN" : "TRANSITION_STATE_ANIMATING" : "TRANSITION_STATE_REQUESTED" : "TRANSITION_STATE_NOT_RUNNING");
        desktopTasksController.recentsTransitionState = i;
    }
}
