package com.android.wm.shell.recents;

import android.app.ActivityTaskManager;
import android.os.RemoteException;
import android.util.Slog;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentsTransitionHandler$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ RecentsTransitionHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                RecentsTransitionHandler recentsTransitionHandler = (RecentsTransitionHandler) obj;
                recentsTransitionHandler.mRecentTasksController.mTransitionHandler = recentsTransitionHandler;
                Transitions transitions = recentsTransitionHandler.mTransitions;
                transitions.addHandler(recentsTransitionHandler);
                transitions.registerObserver(recentsTransitionHandler);
                break;
            case 1:
                RecentsTransitionHandler.RecentsController recentsController = (RecentsTransitionHandler.RecentsController) obj;
                if (recentsController.mTransition != null) {
                    try {
                        ActivityTaskManager.getService().detachNavigationBarFromApp(recentsController.mTransition);
                    } catch (RemoteException e) {
                        Slog.e("RecentsTransitionHandler", "Failed to detach the navigation bar from app", e);
                        return;
                    }
                    break;
                }
                break;
            case 2:
                RecentsTransitionHandler.RecentsController recentsController2 = (RecentsTransitionHandler.RecentsController) obj;
                int i2 = RecentsTransitionHandler.RecentsController.$r8$clinit;
                recentsController2.getClass();
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -8322929235470962491L, 1, Long.valueOf(recentsController2.mInstanceId));
                }
                recentsController2.finishInner(recentsController2.mWillFinishToHome, false, null, "deathRecipient");
                break;
            default:
                int i3 = RecentsTransitionHandler.RecentsController.$r8$clinit;
                ((RecentsTransitionHandler.RecentsController) obj).finishInner(true, false, null, "merge");
                break;
        }
    }
}
