package com.android.wm.shell.pip2.phone.transition;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipResizeAnimator;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ContentPipHandler implements Transitions.TransitionHandler {
    public Context mContext;
    public int mEnterAnimationDuration;
    public Transitions.TransitionFinishCallback mFinishCallback;
    public PipResizeAnimatorSupplier mPipResizeAnimatorSupplier;
    public PipSurfaceTransactionHelper mPipSurfaceTransactionHelper;
    public PipTransitionState mPipTransitionState;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface PipResizeAnimatorSupplier {
        PipResizeAnimator get(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect, Rect rect2, Rect rect3, int i);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    public void setPipResizeAnimatorSupplier(PipResizeAnimatorSupplier pipResizeAnimatorSupplier) {
        this.mPipResizeAnimatorSupplier = pipResizeAnimatorSupplier;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        ActivityManager.RunningTaskInfo taskInfo;
        TransitionInfo.Change pipChange;
        TransitionInfo.Change pipChange2 = PipTransitionUtils.getPipChange(transitionInfo);
        if (pipChange2 == null || pipChange2.getTaskInfo() == null || (taskInfo = pipChange2.getTaskInfo()) == null || ((TaskInfo) taskInfo).launchIntoPipHostTaskId == -1 || !TransitionUtil.isOpeningMode(pipChange2.getMode()) || (pipChange = PipTransitionUtils.getPipChange(transitionInfo)) == null || pipChange.getTaskInfo() == null) {
            return false;
        }
        this.mFinishCallback = transitionFinishCallback;
        Rect startAbsBounds = pipChange.getStartAbsBounds();
        Rect endAbsBounds = pipChange.getEndAbsBounds();
        Rect validSourceHintRect = PipBoundsAlgorithm.getValidSourceHintRect(pipChange.getTaskInfo().getPictureInPictureParams(), pipChange.getStartAbsBounds(), pipChange.getEndAbsBounds());
        if (validSourceHintRect != null) {
            startAbsBounds.set(validSourceHintRect);
            transaction.setWindowCrop(pipChange.getLeash(), endAbsBounds.width(), endAbsBounds.height());
            transaction2.setWindowCrop(pipChange.getLeash(), endAbsBounds.width(), endAbsBounds.height());
        }
        PipResizeAnimator pipResizeAnimator = this.mPipResizeAnimatorSupplier.get(this.mContext, this.mPipSurfaceTransactionHelper, pipChange.getLeash(), transaction, transaction2, endAbsBounds, startAbsBounds, endAbsBounds, this.mEnterAnimationDuration);
        ContentPipHandler$$ExternalSyntheticLambda1 contentPipHandler$$ExternalSyntheticLambda1 = new ContentPipHandler$$ExternalSyntheticLambda1();
        contentPipHandler$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        pipResizeAnimator.mAnimationEndCallback = contentPipHandler$$ExternalSyntheticLambda1;
        pipResizeAnimator.start();
        return true;
    }
}
