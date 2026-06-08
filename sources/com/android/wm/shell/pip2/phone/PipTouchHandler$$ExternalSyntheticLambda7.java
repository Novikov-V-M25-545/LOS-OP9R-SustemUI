package com.android.wm.shell.pip2.phone;

import android.graphics.Rect;
import android.os.Binder;
import android.provider.DeviceConfig;
import android.view.IWindowManager;
import android.view.WindowManagerGlobal;
import com.android.wm.shell.R;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.sysui.ShellCommandHandler;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTouchHandler$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipTouchHandler f$0;

    public /* synthetic */ PipTouchHandler$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        int i2 = 1;
        int i3 = 0;
        PipTouchHandler pipTouchHandler = this.f$0;
        switch (i) {
            case 0:
                pipTouchHandler.mEnableResize = pipTouchHandler.mContext.getResources().getBoolean(R.bool.config_pipEnableResizeForMenu);
                pipTouchHandler.reloadResources$4();
                ShellCommandHandler shellCommandHandler = pipTouchHandler.mShellCommandHandler;
                PipTouchHandler$$ExternalSyntheticLambda8 pipTouchHandler$$ExternalSyntheticLambda8 = new PipTouchHandler$$ExternalSyntheticLambda8();
                pipTouchHandler$$ExternalSyntheticLambda8.f$0 = pipTouchHandler;
                VarHandle.storeStoreFence();
                shellCommandHandler.addDumpCallback(pipTouchHandler$$ExternalSyntheticLambda8, pipTouchHandler);
                PipMotionHelper pipMotionHelper = pipTouchHandler.mMotionHelper;
                pipMotionHelper.mTemporaryBoundsPhysicsAnimator = PhysicsAnimator.Companion.getInstance(pipMotionHelper.mPipBoundsState.mMotionBoundsState.mBoundsInMotion);
                PipResizeGestureHandler pipResizeGestureHandler = pipTouchHandler.mPipResizeGestureHandler;
                pipResizeGestureHandler.reloadResources$3();
                pipResizeGestureHandler.mEnablePinchResize = pipResizeGestureHandler.mContext.getResources().getBoolean(R.bool.config_pipEnablePinchResize);
                pipTouchHandler.mPipDismissTargetHandler.init();
                IWindowManager windowManagerService = WindowManagerGlobal.getWindowManagerService();
                PipDisplayLayoutState pipDisplayLayoutState = pipTouchHandler.mPipDisplayLayoutState;
                ShellExecutor shellExecutor = pipTouchHandler.mMainExecutor;
                PipInputConsumer pipInputConsumer = new PipInputConsumer();
                pipInputConsumer.mWindowManager = windowManagerService;
                pipInputConsumer.mToken = new Binder();
                pipInputConsumer.mName = "pip_input_consumer";
                pipInputConsumer.mPipDisplayLayoutState = pipDisplayLayoutState;
                pipInputConsumer.mMainExecutor = shellExecutor;
                VarHandle.storeStoreFence();
                pipTouchHandler.mPipInputConsumer = pipInputConsumer;
                PipTouchHandler$$ExternalSyntheticLambda9 pipTouchHandler$$ExternalSyntheticLambda9 = new PipTouchHandler$$ExternalSyntheticLambda9();
                pipTouchHandler$$ExternalSyntheticLambda9.f$0 = pipTouchHandler;
                VarHandle.storeStoreFence();
                pipInputConsumer.mListener = pipTouchHandler$$ExternalSyntheticLambda9;
                PipTouchHandler$$ExternalSyntheticLambda9 pipTouchHandler$$ExternalSyntheticLambda92 = new PipTouchHandler$$ExternalSyntheticLambda9();
                pipTouchHandler$$ExternalSyntheticLambda92.f$0 = pipTouchHandler;
                VarHandle.storeStoreFence();
                pipInputConsumer.mRegistrationListener = pipTouchHandler$$ExternalSyntheticLambda92;
                PipInputConsumer$$ExternalSyntheticLambda1 pipInputConsumer$$ExternalSyntheticLambda1 = new PipInputConsumer$$ExternalSyntheticLambda1(i3);
                pipInputConsumer$$ExternalSyntheticLambda1.f$0 = pipInputConsumer;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(pipInputConsumer$$ExternalSyntheticLambda1);
                pipTouchHandler.mEnableStash = DeviceConfig.getBoolean("systemui", "pip_stashing", true);
                PipTouchHandler$$ExternalSyntheticLambda11 pipTouchHandler$$ExternalSyntheticLambda11 = new PipTouchHandler$$ExternalSyntheticLambda11(i3);
                pipTouchHandler$$ExternalSyntheticLambda11.f$0 = pipTouchHandler;
                VarHandle.storeStoreFence();
                DeviceConfig.addOnPropertiesChangedListener("systemui", shellExecutor, pipTouchHandler$$ExternalSyntheticLambda11);
                pipTouchHandler.mStashVelocityThreshold = DeviceConfig.getFloat("systemui", "pip_velocity_threshold", 18000.0f);
                PipTouchHandler$$ExternalSyntheticLambda11 pipTouchHandler$$ExternalSyntheticLambda112 = new PipTouchHandler$$ExternalSyntheticLambda11(i2);
                pipTouchHandler$$ExternalSyntheticLambda112.f$0 = pipTouchHandler;
                VarHandle.storeStoreFence();
                DeviceConfig.addOnPropertiesChangedListener("systemui", shellExecutor, pipTouchHandler$$ExternalSyntheticLambda112);
                break;
            case 1:
                pipTouchHandler.updateMovementBounds();
                break;
            case 2:
                PhonePipMenuController phonePipMenuController = pipTouchHandler.mMenuController;
                Rect bounds = pipTouchHandler.mPipBoundsState.getBounds();
                boolean zWillResizeMenu = pipTouchHandler.willResizeMenu();
                if (zWillResizeMenu && phonePipMenuController.isMenuVisible()) {
                    PipMenuView pipMenuView = phonePipMenuController.mPipMenuView;
                    pipMenuView.mMenuContainer.setAlpha(0.0f);
                    pipMenuView.mSettingsButton.setAlpha(0.0f);
                    pipMenuView.mDismissButton.setAlpha(0.0f);
                }
                phonePipMenuController.showMenuInternal(1, bounds, true, zWillResizeMenu, zWillResizeMenu);
                break;
            default:
                PipBoundsState pipBoundsState = pipTouchHandler.mPipBoundsState;
                if (!pipTouchHandler.mIsImeShowing || pipTouchHandler.mImeHeight <= pipTouchHandler.mShelfHeight) {
                    if (!pipBoundsState.mHasUserMovedPip && !pipBoundsState.mHasUserResizedPip) {
                        i2 = 0;
                    }
                    int i4 = pipTouchHandler.mPipBoundsAlgorithm.getEntryDestinationBounds().top - pipBoundsState.getBounds().top;
                    if (!pipTouchHandler.mIsImeShowing && i2 == 0 && i4 != 0) {
                        pipTouchHandler.mMotionHelper.animateToOffset(i4, pipBoundsState.getBounds());
                        break;
                    }
                }
                break;
        }
    }
}
