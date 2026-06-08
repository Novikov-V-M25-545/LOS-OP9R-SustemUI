package com.android.wm.shell.windowdecor;

import android.window.DesktopModeFlags;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.ShellDesktopStateImpl;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import java.lang.invoke.VarHandle;
import java.util.HashSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ DesktopModeWindowDecorViewModel f$0;

    @Override // java.lang.Runnable
    public final void run() {
        DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.f$0;
        desktopModeWindowDecorViewModel.mShellController.addKeyguardChangeListener(desktopModeWindowDecorViewModel.mDesktopModeKeyguardChangeListener);
        ShellCommandHandler shellCommandHandler = desktopModeWindowDecorViewModel.mShellCommandHandler;
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda6 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda6 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda6();
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda6.f$0 = desktopModeWindowDecorViewModel;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda6, desktopModeWindowDecorViewModel);
        DisplayInsetsController displayInsetsController = desktopModeWindowDecorViewModel.mDisplayInsetsController;
        DesktopModeWindowDecorViewModel.DesktopModeOnInsetsChangedListener desktopModeOnInsetsChangedListener = new DesktopModeWindowDecorViewModel.DesktopModeOnInsetsChangedListener();
        desktopModeOnInsetsChangedListener.this$0 = desktopModeWindowDecorViewModel;
        VarHandle.storeStoreFence();
        if (!displayInsetsController.mGlobalListeners.contains(desktopModeOnInsetsChangedListener)) {
            displayInsetsController.mGlobalListeners.add(desktopModeOnInsetsChangedListener);
        }
        DesktopTasksController desktopTasksController = desktopModeWindowDecorViewModel.mDesktopTasksController;
        DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl = new DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl();
        exclusionRegionListenerImpl.this$0 = desktopModeWindowDecorViewModel;
        VarHandle.storeStoreFence();
        desktopTasksController.toggleResizeDesktopTaskTransitionHandler.onTaskResizeAnimationListener = exclusionRegionListenerImpl;
        desktopTasksController.enterDesktopTaskTransitionHandler.mOnTaskResizeAnimationListener = exclusionRegionListenerImpl;
        desktopTasksController.dragToDesktopTransitionHandler.onTaskResizeAnimationListener = exclusionRegionListenerImpl;
        desktopTasksController.desktopImmersiveController.onTaskResizeAnimationListener = exclusionRegionListenerImpl;
        desktopTasksController.clientFullscreenRequestTransitionHandler.onTaskResizeAnimationListener = exclusionRegionListenerImpl;
        DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl2 = new DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl();
        exclusionRegionListenerImpl2.this$0 = desktopModeWindowDecorViewModel;
        VarHandle.storeStoreFence();
        desktopTasksController.returnToDragStartAnimator.taskRepositionAnimationListener = exclusionRegionListenerImpl2;
        if (DesktopModeFlags.ENABLE_DESKTOP_RECENTS_TRANSITIONS_CORNERS_BUGFIX.isTrue() || DesktopModeFlags.ENABLE_INPUT_LAYER_TRANSITION_FIX.isTrue()) {
            RecentsTransitionHandler recentsTransitionHandler = desktopModeWindowDecorViewModel.mRecentsTransitionHandler;
            DesktopModeWindowDecorViewModel.DesktopModeRecentsTransitionStateListener desktopModeRecentsTransitionStateListener = new DesktopModeWindowDecorViewModel.DesktopModeRecentsTransitionStateListener();
            desktopModeRecentsTransitionStateListener.this$0 = desktopModeWindowDecorViewModel;
            desktopModeRecentsTransitionStateListener.mAnimatingTaskIds = new HashSet();
            VarHandle.storeStoreFence();
            recentsTransitionHandler.mStateListeners.add(desktopModeRecentsTransitionStateListener);
        }
        desktopModeWindowDecorViewModel.mDisplayController.addDisplayChangingController(desktopModeWindowDecorViewModel.mOnDisplayChangingListener);
        ((ShellDesktopStateImpl) desktopModeWindowDecorViewModel.mShellDesktopState).desktopState.canEnterDesktopModeOrShowAppHandle();
        desktopModeWindowDecorViewModel.mFocusTransitionObserver.setLocalFocusTransitionListener(desktopModeWindowDecorViewModel, desktopModeWindowDecorViewModel.mMainExecutor);
        DesksOrganizer desksOrganizer = desktopModeWindowDecorViewModel.mDesksOrganizer;
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda7 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda7 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda7();
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda7.f$0 = desktopModeWindowDecorViewModel;
        VarHandle.storeStoreFence();
        RootTaskDesksOrganizer rootTaskDesksOrganizer = (RootTaskDesksOrganizer) desksOrganizer;
        if (!rootTaskDesksOrganizer.onTaskInfoChangedListeners.contains(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda7)) {
            rootTaskDesksOrganizer.onTaskInfoChangedListeners.add(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda7);
        }
        desktopModeWindowDecorViewModel.mLockTaskChangeListener.listeners.add(desktopModeWindowDecorViewModel);
    }
}
