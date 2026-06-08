package com.android.wm.shell.pip2.phone;

import android.app.ActivityManager;
import android.app.PictureInPictureParams;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.SurfaceControl;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.internal.util.Preconditions;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipResizeAnimator;
import com.android.wm.shell.pip2.phone.PhonePipMenuController;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.StringJoiner;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipTaskListener implements ShellTaskOrganizer.TaskListener, PipTransitionState.PipTransitionStateChangedListener {
    static final String ANIMATING_ASPECT_RATIO_CHANGE = "animating_aspect_ratio_change";
    public Context mContext;
    public PictureInPictureParams mPictureInPictureParams;
    public PipBoundsAlgorithm mPipBoundsAlgorithm;
    public PipBoundsState mPipBoundsState;
    public List mPipParamsChangedListeners;
    public PipResizeAnimatorSupplier mPipResizeAnimatorSupplier;
    public PipScheduler mPipScheduler;
    public PipTransitionState mPipTransitionState;
    public PipSurfaceTransactionHelper mSurfaceTransactionHelper;
    public boolean mWaitingForAspectRatioChange;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface PipResizeAnimatorSupplier {
        PipResizeAnimator get(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect, Rect rect2, Rect rect3, int i);
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public final void onPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        int i3 = 1;
        if (i2 == 5) {
            boolean z = bundle.getBoolean(ANIMATING_ASPECT_RATIO_CHANGE);
            this.mWaitingForAspectRatioChange = z;
            if (z) {
                this.mPipScheduler.scheduleAnimateResizePip(this.mPipBoundsAlgorithm.transformBoundsToAspectRatioIfValid(pipBoundsState.getBounds(), pipBoundsState.mAspectRatio, true, false), false, 250);
                return;
            }
            return;
        }
        if (i2 != 6) {
            return;
        }
        SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) bundle.getParcelable("pip_start_tx", SurfaceControl.Transaction.class);
        SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) bundle.getParcelable("pip_finish_tx", SurfaceControl.Transaction.class);
        Rect rect = (Rect) bundle.getParcelable("pip_dest_bounds", Rect.class);
        int i4 = bundle.getInt("animating_bounds_change_duration", 0);
        Preconditions.checkNotNull(pipTransitionState.mPinnedTaskLeash, "Leash is null for bounds transition.");
        if (this.mWaitingForAspectRatioChange) {
            this.mWaitingForAspectRatioChange = false;
            PipResizeAnimator pipResizeAnimator = this.mPipResizeAnimatorSupplier.get(this.mContext, this.mSurfaceTransactionHelper, pipTransitionState.mPinnedTaskLeash, transaction, transaction2, rect, pipBoundsState.getBounds(), rect, i4);
            PipTaskListener$$ExternalSyntheticLambda1 pipTaskListener$$ExternalSyntheticLambda1 = new PipTaskListener$$ExternalSyntheticLambda1(i3);
            pipTaskListener$$ExternalSyntheticLambda1.f$0 = this;
            pipTaskListener$$ExternalSyntheticLambda1.f$1 = rect;
            VarHandle.storeStoreFence();
            pipResizeAnimator.mAnimationEndCallback = pipTaskListener$$ExternalSyntheticLambda1;
            pipResizeAnimator.start();
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public final void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        PictureInPictureParams pictureInPictureParams = runningTaskInfo.pictureInPictureParams;
        if (this.mPictureInPictureParams.equals(pictureInPictureParams)) {
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8967888972749681434L, 0, String.valueOf(runningTaskInfo.topActivity), String.valueOf(pipTransitionState), String.valueOf(this.mPictureInPictureParams), String.valueOf(pictureInPictureParams));
        }
        setPictureInPictureParams(pictureInPictureParams);
        float aspectRatioFloat = this.mPictureInPictureParams.getAspectRatioFloat();
        if (this.mPictureInPictureParams.hasSetAspectRatio() && this.mPipBoundsAlgorithm.isValidPictureInPictureAspectRatio(aspectRatioFloat) && Math.abs(aspectRatioFloat - this.mPipBoundsState.mAspectRatio) > 0.05f) {
            PipTaskListener$$ExternalSyntheticLambda0 pipTaskListener$$ExternalSyntheticLambda0 = new PipTaskListener$$ExternalSyntheticLambda0();
            pipTaskListener$$ExternalSyntheticLambda0.f$0 = this;
            pipTaskListener$$ExternalSyntheticLambda0.f$1 = aspectRatioFloat;
            VarHandle.storeStoreFence();
            pipTransitionState.setOnIdlePipTransitionStateRunnable(pipTaskListener$$ExternalSyntheticLambda0);
        }
    }

    public final void setPictureInPictureParams(PictureInPictureParams pictureInPictureParams) {
        if (this.mPictureInPictureParams.equals(pictureInPictureParams)) {
            return;
        }
        if (pictureInPictureParams != null && (PipUtils.remoteActionsChanged(pictureInPictureParams.getActions(), this.mPictureInPictureParams.getActions()) || !PipUtils.remoteActionsMatch(pictureInPictureParams.getCloseAction(), this.mPictureInPictureParams.getCloseAction()))) {
            for (PhonePipMenuController.AnonymousClass2 anonymousClass2 : this.mPipParamsChangedListeners) {
                List<RemoteAction> actions = pictureInPictureParams.getActions();
                RemoteAction closeAction = pictureInPictureParams.getCloseAction();
                PhonePipMenuController phonePipMenuController = anonymousClass2.this$0;
                phonePipMenuController.mAppActions = actions;
                phonePipMenuController.mCloseAction = closeAction;
                phonePipMenuController.updateMenuActions();
            }
        }
        if (pictureInPictureParams == null) {
            pictureInPictureParams = new PictureInPictureParams.Builder().build();
        }
        this.mPictureInPictureParams = pictureInPictureParams;
        StringJoiner stringJoiner = new StringJoiner("|", "[", "]");
        if (pictureInPictureParams.hasSetActions()) {
            List<RemoteAction> actions2 = pictureInPictureParams.getActions();
            PipTaskListener$$ExternalSyntheticLambda5 pipTaskListener$$ExternalSyntheticLambda5 = new PipTaskListener$$ExternalSyntheticLambda5();
            pipTaskListener$$ExternalSyntheticLambda5.f$0 = stringJoiner;
            VarHandle.storeStoreFence();
            actions2.forEach(pipTaskListener$$ExternalSyntheticLambda5);
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2247363879092567951L, 0, String.valueOf(stringJoiner.toString()));
        }
    }

    public void setPipResizeAnimatorSupplier(PipResizeAnimatorSupplier pipResizeAnimatorSupplier) {
        this.mPipResizeAnimatorSupplier = pipResizeAnimatorSupplier;
    }
}
