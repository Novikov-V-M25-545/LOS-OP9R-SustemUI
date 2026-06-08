package com.android.wm.shell.pip.phone;

import android.content.res.Resources;
import android.graphics.Rect;
import android.provider.DeviceConfig;
import com.android.wm.shell.R;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTouchHandler$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipTouchHandler f$0;

    public /* synthetic */ PipTouchHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        int i2 = 0;
        PipTouchHandler pipTouchHandler = this.f$0;
        switch (i) {
            case 0:
                PipBoundsState pipBoundsState = pipTouchHandler.mPipBoundsState;
                if (!pipBoundsState.isStashed()) {
                    PhonePipMenuController phonePipMenuController = pipTouchHandler.mMenuController;
                    Rect bounds = pipBoundsState.getBounds();
                    boolean zWillResizeMenu = pipTouchHandler.willResizeMenu();
                    if (zWillResizeMenu && phonePipMenuController.isMenuVisible()) {
                        PipMenuView pipMenuView = phonePipMenuController.mPipMenuView;
                        pipMenuView.mMenuContainer.setAlpha(0.0f);
                        pipMenuView.mSettingsButton.setAlpha(0.0f);
                        pipMenuView.mDismissButton.setAlpha(0.0f);
                    }
                    phonePipMenuController.showMenuInternal$1(1, bounds, true, zWillResizeMenu, zWillResizeMenu);
                } else {
                    pipTouchHandler.animateToUnStashedState();
                    pipTouchHandler.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_STASH_UNSTASHED);
                    pipBoundsState.setStashed(0);
                }
                break;
            case 1:
                pipTouchHandler.updateMovementBounds();
                break;
            case 2:
                pipTouchHandler.animateToUnStashedState();
                break;
            default:
                pipTouchHandler.mEnableResize = pipTouchHandler.mContext.getResources().getBoolean(R.bool.config_pipEnableResizeForMenu);
                Resources resources = pipTouchHandler.mContext.getResources();
                pipTouchHandler.mBottomOffsetBufferPx = resources.getDimensionPixelSize(R.dimen.pip_bottom_offset_buffer);
                pipTouchHandler.mImeOffset = resources.getDimensionPixelSize(R.dimen.pip_ime_offset);
                PipDismissTargetHandler pipDismissTargetHandler = pipTouchHandler.mPipDismissTargetHandler;
                pipDismissTargetHandler.updateMagneticTargetSize();
                PipMotionHelper pipMotionHelper = pipTouchHandler.mMotionHelper;
                pipMotionHelper.mTemporaryBoundsPhysicsAnimator = PhysicsAnimator.Companion.getInstance(pipMotionHelper.mPipBoundsState.mMotionBoundsState.mBoundsInMotion);
                PipResizeGestureHandler pipResizeGestureHandler = pipTouchHandler.mPipResizeGestureHandler;
                pipResizeGestureHandler.mContext.getDisplay().getRealSize(pipResizeGestureHandler.mMaxSize);
                pipResizeGestureHandler.reloadResources();
                pipResizeGestureHandler.mEnablePinchResize = pipResizeGestureHandler.mContext.getResources().getBoolean(R.bool.config_pipEnablePinchResize);
                pipDismissTargetHandler.init();
                pipTouchHandler.mEnableStash = DeviceConfig.getBoolean("systemui", "pip_stashing", true);
                ShellExecutor shellExecutor = pipTouchHandler.mMainExecutor;
                PipTouchHandler$$ExternalSyntheticLambda8 pipTouchHandler$$ExternalSyntheticLambda8 = new PipTouchHandler$$ExternalSyntheticLambda8(i2);
                pipTouchHandler$$ExternalSyntheticLambda8.f$0 = pipTouchHandler;
                VarHandle.storeStoreFence();
                DeviceConfig.addOnPropertiesChangedListener("systemui", shellExecutor, pipTouchHandler$$ExternalSyntheticLambda8);
                pipTouchHandler.mStashVelocityThreshold = DeviceConfig.getFloat("systemui", "pip_velocity_threshold", 18000.0f);
                PipTouchHandler$$ExternalSyntheticLambda8 pipTouchHandler$$ExternalSyntheticLambda82 = new PipTouchHandler$$ExternalSyntheticLambda8(1);
                pipTouchHandler$$ExternalSyntheticLambda82.f$0 = pipTouchHandler;
                VarHandle.storeStoreFence();
                DeviceConfig.addOnPropertiesChangedListener("systemui", shellExecutor, pipTouchHandler$$ExternalSyntheticLambda82);
                break;
        }
    }
}
