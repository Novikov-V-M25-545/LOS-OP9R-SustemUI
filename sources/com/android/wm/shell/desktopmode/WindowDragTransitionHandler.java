package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorSurface;
import com.android.wm.shell.transition.Transitions;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowDragTransitionHandler implements Transitions.TransitionHandler {
    public MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController;

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        if (!DesktopExperienceFlags.ENABLE_WINDOW_DROP_SMOOTH_TRANSITION.isTrue() || transaction == null) {
            return;
        }
        MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController = this.multiDisplayDragMoveIndicatorController;
        Iterator it = multiDisplayDragMoveIndicatorController.dragIndicators.values().iterator();
        while (it.hasNext()) {
            for (MultiDisplayDragMoveIndicatorSurface multiDisplayDragMoveIndicatorSurface : ((Map) it.next()).values()) {
                SurfaceControl surfaceControl = multiDisplayDragMoveIndicatorSurface.surface;
                if (surfaceControl != null) {
                    transaction.remove(surfaceControl);
                }
                multiDisplayDragMoveIndicatorSurface.surface = null;
            }
        }
        multiDisplayDragMoveIndicatorController.dragIndicators.clear();
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        ActivityManager.RunningTaskInfo taskInfo;
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            SurfaceControl leash = change.getLeash();
            Rect endAbsBounds = change.getEndAbsBounds();
            Point endRelOffset = change.getEndRelOffset();
            transaction.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).setPosition(leash, endRelOffset.x, endRelOffset.y);
            transaction2.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).setPosition(leash, endRelOffset.x, endRelOffset.y);
            if (DesktopExperienceFlags.ENABLE_WINDOW_DROP_SMOOTH_TRANSITION.isTrue() && (taskInfo = change.getTaskInfo()) != null) {
                this.multiDisplayDragMoveIndicatorController.onDragEnd(taskInfo.taskId, transaction2);
            }
        }
        transaction.apply();
        transitionFinishCallback.onTransitionFinished(null);
        return true;
    }
}
