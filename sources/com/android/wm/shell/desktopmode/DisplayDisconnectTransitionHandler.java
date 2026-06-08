package com.android.wm.shell.desktopmode;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.Transitions;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayDisconnectTransitionHandler implements Transitions.TransitionHandler {
    public Set pendingTransitions;
    public Transitions transitions;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DisplayDisconnectTransitionHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ DisplayDisconnectTransitionHandler this$0;

        @Override // java.lang.Runnable
        public final void run() {
            DisplayDisconnectTransitionHandler displayDisconnectTransitionHandler = this.this$0;
            displayDisconnectTransitionHandler.transitions.addHandler(displayDisconnectTransitionHandler);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        TransitionRequestInfo.DisplayChange displayChange = transitionRequestInfo.getDisplayChange();
        if (displayChange != null && DesktopExperienceFlags.ENABLE_DISPLAY_DISCONNECT_INTERACTION.isTrue() && displayChange.getDisconnectReparentDisplay() != -1) {
            this.pendingTransitions.add(iBinder);
        }
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (!this.pendingTransitions.contains(iBinder)) {
            return false;
        }
        transaction.apply();
        transitionFinishCallback.onTransitionFinished(null);
        this.pendingTransitions.remove(iBinder);
        return true;
    }
}
