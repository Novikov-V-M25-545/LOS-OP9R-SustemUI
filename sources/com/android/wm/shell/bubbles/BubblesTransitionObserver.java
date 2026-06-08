package com.android.wm.shell.bubbles;

import android.os.IBinder;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubblesTransitionObserver implements Transitions.TransitionObserver {
    public BubbleController mBubbleController;
    public BubbleData mBubbleData;

    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onTransitionReady(android.os.IBinder r3, android.window.TransitionInfo r4, android.view.SurfaceControl.Transaction r5, android.view.SurfaceControl.Transaction r6) {
        /*
            r2 = this;
            com.android.wm.shell.bubbles.BubbleData r3 = r2.mBubbleData
            com.android.wm.shell.bubbles.BubbleController r5 = r2.mBubbleController
            com.android.wm.shell.bubbles.BubbleStackView r6 = r5.mStackView
            if (r6 == 0) goto L12
            boolean r0 = r6.mIsExpansionAnimating
            if (r0 != 0) goto L8c
            boolean r6 = r6.mIsBubbleSwitchAnimating
            if (r6 == 0) goto L12
            goto L8c
        L12:
            boolean r6 = r3.mExpanded
            if (r6 == 0) goto L8c
            com.android.wm.shell.bubbles.BubbleViewProvider r6 = r3.mSelectedBubble
            if (r6 != 0) goto L1c
            goto L8c
        L1c:
            int r6 = r6.getTaskId()
            r0 = -1
            if (r6 != r0) goto L24
            goto L8c
        L24:
            int r5 = r5.getCurrentViewDisplayId()
            java.util.List r4 = r4.getChanges()
            java.util.Iterator r4 = r4.iterator()
        L30:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L8c
            java.lang.Object r0 = r4.next()
            android.window.TransitionInfo$Change r0 = (android.window.TransitionInfo.Change) r0
            int r1 = r0.getMode()
            boolean r1 = com.android.wm.shell.shared.TransitionUtil.isOpeningType(r1)
            if (r1 != 0) goto L47
            goto L30
        L47:
            int r1 = r0.getEndDisplayId()
            if (r1 == r5) goto L4e
            goto L30
        L4e:
            android.app.ActivityManager$RunningTaskInfo r1 = r0.getTaskInfo()
            android.window.ActivityTransitionInfo r0 = r0.getActivityTransitionInfo()
            if (r1 == 0) goto L61
            int r0 = r1.taskId
            boolean r0 = r2.shouldBypassCollapseForTask(r0, r6)
            if (r0 == 0) goto L6e
            goto L30
        L61:
            if (r0 == 0) goto L30
            int r0 = r0.getTaskId()
            boolean r0 = r2.shouldBypassCollapseForTask(r0, r6)
            if (r0 == 0) goto L6e
            goto L30
        L6e:
            boolean[] r2 = com.android.internal.protolog.ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled
            r4 = 1
            boolean r2 = r2[r4]
            if (r2 == 0) goto L88
            long r5 = (long) r6
            com.android.wm.shell.protolog.ShellProtoLogGroup r2 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            r0 = 4449945987885578789(0x3dc1624c95983a25, double:3.162127738415431E-11)
            com.android.internal.protolog.ProtoLogImpl_1322769534.d(r2, r0, r4, r5)
        L88:
            r2 = 0
            r3.setExpanded(r2)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.bubbles.BubblesTransitionObserver.onTransitionReady(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction):void");
    }

    public final boolean shouldBypassCollapseForTask(int i, int i2) {
        if (i == -1) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[3]) {
                ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 2914329121412363628L, 0, null);
                return true;
            }
        } else {
            if (i != i2) {
                return false;
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 5665885053458919595L, 1, Long.valueOf(i));
            }
        }
        return true;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionStarting(IBinder iBinder) {
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionFinished(IBinder iBinder, boolean z) {
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
    }
}
