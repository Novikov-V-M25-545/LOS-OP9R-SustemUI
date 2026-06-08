package com.android.wm.shell.pip.phone;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.IAccessibilityInteractionConnectionCallback;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.phone.PipAccessibilityInteractionConnection;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipAccessibilityInteractionConnection$PipAccessibilityInteractionConnectionImpl$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ PipAccessibilityInteractionConnection.PipAccessibilityInteractionConnectionImpl f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Bundle f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ IAccessibilityInteractionConnectionCallback f$5;

    @Override // java.lang.Runnable
    public final void run() {
        PipAccessibilityInteractionConnection.PipAccessibilityInteractionConnectionImpl pipAccessibilityInteractionConnectionImpl = this.f$0;
        long j = this.f$1;
        int i = this.f$2;
        Bundle bundle = this.f$3;
        int i2 = this.f$4;
        IAccessibilityInteractionConnectionCallback iAccessibilityInteractionConnectionCallback = this.f$5;
        PipAccessibilityInteractionConnection pipAccessibilityInteractionConnection = PipAccessibilityInteractionConnection.this;
        PipTaskOrganizer pipTaskOrganizer = pipAccessibilityInteractionConnection.mTaskOrganizer;
        PipSnapAlgorithm pipSnapAlgorithm = pipAccessibilityInteractionConnection.mSnapAlgorithm;
        PipMotionHelper pipMotionHelper = pipAccessibilityInteractionConnection.mMotionHelper;
        PipBoundsState pipBoundsState = pipAccessibilityInteractionConnection.mPipBoundsState;
        boolean z = false;
        z = false;
        if (j == AccessibilityNodeInfo.ROOT_NODE_ID) {
            int i3 = 1;
            if (i == R.id.action_pip_resize) {
                if (pipBoundsState.getBounds().width() == pipAccessibilityInteractionConnection.mNormalBounds.width() && pipBoundsState.getBounds().height() == pipAccessibilityInteractionConnection.mNormalBounds.height()) {
                    PipSnapAlgorithm.applySnapFraction(pipAccessibilityInteractionConnection.mExpandedBounds, pipAccessibilityInteractionConnection.mExpandedMovementBounds, pipSnapAlgorithm.getSnapFraction(0, pipBoundsState.getBounds(), pipAccessibilityInteractionConnection.mNormalMovementBounds));
                    Rect rect = pipAccessibilityInteractionConnection.mExpandedBounds;
                    PipAccessibilityInteractionConnection$$ExternalSyntheticLambda0 pipAccessibilityInteractionConnection$$ExternalSyntheticLambda0 = new PipAccessibilityInteractionConnection$$ExternalSyntheticLambda0(z ? 1 : 0);
                    pipAccessibilityInteractionConnection$$ExternalSyntheticLambda0.f$0 = pipAccessibilityInteractionConnection;
                    VarHandle.storeStoreFence();
                    pipTaskOrganizer.scheduleFinishResizePip(rect, 0, pipAccessibilityInteractionConnection$$ExternalSyntheticLambda0);
                } else {
                    PipSnapAlgorithm.applySnapFraction(pipAccessibilityInteractionConnection.mNormalBounds, pipAccessibilityInteractionConnection.mNormalMovementBounds, pipSnapAlgorithm.getSnapFraction(0, pipBoundsState.getBounds(), pipAccessibilityInteractionConnection.mExpandedMovementBounds));
                    Rect rect2 = pipAccessibilityInteractionConnection.mNormalBounds;
                    PipAccessibilityInteractionConnection$$ExternalSyntheticLambda0 pipAccessibilityInteractionConnection$$ExternalSyntheticLambda02 = new PipAccessibilityInteractionConnection$$ExternalSyntheticLambda0(i3);
                    pipAccessibilityInteractionConnection$$ExternalSyntheticLambda02.f$0 = pipAccessibilityInteractionConnection;
                    VarHandle.storeStoreFence();
                    pipTaskOrganizer.scheduleFinishResizePip(rect2, 0, pipAccessibilityInteractionConnection$$ExternalSyntheticLambda02);
                }
            } else if (i == R.id.action_pip_stash) {
                pipMotionHelper.getClass();
                Rect rect3 = new Rect();
                PipBoundsState pipBoundsState2 = pipMotionHelper.mPipBoundsState;
                Rect rect4 = pipBoundsState2.mPipDisplayLayoutState.getDisplayLayout().mStableInsets;
                int i4 = pipBoundsState2.getBounds().left == pipBoundsState2.mMovementBounds.left ? 1 : 2;
                float fWidth = i4 == 1 ? (pipBoundsState2.mStashOffset - pipBoundsState2.getBounds().width()) + rect4.left : (pipBoundsState2.mPipDisplayLayoutState.getDisplayBounds().right - pipBoundsState2.mStashOffset) - rect4.right;
                rect3.set((int) fWidth, pipBoundsState2.getBounds().top, (int) (fWidth + pipBoundsState2.getBounds().width()), pipBoundsState2.getBounds().bottom);
                pipMotionHelper.resizeAndAnimatePipUnchecked$1(rect3);
                pipBoundsState2.setStashed(i4);
            } else if (i == R.id.action_pip_unstash) {
                pipAccessibilityInteractionConnection.mUnstashCallback.run();
                pipBoundsState.setStashed(0);
            } else if (i == 16) {
                PipTouchHandler pipTouchHandler = pipAccessibilityInteractionConnection.mCallbacks.f$0;
                pipTouchHandler.mMenuController.showMenuInternal$1(1, pipTouchHandler.mPipBoundsState.getBounds(), true, pipTouchHandler.willResizeMenu(), false);
            } else if (i == 262144) {
                pipMotionHelper.expandLeavePip$1(false, false);
            } else if (i == 1048576) {
                pipMotionHelper.dismissPip();
            } else if (i == 16908354) {
                int i5 = bundle.getInt("ACTION_ARGUMENT_MOVE_WINDOW_X");
                int i6 = bundle.getInt("ACTION_ARGUMENT_MOVE_WINDOW_Y");
                new Rect().set(pipBoundsState.getBounds());
                pipAccessibilityInteractionConnection.mTmpBounds.offsetTo(i5, i6);
                pipMotionHelper.movePip(pipAccessibilityInteractionConnection.mTmpBounds, false);
            }
            z = true;
        }
        try {
            iAccessibilityInteractionConnectionCallback.setPerformAccessibilityActionResult(z, i2);
        } catch (RemoteException unused) {
        }
    }
}
