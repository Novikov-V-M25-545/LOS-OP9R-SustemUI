package com.android.wm.shell.pip2.phone.transition;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.DisplayAreaInfo;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipExpandAnimator;
import com.android.wm.shell.pip2.phone.PipInteractionHandler;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipExpandHandler implements Transitions.TransitionHandler {
    public Context mContext;
    IBinder mExitViaExpandTransition;
    public Transitions.TransitionFinishCallback mFinishCallback;
    public PipBoundsAlgorithm mPipBoundsAlgorithm;
    public PipBoundsState mPipBoundsState;
    public PipDesktopState mPipDesktopState;
    public PipDisplayLayoutState mPipDisplayLayoutState;
    public PipExpandAnimatorSupplier mPipExpandAnimatorSupplier;
    public PipInteractionHandler mPipInteractionHandler;
    public PipScheduler mPipScheduler;
    public PipTransitionState mPipTransitionState;
    public Optional mSplitScreenControllerOptional;
    public PipSurfaceTransactionHelper mSurfaceTransactionHelper;
    public PipExpandAnimator mTransitionAnimator;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface PipExpandAnimatorSupplier {
        PipExpandAnimator get(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect, Rect rect2, Rect rect3, Rect rect4, int i, Boolean bool);
    }

    public final void finishTransition$2() {
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        if (pipTransitionState.mState != 8 && ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
            ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3464151303435924430L, 0, String.valueOf(pipTransitionState));
        }
        pipTransitionState.setState(9, null);
        Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCallback;
        if (transitionFinishCallback != null) {
            this.mFinishCallback = null;
            transitionFinishCallback.onTransitionFinished(null);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        ComponentName componentName;
        int i;
        ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
        if (triggerTask == null) {
            return null;
        }
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        if (pipTransitionState.mPipTaskInfo != null && DesktopExperienceFlags.ENABLE_CROSS_DISPLAYS_PIP_TASK_LAUNCH.isTrue() && TransitionUtil.isOpeningType(transitionRequestInfo.getType())) {
            TaskInfo taskInfo = pipTransitionState.mPipTaskInfo;
            if (taskInfo.taskId == triggerTask.taskId && (componentName = taskInfo.topActivity) != null && componentName.equals(triggerTask.topActivity) && (i = triggerTask.displayId) != this.mPipDisplayLayoutState.mDisplayId) {
                this.mExitViaExpandTransition = iBinder;
                PipScheduler pipScheduler = this.mPipScheduler;
                WindowContainerToken pipTaskToken = pipScheduler.mPipTransitionState.getPipTaskToken();
                WindowContainerTransaction exitPipViaExpandTransaction = pipScheduler.getExitPipViaExpandTransaction();
                DisplayAreaInfo displayAreaInfo = pipScheduler.mPipDesktopState.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i);
                if (pipTaskToken != null && exitPipViaExpandTransaction != null && displayAreaInfo != null) {
                    exitPipViaExpandTransaction.reparent(pipTaskToken, displayAreaInfo.token, true);
                    exitPipViaExpandTransaction.setDensityDpi(pipTaskToken, 0);
                    return exitPipViaExpandTransaction;
                }
            }
        }
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void mergeAnimation() {
        PipExpandAnimator pipExpandAnimator = this.mTransitionAnimator;
        if (pipExpandAnimator == null || !pipExpandAnimator.isRunning()) {
            return;
        }
        this.mTransitionAnimator.end();
        this.mTransitionAnimator = null;
    }

    public final void saveReentryState$1() {
        PipBoundsAlgorithm pipBoundsAlgorithm = this.mPipBoundsAlgorithm;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        pipBoundsState.saveReentryState(pipBoundsAlgorithm.getSnapFraction(pipBoundsState.getBounds()));
    }

    public void setPipExpandAnimatorSupplier(PipExpandAnimatorSupplier pipExpandAnimatorSupplier) {
        this.mPipExpandAnimatorSupplier = pipExpandAnimatorSupplier;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo.Change change;
        int type = transitionInfo.getType();
        if (type == 1001) {
            return startExpandAnimation(transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (type != 1002) {
            if (iBinder != this.mExitViaExpandTransition) {
                return false;
            }
            this.mExitViaExpandTransition = null;
            return startExpandAnimation(transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        WindowContainerToken pipTaskToken = pipTransitionState.getPipTaskToken();
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                change = null;
                break;
            }
            change = (TransitionInfo.Change) it.next();
            if (change.getTaskInfo() == null && change.getLastParent() != null && change.getLastParent().equals(pipTaskToken)) {
                break;
            }
        }
        if (change == null || change.getLeash() == null) {
            return false;
        }
        pipTransitionState.setState(8, null);
        this.mFinishCallback = transitionFinishCallback;
        TransitionInfo.Change changeByToken = PipTransitionUtils.getChangeByToken(transitionInfo, change.getParent());
        TransitionInfo.Change change2 = change;
        Rect startAbsBounds = change2.getStartAbsBounds();
        Rect endAbsBounds = change2.getEndAbsBounds();
        if (changeByToken != null) {
            startAbsBounds.offset(-changeByToken.getStartAbsBounds().left, -changeByToken.getStartAbsBounds().top);
            endAbsBounds.offset(-changeByToken.getEndAbsBounds().left, -changeByToken.getEndAbsBounds().top);
        }
        SurfaceControl leash = change2.getLeash();
        PipExpandAnimator pipExpandAnimator = this.mPipExpandAnimatorSupplier.get(this.mContext, this.mSurfaceTransactionHelper, leash, transaction, transaction2, endAbsBounds, startAbsBounds, endAbsBounds, null, 0, Boolean.valueOf(this.mPipDesktopState.isPipInDesktopMode()));
        Optional optional = this.mSplitScreenControllerOptional;
        PipExpandHandler$$ExternalSyntheticLambda1 pipExpandHandler$$ExternalSyntheticLambda1 = new PipExpandHandler$$ExternalSyntheticLambda1();
        pipExpandHandler$$ExternalSyntheticLambda1.f$0 = transaction2;
        VarHandle.storeStoreFence();
        optional.ifPresent(pipExpandHandler$$ExternalSyntheticLambda1);
        PipExpandHandler$$ExternalSyntheticLambda2 pipExpandHandler$$ExternalSyntheticLambda2 = new PipExpandHandler$$ExternalSyntheticLambda2();
        pipExpandHandler$$ExternalSyntheticLambda2.f$0 = this;
        pipExpandHandler$$ExternalSyntheticLambda2.f$1 = leash;
        VarHandle.storeStoreFence();
        pipExpandAnimator.mAnimationStartCallback = pipExpandHandler$$ExternalSyntheticLambda2;
        PipExpandHandler$$ExternalSyntheticLambda3 pipExpandHandler$$ExternalSyntheticLambda3 = new PipExpandHandler$$ExternalSyntheticLambda3();
        pipExpandHandler$$ExternalSyntheticLambda3.f$0 = this;
        pipExpandHandler$$ExternalSyntheticLambda3.f$1 = changeByToken;
        pipExpandHandler$$ExternalSyntheticLambda3.f$2 = transaction2;
        pipExpandHandler$$ExternalSyntheticLambda3.f$3 = leash;
        VarHandle.storeStoreFence();
        pipExpandAnimator.mAnimationEndCallback = pipExpandHandler$$ExternalSyntheticLambda3;
        this.mTransitionAnimator = pipExpandAnimator;
        pipExpandAnimator.start();
        saveReentryState$1();
        return true;
    }

    public final boolean startExpandAnimation(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        PipDisplayLayoutState pipDisplayLayoutState = this.mPipDisplayLayoutState;
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        WindowContainerToken pipTaskToken = pipTransitionState.getPipTaskToken();
        TransitionInfo.Change changeByToken = PipTransitionUtils.getChangeByToken(transitionInfo, pipTaskToken);
        if (changeByToken == null) {
            Iterator it = transitionInfo.getChanges().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TransitionInfo.Change change = (TransitionInfo.Change) it.next();
                if (change.getTaskInfo() == null && change.getLastParent() != null && change.getLastParent().equals(pipTaskToken)) {
                    changeByToken = change;
                    break;
                }
            }
            if (changeByToken == null) {
                return false;
            }
        }
        TransitionInfo.Change change2 = changeByToken;
        pipTransitionState.setState(8, null);
        this.mFinishCallback = transitionFinishCallback;
        TransitionInfo.Change changeByToken2 = change2.getTaskInfo() == null ? PipTransitionUtils.getChangeByToken(transitionInfo, change2.getParent()) : null;
        if (changeByToken2 != null) {
            transaction.setLayer(changeByToken2.getLeash(), 2147483646);
        }
        Rect startAbsBounds = change2.getStartAbsBounds();
        Rect endAbsBounds = change2.getEndAbsBounds();
        int i = -PipTransitionUtils.getFixedRotationDelta(transitionInfo, change2, pipDisplayLayoutState);
        if (changeByToken2 != null && changeByToken2.getTaskInfo() != null) {
            Rect rect = changeByToken2.getTaskInfo().appCompatTaskInfo != null ? changeByToken2.getTaskInfo().appCompatTaskInfo.topActivityLetterboxBounds : null;
            if (rect != null && !rect.isEmpty()) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2529549012998079883L, 0, String.valueOf(endAbsBounds), String.valueOf(rect));
                }
                if (i == 0) {
                    endAbsBounds.set(rect);
                } else {
                    int iWidth = rect.width();
                    int iHeight = rect.height();
                    int i2 = rect.left;
                    int i3 = rect.top;
                    if (i == 1) {
                        int iWidth2 = (pipDisplayLayoutState.getDisplayBounds().width() - i3) - iHeight;
                        i3 = i2;
                        i2 = iWidth2;
                    } else if (i == 3) {
                        int iHeight2 = (pipDisplayLayoutState.getDisplayBounds().height() - i2) - iWidth;
                        i2 = i3;
                        i3 = iHeight2;
                    }
                    endAbsBounds.set(i2, i3, iHeight + i2, iWidth + i3);
                }
            }
        }
        if (change2.hasFlags(512)) {
            startAbsBounds.offset(-endAbsBounds.left, -endAbsBounds.top);
            endAbsBounds.offsetTo(0, 0);
        }
        SurfaceControl leash = PipTransitionUtils.getLeash(change2);
        Rect validSourceHintRect = PipBoundsAlgorithm.getValidSourceHintRect(change2.getTaskInfo() != null ? PipTransitionUtils.getPipParams(change2) : (changeByToken2 == null || changeByToken2.getTaskInfo() == null) ? null : PipTransitionUtils.getPipParams(changeByToken2), endAbsBounds, startAbsBounds);
        if (i != 0) {
            Rect endAbsBounds2 = change2.getEndAbsBounds();
            int iWidth3 = endAbsBounds2.width();
            int iHeight3 = endAbsBounds2.height();
            int i4 = endAbsBounds2.left;
            int i5 = endAbsBounds2.top;
            if (i == 1) {
                i4 = -(i4 + iWidth3);
            } else {
                i5 = -(i5 + iHeight3);
            }
            endAbsBounds2.set(i5, i4, iHeight3 + i5, iWidth3 + i4);
        }
        TransitionInfo.Change change3 = changeByToken2;
        PipExpandAnimator pipExpandAnimator = this.mPipExpandAnimatorSupplier.get(this.mContext, this.mSurfaceTransactionHelper, leash, transaction, transaction2, endAbsBounds, startAbsBounds, endAbsBounds, validSourceHintRect, i, Boolean.valueOf(this.mPipDesktopState.isPipInDesktopMode()));
        PipExpandHandler$$ExternalSyntheticLambda4 pipExpandHandler$$ExternalSyntheticLambda4 = new PipExpandHandler$$ExternalSyntheticLambda4(0);
        pipExpandHandler$$ExternalSyntheticLambda4.f$0 = this;
        pipExpandHandler$$ExternalSyntheticLambda4.f$1 = leash;
        pipExpandHandler$$ExternalSyntheticLambda4.f$2 = change3;
        pipExpandHandler$$ExternalSyntheticLambda4.f$3 = transitionInfo;
        pipExpandHandler$$ExternalSyntheticLambda4.f$4 = transaction;
        VarHandle.storeStoreFence();
        pipExpandAnimator.mAnimationStartCallback = pipExpandHandler$$ExternalSyntheticLambda4;
        PipExpandHandler$$ExternalSyntheticLambda4 pipExpandHandler$$ExternalSyntheticLambda42 = new PipExpandHandler$$ExternalSyntheticLambda4(1);
        pipExpandHandler$$ExternalSyntheticLambda42.f$0 = this;
        pipExpandHandler$$ExternalSyntheticLambda42.f$2 = change2;
        pipExpandHandler$$ExternalSyntheticLambda42.f$4 = transaction2;
        pipExpandHandler$$ExternalSyntheticLambda42.f$1 = leash;
        pipExpandHandler$$ExternalSyntheticLambda42.f$3 = change3;
        VarHandle.storeStoreFence();
        pipExpandAnimator.mAnimationEndCallback = pipExpandHandler$$ExternalSyntheticLambda42;
        this.mTransitionAnimator = pipExpandAnimator;
        pipExpandAnimator.start();
        saveReentryState$1();
        return true;
    }
}
