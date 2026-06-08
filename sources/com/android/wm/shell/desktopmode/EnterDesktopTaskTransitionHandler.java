package com.android.wm.shell.desktopmode;

import android.content.Context;
import android.os.IBinder;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.util.LatencyTracker;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EnterDesktopTaskTransitionHandler implements Transitions.TransitionHandler {
    public Context mContext;
    public InteractionJankMonitor mInteractionJankMonitor;
    public LatencyTracker mLatencyTracker;
    public DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl mOnTaskResizeAnimationListener;
    public List mPendingTransitionTokens;
    public EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 mTransactionSupplier;
    public Transitions mTransitions;

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    public final IBinder moveToDesktop(WindowContainerTransaction windowContainerTransaction, DesktopModeTransitionSource desktopModeTransitionSource) {
        Transitions transitions = this.mTransitions;
        int iOrdinal = desktopModeTransitionSource.ordinal();
        IBinder iBinderStartTransition = transitions.startTransition(iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? 1104 : 1103 : 1101 : 1102, windowContainerTransaction, this);
        this.mPendingTransitionTokens.add(iBinderStartTransition);
        return iBinderStartTransition;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean startAnimation(android.os.IBinder r12, android.window.TransitionInfo r13, android.view.SurfaceControl.Transaction r14, android.view.SurfaceControl.Transaction r15, com.android.wm.shell.transition.Transitions.TransitionFinishCallback r16) {
        /*
            r11 = this;
            java.util.List r0 = r13.getChanges()
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
        La:
            boolean r3 = r0.hasNext()
            r4 = 1101(0x44d, float:1.543E-42)
            if (r3 == 0) goto Laf
            java.lang.Object r3 = r0.next()
            r6 = r3
            android.window.TransitionInfo$Change r6 = (android.window.TransitionInfo.Change) r6
            int r3 = r6.getFlags()
            r3 = r3 & 2
            if (r3 == 0) goto L22
            goto La
        L22:
            android.app.ActivityManager$RunningTaskInfo r3 = r6.getTaskInfo()
            if (r3 == 0) goto La
            int r3 = r3.taskId
            r5 = -1
            if (r3 != r5) goto L2e
            goto La
        L2e:
            int r3 = r6.getMode()
            r5 = 6
            if (r3 != r5) goto La
            int r3 = r13.getType()
            java.util.List r5 = r11.mPendingTransitionTokens
            boolean r5 = r5.contains(r12)
            if (r5 != 0) goto L43
        L41:
            r3 = r1
            goto Lac
        L43:
            android.app.ActivityManager$RunningTaskInfo r5 = r6.getTaskInfo()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r7 = 1102(0x44e, float:1.544E-42)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r8 = 1103(0x44f, float:1.546E-42)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r9 = 1104(0x450, float:1.547E-42)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Integer[] r4 = new java.lang.Integer[]{r4, r7, r8, r9}
            java.util.List r4 = java.util.Arrays.asList(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r3 = r4.contains(r3)
            if (r3 == 0) goto L41
            int r3 = r5.getWindowingMode()
            r4 = 5
            if (r3 != r4) goto L41
            com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel$ExclusionRegionListenerImpl r3 = r11.mOnTaskResizeAnimationListener
            if (r3 != 0) goto L82
            java.lang.String r3 = "EnterDesktopTaskTransitionHandler"
            java.lang.String r4 = "onTaskResizeAnimationListener is not available for this transition"
            android.util.Slog.e(r3, r4)
            goto L41
        L82:
            com.android.wm.shell.desktopmode.animation.EnterDesktopTaskAnimator r5 = new com.android.wm.shell.desktopmode.animation.EnterDesktopTaskAnimator
            android.content.Context r3 = r11.mContext
            com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 r4 = r11.mTransactionSupplier
            java.util.Objects.requireNonNull(r4)
            com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1 r7 = new com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1
            r7.<init>(r1)
            r7.f$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel$ExclusionRegionListenerImpl r4 = r11.mOnTaskResizeAnimationListener
            r5.<init>(r3, r7, r4)
            com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1 r10 = new com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1
            r3 = 1
            r10.<init>(r3)
            r10.f$0 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r7 = r14
            r8 = r15
            r9 = r16
            r5.animate(r6, r7, r8, r9, r10)
        Lac:
            r2 = r2 | r3
            goto La
        Laf:
            if (r2 == 0) goto Lbe
            int r13 = r13.getType()
            if (r13 != r4) goto Lbe
            com.android.internal.util.LatencyTracker r13 = r11.mLatencyTracker
            r14 = 31
            r13.onActionEnd(r14)
        Lbe:
            java.util.List r11 = r11.mPendingTransitionTokens
            r11.remove(r12)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler.startAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):boolean");
    }
}
