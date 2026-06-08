package com.android.wm.shell.desktopmode.minimize;

import android.app.ActivityManager;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.transition.OneShotRemoteHandler;
import com.android.wm.shell.transition.Transitions;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopWindowLimitRemoteHandler implements Transitions.TransitionHandler {
    public OneShotRemoteHandler oneShotRemoteHandler;
    public RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    public int taskIdToMinimize;
    public IBinder transition;

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        this.transition = iBinder;
        return this.oneShotRemoteHandler.handleRequest(iBinder, transitionRequestInfo);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Object next;
        if (!Intrinsics.areEqual(iBinder, this.transition)) {
            return false;
        }
        int i = this.taskIdToMinimize;
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TransitionInfo.Change change = (TransitionInfo.Change) next;
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && taskInfo.taskId == i && change.getMode() == 4) {
                break;
            }
        }
        TransitionInfo.Change change2 = (TransitionInfo.Change) next;
        if (change2 == null) {
            return false;
        }
        ActivityManager.RunningTaskInfo taskInfo2 = change2.getTaskInfo();
        if (taskInfo2 != null && taskInfo2.isFreeform() && TransitionUtil.isOpeningMode(transitionInfo.getType())) {
            this.rootTaskDisplayAreaOrganizer.reparentToDisplayArea(taskInfo2.displayId, transaction, change2.getLeash());
        }
        return this.oneShotRemoteHandler.startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
    }
}
