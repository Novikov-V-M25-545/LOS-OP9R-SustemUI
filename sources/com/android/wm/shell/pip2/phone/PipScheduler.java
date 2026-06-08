package com.android.wm.shell.pip2.phone;

import android.app.PictureInPictureParams;
import android.app.TaskInfo;
import android.app.WindowConfiguration;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemProperties;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.ScreenshotUtils;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipAlphaAnimator;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipScheduler implements PipTransitionState.PipTransitionStateChangedListener {
    public static final int EXTRA_CONTENT_OVERLAY_FADE_OUT_DELAY_MS = SystemProperties.getInt("persist.wm.debug.extra_content_overlay_fade_out_delay_ms", 400);
    public Context mContext;
    public Optional mDesktopPipTransitionController;
    public int mLastFocusedDisplayId;
    public ShellExecutor mMainExecutor;
    public PipAlphaAnimator mOverlayFadeoutAnimator;
    public PipAlphaAnimatorSupplier mPipAlphaAnimatorSupplier;
    public PipBoundsState mPipBoundsState;
    public PipDesktopState mPipDesktopState;
    public PipDisplayLayoutState mPipDisplayLayoutState;
    public PipTaskListener$$ExternalSyntheticLambda3 mPipParamsSupplier;
    public PipSurfaceTransactionHelper mPipSurfaceTransactionHelper;
    public PipTransition mPipTransitionController;
    public PipTransitionState mPipTransitionState;
    public Optional mSplitScreenControllerOptional;
    public PipSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
    public PipTouchHandler$$ExternalSyntheticLambda7 mUpdateMovementBoundsRunnable;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface PipAlphaAnimatorSupplier {
        PipAlphaAnimator get(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl);
    }

    public final WindowContainerTransaction getExitPipViaExpandTransaction() {
        DisplayAreaInfo displayAreaInfo;
        Configuration configuration;
        WindowConfiguration windowConfiguration;
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        WindowContainerToken pipTaskToken = pipTransitionState.getPipTaskToken();
        if (pipTaskToken == null) {
            return null;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(pipTaskToken, (Rect) null);
        PipDesktopState pipDesktopState = this.mPipDesktopState;
        boolean zIsPipInDesktopMode = pipDesktopState.isPipInDesktopMode();
        int i = 0;
        windowContainerTransaction.setWindowingMode(pipTaskToken, (pipDesktopState.recentsTransitionState < 3 || !zIsPipInDesktopMode) ? (!zIsPipInDesktopMode || !((displayAreaInfo = pipDesktopState.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(pipDesktopState.pipDisplayLayoutState.mDisplayId)) == null || (configuration = displayAreaInfo.configuration) == null || (windowConfiguration = configuration.windowConfiguration) == null || windowConfiguration.getWindowingMode() != 5) || DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) ? 0 : 5 : 1);
        windowContainerTransaction.setDensityDpi(pipTaskToken, 0);
        TaskInfo taskInfo = pipTransitionState.mPipTaskInfo;
        Optional optional = this.mDesktopPipTransitionController;
        PipScheduler$$ExternalSyntheticLambda0 pipScheduler$$ExternalSyntheticLambda0 = new PipScheduler$$ExternalSyntheticLambda0(i);
        pipScheduler$$ExternalSyntheticLambda0.f$0 = windowContainerTransaction;
        pipScheduler$$ExternalSyntheticLambda0.f$1 = taskInfo;
        VarHandle.storeStoreFence();
        optional.ifPresent(pipScheduler$$ExternalSyntheticLambda0);
        return windowContainerTransaction;
    }

    public PipAlphaAnimator getOverlayFadeoutAnimator() {
        return this.mOverlayFadeoutAnimator;
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public final void onPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        PipAlphaAnimator pipAlphaAnimator;
        if ((i2 == 5 || i2 == 8) && (pipAlphaAnimator = this.mOverlayFadeoutAnimator) != null && pipAlphaAnimator.isStarted()) {
            this.mOverlayFadeoutAnimator.end();
            this.mOverlayFadeoutAnimator = null;
        }
    }

    public final void scheduleAnimateResizePip(Rect rect, boolean z, int i) {
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        WindowContainerToken pipTaskToken = pipTransitionState.getPipTaskToken();
        if (pipTaskToken == null || !pipTransitionState.isInPip()) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (z) {
            windowContainerTransaction.deferConfigToTransitionEnd(pipTaskToken);
        }
        windowContainerTransaction.setBounds(pipTaskToken, rect);
        this.mPipTransitionController.startPipBoundsChangeTransition(i, windowContainerTransaction);
    }

    public final void scheduleFinishPipBoundsChange(Rect rect) {
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        if (!pipBoundsState.getBounds().equals(rect)) {
            PipTaskListener$$ExternalSyntheticLambda3 pipTaskListener$$ExternalSyntheticLambda3 = this.mPipParamsSupplier;
            if (!(pipTaskListener$$ExternalSyntheticLambda3 == null ? new PictureInPictureParams.Builder().build() : pipTaskListener$$ExternalSyntheticLambda3.f$0.mPictureInPictureParams).isSeamlessResizeEnabled() && (pipBoundsState.getBounds().width() != rect.width() || pipBoundsState.getBounds().height() != rect.height())) {
                Rect rect2 = new Rect(rect);
                rect2.offsetTo(0, 0);
                SurfaceControl.Transaction transaction = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) this.mSurfaceControlTransactionFactory).getTransaction();
                SurfaceControl surfaceControl = this.mPipTransitionState.mPinnedTaskLeash;
                SurfaceControl surfaceControlTakeScreenshot = ScreenshotUtils.takeScreenshot(transaction, surfaceControl, surfaceControl, rect2, 2147483645);
                PipScheduler$$ExternalSyntheticLambda3 pipScheduler$$ExternalSyntheticLambda3 = new PipScheduler$$ExternalSyntheticLambda3(0);
                pipScheduler$$ExternalSyntheticLambda3.f$0 = this;
                pipScheduler$$ExternalSyntheticLambda3.f$1 = surfaceControlTakeScreenshot;
                VarHandle.storeStoreFence();
                startOverlayFadeoutAnimation(surfaceControlTakeScreenshot, false, pipScheduler$$ExternalSyntheticLambda3);
            }
            pipBoundsState.setBounds(rect);
            PipTouchHandler$$ExternalSyntheticLambda7 pipTouchHandler$$ExternalSyntheticLambda7 = this.mUpdateMovementBoundsRunnable;
            if (pipTouchHandler$$ExternalSyntheticLambda7 != null) {
                pipTouchHandler$$ExternalSyntheticLambda7.run();
            }
        }
        this.mPipTransitionController.finishTransition();
    }

    public final void scheduleUserResizePip(Rect rect, float f, int i) {
        PipDesktopState pipDesktopState = this.mPipDesktopState;
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        if (rect.isEmpty() || !pipTransitionState.isInPip()) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4739848556506594355L, 0, "PipScheduler", String.valueOf(rect), String.valueOf(pipTransitionState));
                return;
            }
            return;
        }
        SurfaceControl surfaceControl = pipTransitionState.mPinnedTaskLeash;
        SurfaceControl.Transaction transaction = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) this.mSurfaceControlTransactionFactory).getTransaction();
        this.mPipSurfaceTransactionHelper.setPipTransformations(surfaceControl, transaction, this.mPipBoundsState.getBounds(), rect, f);
        if (pipDesktopState.isDraggingPipAcrossDisplaysEnabled() && i != this.mLastFocusedDisplayId) {
            pipDesktopState.rootTaskDisplayAreaOrganizer.reparentToDisplayArea(i, transaction, surfaceControl);
            this.mLastFocusedDisplayId = i;
        }
        transaction.apply();
    }

    public void setOverlayFadeoutAnimator(PipAlphaAnimator pipAlphaAnimator) {
        this.mOverlayFadeoutAnimator = pipAlphaAnimator;
    }

    public void setPipAlphaAnimatorSupplier(PipAlphaAnimatorSupplier pipAlphaAnimatorSupplier) {
        this.mPipAlphaAnimatorSupplier = pipAlphaAnimatorSupplier;
    }

    public void setSurfaceControlTransactionFactory(PipSurfaceTransactionHelper.SurfaceControlTransactionFactory surfaceControlTransactionFactory) {
        this.mSurfaceControlTransactionFactory = surfaceControlTransactionFactory;
    }

    public final void startOverlayFadeoutAnimation(SurfaceControl surfaceControl, boolean z, Runnable runnable) {
        PipAlphaAnimator pipAlphaAnimator = this.mPipAlphaAnimatorSupplier.get(this.mContext, this.mPipSurfaceTransactionHelper, surfaceControl);
        this.mOverlayFadeoutAnimator = pipAlphaAnimator;
        pipAlphaAnimator.setDuration(500L);
        this.mOverlayFadeoutAnimator.setStartDelay(z ? EXTRA_CONTENT_OVERLAY_FADE_OUT_DELAY_MS : 0L);
        PipAlphaAnimator pipAlphaAnimator2 = this.mOverlayFadeoutAnimator;
        PipScheduler$$ExternalSyntheticLambda3 pipScheduler$$ExternalSyntheticLambda3 = new PipScheduler$$ExternalSyntheticLambda3(1);
        pipScheduler$$ExternalSyntheticLambda3.f$0 = this;
        pipScheduler$$ExternalSyntheticLambda3.f$1 = runnable;
        VarHandle.storeStoreFence();
        pipAlphaAnimator2.mAnimationEndCallback = pipScheduler$$ExternalSyntheticLambda3;
        pipAlphaAnimator2.start();
    }
}
