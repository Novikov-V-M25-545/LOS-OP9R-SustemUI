package com.android.wm.shell.pip.phone;

import android.app.ActivityTaskManager;
import android.graphics.Rect;
import android.os.RemoteException;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda13 implements DisplayChangeController.OnDisplayChangingListener {
    public /* synthetic */ PipController f$0;

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public final void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        PipController pipController = this.f$0;
        PipDisplayLayoutState pipDisplayLayoutState = pipController.mPipDisplayLayoutState;
        PipTouchHandler pipTouchHandler = pipController.mTouchHandler;
        PipTaskOrganizer pipTaskOrganizer = pipController.mPipTaskOrganizer;
        PipBoundsState pipBoundsState = pipController.mPipBoundsState;
        if (i2 == i3 || pipController.mPipTransitionController.handleRotateDisplay(i2, i3, windowContainerTransaction)) {
            return;
        }
        if (pipBoundsState.mPipDisplayLayoutState.getDisplayLayout().mRotation == i3) {
            pipBoundsState.mBoundsScale = Math.min(pipBoundsState.mBounds.width() / pipBoundsState.mMaxSize.x, 1.0f);
            pipController.updateMovementBounds(null, false, false, false, windowContainerTransaction);
            return;
        }
        boolean zIsInPip = pipTaskOrganizer.isInPip();
        PipTransitionState pipTransitionState = pipTaskOrganizer.mPipTransitionState;
        if (!zIsInPip || pipTransitionState.mState == 2) {
            pipDisplayLayoutState.rotateTo(i3);
            pipController.updateMovementBounds(pipBoundsState.mNormalBounds, true, false, false, windowContainerTransaction);
            if (pipTransitionState.mState == 2) {
                pipTaskOrganizer.enterPipWithAlphaAnimation(pipTaskOrganizer.mPipBoundsAlgorithm.getEntryDestinationBounds(), pipTaskOrganizer.mEnterAnimationDuration);
                return;
            }
            return;
        }
        PipAnimationController.PipTransitionAnimator pipTransitionAnimator = pipTaskOrganizer.mPipAnimationController.mCurrentAnimator;
        Rect bounds = (pipTransitionAnimator == null || !pipTransitionAnimator.isRunning()) ? pipTaskOrganizer.mPipBoundsState.getBounds() : new Rect(pipTransitionAnimator.mDestinationBounds);
        Rect rect = new Rect();
        Rect rect2 = pipController.mTmpInsetBounds;
        PipBoundsAlgorithm pipBoundsAlgorithm = pipController.mPipBoundsAlgorithm;
        if (i != pipDisplayLayoutState.mDisplayId || i2 == i3) {
            return;
        }
        try {
            ActivityTaskManager.RootTaskInfo rootTaskInfo = ActivityTaskManager.getService().getRootTaskInfo(2, 0);
            if (rootTaskInfo == null) {
                return;
            }
            PipSnapAlgorithm pipSnapAlgorithm = pipBoundsAlgorithm.mSnapAlgorithm;
            Rect rect3 = new Rect(bounds);
            float snapFraction = pipSnapAlgorithm.getSnapFraction(pipBoundsState.mStashedState, rect3, pipBoundsAlgorithm.getMovementBounds(rect3));
            pipDisplayLayoutState.rotateTo(i3);
            pipTouchHandler.updatePipSizeConstraints(pipTouchHandler.mPipBoundsState.mNormalBounds, pipBoundsState.mAspectRatio);
            float f = pipBoundsState.mMaxSize.x;
            float f2 = pipBoundsState.mBoundsScale;
            rect3.set(0, 0, (int) (f * f2), (int) (r1.y * f2));
            PipSnapAlgorithm.applySnapFraction(rect3, pipBoundsAlgorithm.getMovementBounds(rect3, false, pipDisplayLayoutState.getDisplayLayout()), snapFraction, pipBoundsState.mStashedState, pipBoundsState.mStashOffset, pipDisplayLayoutState.getDisplayBounds(), pipDisplayLayoutState.getDisplayLayout().mStableInsets);
            pipBoundsAlgorithm.getInsetBounds(rect2);
            rect.set(rect3);
            windowContainerTransaction.setBounds(rootTaskInfo.token, rect);
            pipController.mMenuController.hideMenu();
            Rect bounds2 = pipBoundsState.getBounds();
            Rect rect4 = pipController.mTmpInsetBounds;
            Rect rect5 = new Rect();
            pipTouchHandler.mPipBoundsAlgorithm.getClass();
            PipBoundsAlgorithm.getMovementBounds(rect, rect4, rect5, 0);
            if ((pipTouchHandler.mPipBoundsState.mMovementBounds.bottom - pipTouchHandler.mMovementBoundsExtraOffsets) - pipTouchHandler.mBottomOffsetBufferPx <= bounds2.top) {
                rect.offsetTo(rect.left, rect5.bottom);
            }
            if (!pipController.mIsInFixedRotation) {
                pipBoundsState.mIsImeShowing = false;
                pipBoundsState.mImeHeight = 0;
                pipTouchHandler.mIsShelfShowing = false;
                pipTouchHandler.mShelfHeight = 0;
                pipTouchHandler.mIsImeShowing = false;
                pipTouchHandler.mImeHeight = 0;
            }
            pipController.updateMovementBounds(rect, true, false, false, windowContainerTransaction);
        } catch (RemoteException e) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 1384159325629332473L, 0, "PipController", String.valueOf(e));
            }
        }
    }
}
