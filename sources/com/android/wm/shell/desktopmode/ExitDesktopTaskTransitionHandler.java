package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.util.LatencyTracker;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.animation.DesktopToFullscreenTaskAnimator;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ExitDesktopTaskTransitionHandler implements Transitions.TransitionHandler {
    public Context mContext;
    public DisplayController mDisplayController;
    public Handler mHandler;
    public InteractionJankMonitor mInteractionJankMonitor;
    public LatencyTracker mLatencyTracker;
    public DesktopTasksController$$ExternalSyntheticLambda5 mOnAnimationFinishedCallback;
    public List mPendingTransitionTokens;
    public Point mPosition;
    public EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 mTransactionSupplier;
    public Transitions mTransitions;

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        ExitDesktopTaskTransitionHandler exitDesktopTaskTransitionHandler;
        IBinder iBinder2;
        SurfaceControl.Transaction transaction3;
        SurfaceControl.Transaction transaction4;
        Transitions.TransitionFinishCallback transitionFinishCallback2;
        ActivityManager.RunningTaskInfo taskInfo;
        boolean zStartChangeTransition = false;
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if ((change.getFlags() & 2) == 0 && (taskInfo = change.getTaskInfo()) != null && taskInfo.taskId != -1 && change.getMode() == 6) {
                exitDesktopTaskTransitionHandler = this;
                iBinder2 = iBinder;
                transaction3 = transaction;
                transaction4 = transaction2;
                transitionFinishCallback2 = transitionFinishCallback;
                zStartChangeTransition = exitDesktopTaskTransitionHandler.startChangeTransition(iBinder2, transitionInfo.getType(), change, transaction3, transaction4, transitionFinishCallback2) | zStartChangeTransition;
            } else {
                exitDesktopTaskTransitionHandler = this;
                iBinder2 = iBinder;
                transaction3 = transaction;
                transaction4 = transaction2;
                transitionFinishCallback2 = transitionFinishCallback;
            }
            this = exitDesktopTaskTransitionHandler;
            iBinder = iBinder2;
            transaction = transaction3;
            transaction2 = transaction4;
            transitionFinishCallback = transitionFinishCallback2;
        }
        ExitDesktopTaskTransitionHandler exitDesktopTaskTransitionHandler2 = this;
        exitDesktopTaskTransitionHandler2.mPendingTransitionTokens.remove(iBinder);
        if (zStartChangeTransition) {
            exitDesktopTaskTransitionHandler2.mLatencyTracker.onActionEnd(32);
        }
        return zStartChangeTransition;
    }

    public boolean startChangeTransition(IBinder iBinder, int i, TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (this.mPendingTransitionTokens.contains(iBinder)) {
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (DesktopModeTransitionTypes.isExitDesktopModeTransition(i) && taskInfo.getWindowingMode() == 1) {
                this.mInteractionJankMonitor.begin(change.getLeash(), this.mContext, this.mHandler, 108);
                Context context = this.mContext;
                EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 = this.mTransactionSupplier;
                Objects.requireNonNull(enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0);
                ExitDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 exitDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 = new ExitDesktopTaskTransitionHandler$$ExternalSyntheticLambda0(0);
                exitDesktopTaskTransitionHandler$$ExternalSyntheticLambda0.f$0 = enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                DesktopToFullscreenTaskAnimator desktopToFullscreenTaskAnimator = new DesktopToFullscreenTaskAnimator(context, exitDesktopTaskTransitionHandler$$ExternalSyntheticLambda0, this.mDisplayController);
                ExitDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 exitDesktopTaskTransitionHandler$$ExternalSyntheticLambda02 = new ExitDesktopTaskTransitionHandler$$ExternalSyntheticLambda0(1);
                exitDesktopTaskTransitionHandler$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                desktopToFullscreenTaskAnimator.animate(change, transaction, transitionFinishCallback, exitDesktopTaskTransitionHandler$$ExternalSyntheticLambda02, this.mPosition);
                return true;
            }
        }
        return false;
    }
}
