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
public final /* synthetic */ class RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RecentsTransitionHandler.RecentsController f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                RecentsTransitionHandler.RecentsController recentsController = this.f$0;
                boolean z = this.f$1;
                Transitions.TransitionFinishCallback transitionFinishCallback = recentsController.mFinishCB;
                if (transitionFinishCallback != null && z) {
                    int displayId = recentsController.mInfo.getRootCount() > 0 ? recentsController.mInfo.getRoot(0).getDisplayId() : 0;
                    try {
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -4169896698222200348L, 1, Long.valueOf(recentsController.mInstanceId));
                        }
                        ActivityTaskManager.getService().focusTopTask(displayId);
                    } catch (RemoteException e) {
                        Slog.e("RecentsTransitionHandler", "Failed to set focused task", e);
                        return;
                    }
                } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -7556875887646265289L, 15, Boolean.valueOf(transitionFinishCallback != null), Boolean.valueOf(z));
                }
                break;
            default:
                this.f$0.mWillFinishToHome = this.f$1;
                break;
        }
    }
}
