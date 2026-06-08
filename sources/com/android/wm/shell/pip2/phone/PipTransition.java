package com.android.wm.shell.pip2.phone;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.PictureInPictureParams;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Debug;
import android.os.IBinder;
import android.util.Log;
import android.util.Slog;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.util.Preconditions;
import com.android.wm.shell.common.ComponentUtils;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.pip2.phone.transition.ContentPipHandler;
import com.android.wm.shell.pip2.phone.transition.PipDisplayChangeObserver;
import com.android.wm.shell.pip2.phone.transition.PipExpandHandler;
import com.android.wm.shell.pip2.phone.transition.PipTransitionUtils;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.stream.Stream;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipTransition extends PipTransitionController implements PipTransitionState.PipTransitionStateChangedListener, PipDisplayLayoutState.DisplayIdListener {
    public int mBoundsChangeDuration;
    public IBinder mBoundsChangeTransition;
    public ContentPipHandler mContentPipHandler;
    public Context mContext;
    public Optional mDesktopPipTransitionController;
    public DisplayController mDisplayController;
    public int mEnterAnimationType;
    public IBinder mEnterTransition;
    public IBinder mExitViaExpandTransition;
    public PipExpandHandler mExpandHandler;
    public Transitions.TransitionFinishCallback mFinishCallback;
    public boolean mPendingRemoveWithFadeout;
    public PipDesktopState mPipDesktopState;
    public PipDisplayChangeObserver mPipDisplayChangeObserver;
    public PipDisplayLayoutState mPipDisplayLayoutState;
    public PipInteractionHandler mPipInteractionHandler;
    public PipScheduler mPipScheduler;
    public PipSurfaceTransactionHelper mPipSurfaceTransactionHelper;
    public PipTaskListener mPipTaskListener;
    public PipTransitionState mPipTransitionState;
    public ValueAnimator mTransitionAnimator;

    public static void prepareConfigAtEndActivity(SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, TransitionInfo.Change change, TransitionInfo.Change change2) {
        PictureInPictureParams pictureInPictureParams;
        PointF pointF = new PointF();
        PointF pointF2 = new PointF();
        Rect startAbsBounds = change2.getStartAbsBounds();
        Rect endAbsBounds = change2.getEndAbsBounds();
        Rect endAbsBounds2 = change.getEndAbsBounds();
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        Rect sourceRectHint = (taskInfo == null || (pictureInPictureParams = taskInfo.pictureInPictureParams) == null) ? null : pictureInPictureParams.getSourceRectHint();
        if (sourceRectHint == null) {
            sourceRectHint = new Rect(startAbsBounds);
            sourceRectHint.offsetTo(0, 0);
        }
        float fWidth = endAbsBounds.width() / sourceRectHint.width();
        float fHeight = endAbsBounds.height() / sourceRectHint.height();
        pointF.set(fWidth, fHeight);
        pointF2.set((endAbsBounds.left - endAbsBounds2.left) - (sourceRectHint.left * fWidth), (endAbsBounds.top - endAbsBounds2.top) - (sourceRectHint.top * fHeight));
        if (change2.getLeash() != null) {
            transaction.setCrop(change2.getLeash(), null);
            transaction.setScale(change2.getLeash(), pointF.x, pointF.y);
            transaction.setPosition(change2.getLeash(), pointF2.x, pointF2.y);
            transaction2.setCrop(change2.getLeash(), null);
            transaction2.setScale(change2.getLeash(), pointF.x, pointF.y);
            transaction2.setPosition(change2.getLeash(), pointF2.x, pointF2.y);
        }
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public final void augmentRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo, WindowContainerTransaction windowContainerTransaction) {
        if (isAutoEnterInButtonNavigation(transitionRequestInfo) || transitionRequestInfo.getType() == 10) {
            windowContainerTransaction.merge(getEnterPipTransaction(transitionRequestInfo.getPipChange()), true);
            this.mEnterTransition = iBinder;
            this.mPipTransitionState.setState(2, null);
        }
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public final void cleanUpState() {
        this.mFinishCallback = null;
        this.mPipBoundsState.setLastPipComponentName(null);
        this.mPipTransitionState.setState(8, null);
        finishTransition();
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public final void end() {
        ValueAnimator valueAnimator = this.mTransitionAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.mTransitionAnimator.end();
        this.mTransitionAnimator = null;
    }

    public final void finishTransition() {
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        int i = pipTransitionState.mState;
        int i2 = i != 3 ? i != 6 ? i != 8 ? 0 : 9 : 7 : 4;
        if (i2 == 0) {
            Log.wtf("PipTransition", "PipTransitionState resolved to an undefined state in finishTransition().\ncallers=" + Debug.getCallers(4));
        }
        pipTransitionState.setState(i2, null);
        Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCallback;
        if (transitionFinishCallback != null) {
            this.mFinishCallback = null;
            transitionFinishCallback.onTransitionFinished(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Rect getAdjustedSourceRectHint(android.window.TransitionInfo r5, android.window.TransitionInfo.Change r6, android.window.TransitionInfo.Change r7) {
        /*
            r4 = this;
            android.graphics.Rect r0 = r6.getStartAbsBounds()
            android.graphics.Rect r1 = r6.getEndAbsBounds()
            android.app.ActivityManager$RunningTaskInfo r2 = r6.getTaskInfo()
            android.app.PictureInPictureParams r2 = r2.pictureInPictureParams
            android.graphics.Rect r1 = com.android.wm.shell.common.pip.PipBoundsAlgorithm.getValidSourceHintRect(r2, r0, r1)
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            if (r1 == 0) goto L69
            if (r7 == 0) goto L69
            r3.set(r1)
            android.window.WindowContainerToken r0 = r7.getLastParent()
            if (r0 == 0) goto L2d
            android.window.WindowContainerToken r0 = r7.getLastParent()
            android.window.TransitionInfo$Change r0 = com.android.wm.shell.pip2.phone.transition.PipTransitionUtils.getChangeByToken(r5, r0)
            goto L2e
        L2d:
            r0 = 0
        L2e:
            if (r0 == 0) goto L37
            android.app.ActivityManager$RunningTaskInfo r0 = r0.getTaskInfo()
            android.graphics.Rect r0 = r0.displayCutoutInsets
            goto L3d
        L37:
            android.app.ActivityManager$RunningTaskInfo r0 = r6.getTaskInfo()
            android.graphics.Rect r0 = r0.displayCutoutInsets
        L3d:
            if (r0 == 0) goto L4f
            com.android.wm.shell.common.pip.PipDisplayLayoutState r1 = r4.mPipDisplayLayoutState
            int r5 = com.android.wm.shell.pip2.phone.transition.PipTransitionUtils.getFixedRotationDelta(r5, r6, r1)
            r6 = 1
            if (r5 != r6) goto L4f
            int r5 = r0.left
            int r6 = r0.top
            r3.offset(r5, r6)
        L4f:
            com.android.wm.shell.common.pip.PipDesktopState r4 = r4.mPipDesktopState
            boolean r4 = r4.isDesktopWindowingPipEnabled()
            if (r4 == 0) goto L68
            android.graphics.Rect r4 = r7.getStartAbsBounds()
            int r4 = r4.left
            int r4 = -r4
            android.graphics.Rect r5 = r7.getStartAbsBounds()
            int r5 = r5.top
            int r5 = -r5
            r3.offset(r4, r5)
        L68:
            return r3
        L69:
            com.android.wm.shell.common.pip.PipBoundsAlgorithm r4 = r4.mPipBoundsAlgorithm
            if (r2 == 0) goto L7b
            r4.getClass()
            boolean r5 = r2.hasSetAspectRatio()
            if (r5 == 0) goto L7b
            float r4 = r2.getAspectRatioFloat()
            goto L7d
        L7b:
            float r4 = r4.mDefaultAspectRatio
        L7d:
            android.graphics.Rect r4 = com.android.wm.shell.common.pip.PipUtils.getPseudoSourceRectHint(r0, r4)
            r3.set(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.pip2.phone.PipTransition.getAdjustedSourceRectHint(android.window.TransitionInfo, android.window.TransitionInfo$Change, android.window.TransitionInfo$Change):android.graphics.Rect");
    }

    public final WindowContainerTransaction getEnterPipTransaction(TransitionRequestInfo.PipChange pipChange) {
        int i;
        DisplayLayout displayLayout;
        PipDisplayLayoutState pipDisplayLayoutState = this.mPipDisplayLayoutState;
        ActivityManager.RunningTaskInfo taskInfo = pipChange.getTaskInfo();
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        pipTransitionState.mPipCandidateTaskInfo = taskInfo;
        PictureInPictureParams pictureInPictureParams = taskInfo.pictureInPictureParams;
        this.mPipTaskListener.setPictureInPictureParams(pictureInPictureParams);
        ComponentName componentName = taskInfo.topActivity;
        ActivityInfo activityInfo = taskInfo.topActivityInfo;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        PipBoundsAlgorithm pipBoundsAlgorithm = this.mPipBoundsAlgorithm;
        pipBoundsState.setBoundsStateForEntry(componentName, activityInfo, pictureInPictureParams, pipBoundsAlgorithm);
        if (this.mPipDesktopState.isDesktopWindowingPipEnabled() && DesktopExperienceFlags.ENABLE_CONNECTED_DISPLAYS_PIP.isTrue()) {
            Lazy lazy = PipFlags.isPip2ExperimentEnabled$delegate;
            if (PipFlags.Companion.isPip2ExperimentEnabled() && (i = taskInfo.displayId) != pipDisplayLayoutState.mDisplayId && (displayLayout = this.mDisplayController.getDisplayLayout(i)) != null) {
                pipDisplayLayoutState.setDisplayId(taskInfo.displayId);
                pipDisplayLayoutState.mDisplayLayout.set(displayLayout);
            }
        }
        if (!pipTransitionState.mInSwipePipToHomeTransition) {
            pipBoundsState.updateMinMaxSize(pipBoundsState.mAspectRatio);
        }
        Rect entryDestinationBounds = pipBoundsAlgorithm.getEntryDestinationBounds();
        pipBoundsState.setBounds(entryDestinationBounds);
        WindowContainerToken taskFragmentToken = pipChange.getTaskFragmentToken();
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.movePipActivityToPinnedRootTask(taskFragmentToken, entryDestinationBounds);
        windowContainerTransaction.deferConfigToTransitionEnd(taskFragmentToken);
        return windowContainerTransaction;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        if (pipTransitionState.mState != 2) {
            if (isAutoEnterInButtonNavigation(transitionRequestInfo) || transitionRequestInfo.getType() == 10) {
                this.mEnterTransition = iBinder;
                pipTransitionState.setState(2, null);
                WindowContainerTransaction enterPipTransaction = getEnterPipTransaction(transitionRequestInfo.getPipChange());
                Optional optional = this.mDesktopPipTransitionController;
                PipTransition$$ExternalSyntheticLambda0 pipTransition$$ExternalSyntheticLambda0 = new PipTransition$$ExternalSyntheticLambda0();
                pipTransition$$ExternalSyntheticLambda0.f$0 = enterPipTransaction;
                pipTransition$$ExternalSyntheticLambda0.f$1 = iBinder;
                pipTransition$$ExternalSyntheticLambda0.f$2 = transitionRequestInfo;
                VarHandle.storeStoreFence();
                optional.ifPresent(pipTransition$$ExternalSyntheticLambda0);
                return enterPipTransaction;
            }
            WindowContainerTransaction windowContainerTransactionHandleRequest = this.mExpandHandler.handleRequest(iBinder, transitionRequestInfo);
            if (windowContainerTransactionHandleRequest != null) {
                this.mExitViaExpandTransition = iBinder;
                return windowContainerTransactionHandleRequest;
            }
        }
        return null;
    }

    public final boolean isAutoEnterInButtonNavigation(TransitionRequestInfo transitionRequestInfo) {
        ActivityManager.RunningTaskInfo taskInfo = transitionRequestInfo.getPipChange() != null ? transitionRequestInfo.getPipChange().getTaskInfo() : null;
        return (taskInfo == null || taskInfo.pictureInPictureParams == null || this.mPipDesktopState.isPipInDesktopMode() || transitionRequestInfo.getType() != 1 || !taskInfo.pictureInPictureParams.isAutoEnterEnabled()) ? false : true;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public final boolean isEnteringPip$1(TransitionInfo.Change change, int i) {
        if (this.mPipTransitionState.mState != 2 || change.getTaskInfo() == null || change.getTaskInfo().getWindowingMode() != 2) {
            return false;
        }
        if (i == 10 || i == 1 || i == 3 || i == 6) {
            return true;
        }
        Slog.e("PipTransition", "Found new PIP in transition with mis-matched type=" + Transitions.transitTypeToString(i), new Throwable());
        return false;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public final boolean isInSwipePipToHomeTransition() {
        return this.mPipTransitionState.mInSwipePipToHomeTransition;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public final boolean isPackageActiveInPip(String str) {
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        TaskInfo taskInfo = pipTransitionState.mPipTaskInfo;
        return str != null && taskInfo != null && pipTransitionState.isInPip() && str.equals(ComponentUtils.getPackageName(taskInfo.baseIntent));
    }

    public final boolean isPipClosing(TransitionInfo transitionInfo) {
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        if (pipTransitionState.getPipTaskToken() == null) {
            return false;
        }
        TransitionInfo.Change change = transitionInfo.getChange(pipTransitionState.getPipTaskToken());
        Stream stream = transitionInfo.getChanges().stream();
        PipTransition$$ExternalSyntheticLambda3 pipTransition$$ExternalSyntheticLambda3 = new PipTransition$$ExternalSyntheticLambda3();
        pipTransition$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        TransitionInfo.Change change2 = (TransitionInfo.Change) stream.filter(pipTransition$$ExternalSyntheticLambda3).findFirst().orElse(null);
        return (change != null && change.getMode() == 2) || (change2 != null && change2.getMode() == 2);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (transitionInfo.getType() == 1001) {
            end();
        }
        this.mExpandHandler.mergeAnimation();
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public final void onDisplayIdChanged(Context context) {
        this.mContext = context;
        this.mExpandHandler.mContext = context;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public final void onInit() {
        Lazy lazy = PipFlags.isPip2ExperimentEnabled$delegate;
        if (PipFlags.Companion.isPip2ExperimentEnabled()) {
            Transitions transitions = this.mTransitions;
            transitions.addHandler(this);
            transitions.registerObserver(this.mPipDisplayChangeObserver);
        }
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public final void onPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        PipInteractionHandler pipInteractionHandler = this.mPipInteractionHandler;
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        boolean z = false;
        if (i2 != 3) {
            if (i2 == 4) {
                pipInteractionHandler.mInteractionJankMonitor.end(35);
                return;
            } else {
                if (i2 != 9) {
                    return;
                }
                pipTransitionState.mPinnedTaskLeash = null;
                pipTransitionState.mPipTaskInfo = null;
                pipTransitionState.mPipCandidateTaskInfo = null;
                this.mPendingRemoveWithFadeout = false;
                return;
            }
        }
        Preconditions.checkState(bundle != null, "No extra bundle for " + pipTransitionState);
        pipTransitionState.mPinnedTaskLeash = (SurfaceControl) bundle.getParcelable("pip_task_leash", SurfaceControl.class);
        pipTransitionState.mPipTaskInfo = (TaskInfo) bundle.getParcelable("pip_task_info", TaskInfo.class);
        if (pipTransitionState.getPipTaskToken() != null && pipTransitionState.mPinnedTaskLeash != null) {
            z = true;
        }
        Preconditions.checkState(z, "Unexpected bundle for " + pipTransitionState);
        pipInteractionHandler.begin(pipTransitionState.mPinnedTaskLeash, 2);
    }

    public final void onTransitionAborted() {
        int i;
        TaskInfo taskInfo;
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        int i2 = pipTransitionState.mState;
        if (i2 != 2) {
            i = i2 != 5 ? 0 : 7;
        } else if (pipTransitionState.getPipTaskToken() != null) {
            i = 4;
        } else {
            if (pipTransitionState.mState == 2 && (taskInfo = pipTransitionState.mPipCandidateTaskInfo) != null && taskInfo.getToken() != null) {
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                windowContainerTransaction.removeTask(pipTransitionState.mPipCandidateTaskInfo.getToken());
                this.mTransitions.startTransition(2, windowContainerTransaction, null);
            }
            i = 9;
        }
        if (i == 0) {
            Log.wtf("PipTransition", "PipTransitionState resolved to an undefined state in abortTransition().\ncallers=" + Debug.getCallers(4));
        }
        pipTransitionState.setState(i, null);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        if (z) {
            if (iBinder == this.mBoundsChangeTransition || this.mPipTransitionState.mState == 2) {
                onTransitionAborted();
            }
        }
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public final void setEnterAnimationType(int i) {
        this.mEnterAnimationType = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:147:0x03dd, code lost:
    
        if (com.android.wm.shell.pip2.phone.transition.PipTransitionUtils.getDeferConfigActivityChange(r29, r1.getContainer()) != null) goto L169;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03d5  */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v5 */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean startAnimation(android.os.IBinder r28, android.window.TransitionInfo r29, android.view.SurfaceControl.Transaction r30, android.view.SurfaceControl.Transaction r31, com.android.wm.shell.transition.Transitions.TransitionFinishCallback r32) {
        /*
            Method dump skipped, instruction units count: 1391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.pip2.phone.PipTransition.startAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):boolean");
    }

    public final void startPipBoundsChangeTransition(int i, WindowContainerTransaction windowContainerTransaction) {
        this.mBoundsChangeTransition = this.mTransitions.startTransition(1016, windowContainerTransaction, this);
        this.mBoundsChangeDuration = i;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public final boolean syncPipSurfaceState(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        PipSurfaceTransactionHelper pipSurfaceTransactionHelper = this.mPipSurfaceTransactionHelper;
        TransitionInfo.Change pipChange = PipTransitionUtils.getPipChange(transitionInfo);
        if (pipChange == null) {
            return false;
        }
        SurfaceControl leash = pipChange.getLeash();
        boolean zIsInPip = this.mPipTransitionState.isInPip();
        pipSurfaceTransactionHelper.round(transaction, leash, zIsInPip);
        pipSurfaceTransactionHelper.shadow(transaction, leash, zIsInPip);
        pipSurfaceTransactionHelper.round(transaction2, leash, zIsInPip);
        pipSurfaceTransactionHelper.shadow(transaction2, leash, zIsInPip);
        return true;
    }

    public final void updatePipChangesForFixedRotation(TransitionInfo transitionInfo, TransitionInfo.Change change, TransitionInfo.Change change2) {
        PipDisplayLayoutState pipDisplayLayoutState = this.mPipDisplayLayoutState;
        TransitionInfo.Change changeFindFixedRotationChange = PipTransitionController.findFixedRotationChange(transitionInfo);
        Rect endAbsBounds = change.getEndAbsBounds();
        Rect endAbsBounds2 = change2 != null ? change2.getEndAbsBounds() : null;
        Point point = endAbsBounds2 != null ? new Point(endAbsBounds2.left - endAbsBounds.left, endAbsBounds2.top - endAbsBounds.top) : null;
        int startRotation = change.getStartRotation();
        int endFixedRotation = changeFindFixedRotationChange != null ? changeFindFixedRotationChange.getEndFixedRotation() : pipDisplayLayoutState.mDisplayLayout.mRotation;
        if (startRotation == endFixedRotation) {
            return;
        }
        this.mPipTransitionState.mInFixedRotation = true;
        pipDisplayLayoutState.rotateTo(endFixedRotation);
        PipBoundsAlgorithm pipBoundsAlgorithm = this.mPipBoundsAlgorithm;
        float snapFraction = pipBoundsAlgorithm.getSnapFraction(pipBoundsAlgorithm.getEntryDestinationBounds());
        Rect movementBounds = pipBoundsAlgorithm.getMovementBounds(endAbsBounds);
        pipBoundsAlgorithm.mSnapAlgorithm.getClass();
        PipSnapAlgorithm.applySnapFraction(endAbsBounds, movementBounds, snapFraction);
        this.mPipBoundsState.setBounds(endAbsBounds);
        boolean z = endFixedRotation - startRotation == -3;
        Rect displayBounds = pipDisplayLayoutState.getDisplayBounds();
        endAbsBounds.offset(z ? 0 : -displayBounds.width(), z ? -displayBounds.height() : 0);
        if (point != null) {
            endAbsBounds2.offsetTo(endAbsBounds.left + point.x, endAbsBounds.top + point.y);
        }
    }
}
