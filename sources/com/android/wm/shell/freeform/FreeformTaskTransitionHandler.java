package com.android.wm.shell.freeform;

import android.app.WindowConfiguration;
import android.os.Handler;
import android.os.IBinder;
import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FreeformTaskTransitionHandler implements Transitions.TransitionHandler, FreeformTaskTransitionStarter {
    public ShellExecutor mAnimExecutor;
    public Handler mAnimHandler;
    public ArrayMap mAnimations;
    public DisplayController mDisplayController;
    public ShellExecutor mMainExecutor;
    public List mPendingTransitionTokens;
    public Transitions mTransitions;

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        ArrayList arrayList = (ArrayList) this.mAnimations.get(iBinder2);
        if (arrayList == null) {
            return;
        }
        ShellExecutor shellExecutor = this.mAnimExecutor;
        FreeformTaskTransitionHandler$$ExternalSyntheticLambda0 freeformTaskTransitionHandler$$ExternalSyntheticLambda0 = new FreeformTaskTransitionHandler$$ExternalSyntheticLambda0(0);
        freeformTaskTransitionHandler$$ExternalSyntheticLambda0.f$0 = arrayList;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(freeformTaskTransitionHandler$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean startAnimation(android.os.IBinder r19, android.window.TransitionInfo r20, android.view.SurfaceControl.Transaction r21, android.view.SurfaceControl.Transaction r22, com.android.wm.shell.transition.Transitions.TransitionFinishCallback r23) {
        /*
            Method dump skipped, instruction units count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.freeform.FreeformTaskTransitionHandler.startAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):boolean");
    }

    @Override // com.android.wm.shell.freeform.FreeformTaskTransitionStarter
    public final IBinder startMinimizedModeTransition(WindowContainerTransaction windowContainerTransaction, int i, boolean z) {
        IBinder iBinderStartTransition = this.mTransitions.startTransition(1020, windowContainerTransaction, this);
        this.mPendingTransitionTokens.add(iBinderStartTransition);
        return iBinderStartTransition;
    }

    @Override // com.android.wm.shell.freeform.FreeformTaskTransitionStarter
    public final IBinder startPipTransition(WindowContainerTransaction windowContainerTransaction) {
        IBinder iBinderStartTransition = this.mTransitions.startTransition(10, windowContainerTransaction, null);
        this.mPendingTransitionTokens.add(iBinderStartTransition);
        return iBinderStartTransition;
    }

    @Override // com.android.wm.shell.freeform.FreeformTaskTransitionStarter
    public final IBinder startRemoveTransition(WindowContainerTransaction windowContainerTransaction) {
        IBinder iBinderStartTransition = this.mTransitions.startTransition(2, windowContainerTransaction, this);
        this.mPendingTransitionTokens.add(iBinderStartTransition);
        return iBinderStartTransition;
    }

    @Override // com.android.wm.shell.freeform.FreeformTaskTransitionStarter
    public final void startWindowingModeTransition(int i, WindowContainerTransaction windowContainerTransaction) {
        int i2;
        if (i == 1) {
            i2 = 1008;
        } else {
            if (i != 5) {
                throw new IllegalArgumentException("Unexpected target windowing mode " + WindowConfiguration.windowingModeToString(i));
            }
            i2 = 1009;
        }
        this.mPendingTransitionTokens.add(this.mTransitions.startTransition(i2, windowContainerTransaction, this));
    }
}
