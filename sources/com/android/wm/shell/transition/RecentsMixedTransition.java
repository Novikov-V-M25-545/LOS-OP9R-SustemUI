package com.android.wm.shell.transition;

import android.app.ActivityManager;
import android.os.IBinder;
import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.desktopmode.DesktopConfigImpl;
import com.android.wm.shell.splitscreen.StageCoordinator;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecentsMixedTransition extends DefaultMixedHandler.MixedTransition {
    public Integer mActiveDeskIdOnStart;
    public DesktopTasksController mDesktopTasksController;
    public RecentsTransitionHandler mRecentsHandler;

    @Override // com.android.wm.shell.transition.DefaultMixedHandler.MixedTransition
    public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        int i = this.mType;
        if (i == 4) {
            if (this.mSplitHandler.mSplitTransitions.isPendingEnter(iBinder)) {
                this.mAnimType = 2;
            }
            this.mLeftoversHandler.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
            return;
        }
        if (i != 6) {
            if (i != 7) {
                throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Playing a Recents mixed transition with unknown or illegal type: "));
            }
            this.mLeftoversHandler.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
            return;
        }
        if ((transitionInfo.getFlags() & LineageHardwareManager.FEATURE_DISPLAY_MODES) != 0) {
            TransitionInfo transitionInfo2 = this.mInfo;
            for (int rootCount = transitionInfo.getRootCount() - 1; rootCount >= 0; rootCount--) {
                transaction.show(transitionInfo.getRoot(rootCount).getLeash());
            }
            ArrayMap arrayMap = new ArrayMap();
            for (TransitionInfo.Change change : transitionInfo2.getChanges()) {
                if (change.getContainer() != null) {
                    arrayMap.put(change.getContainer(), change);
                }
            }
            for (TransitionInfo.Change change2 : transitionInfo.getChanges()) {
                if (arrayMap.containsKey(change2.getContainer())) {
                    TransitionInfo.Change change3 = (TransitionInfo.Change) arrayMap.get(change2.getContainer());
                    transaction.reparent(change2.getLeash(), null);
                    change2.setLeash(change3.getLeash());
                }
            }
            if (MixedTransitionHelper.animateKeyguard(this, transitionInfo, transaction, transaction2, this.mFinishCB, this.mKeyguardHandler, this.mPipHandler)) {
                transitionFinishCallback.onTransitionFinished(null);
            }
        }
        this.mLeftoversHandler.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
    }

    @Override // com.android.wm.shell.transition.DefaultMixedHandler.MixedTransition
    public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        int i = this.mType;
        if (i == 4 || i == 6 || i == 7) {
            this.mLeftoversHandler.onTransitionConsumed(iBinder, z, transaction);
        }
        if (this.mHasRequestToRemote) {
            this.mPlayer.mRemoteTransitionHandler.onTransitionConsumed(iBinder, z, transaction);
        }
    }

    @Override // com.android.wm.shell.transition.DefaultMixedHandler.MixedTransition
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        int i;
        Transitions.TransitionFinishCallback transitionFinishCallback2 = transitionFinishCallback;
        int i2 = 0;
        int i3 = this.mType;
        if (i3 != 4) {
            if (i3 == 6) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -7297861622461350897L, 1, Long.valueOf(transitionInfo.getDebugId()));
                }
                KeyguardTransitionHandler keyguardTransitionHandler = this.mKeyguardHandler;
                if (keyguardTransitionHandler.mKeyguardShowing && keyguardTransitionHandler.mStartedTransitions.isEmpty()) {
                    if (this.mInfo == null) {
                        this.mInfo = transitionInfo;
                        this.mFinishT = transaction2;
                        this.mFinishCB = transitionFinishCallback2;
                    }
                    return startSubAnimation(this.mRecentsHandler, transitionInfo, transaction, transaction2);
                }
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[3]) {
                    ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -5448931542140636427L, 1, Long.valueOf(transitionInfo.getDebugId()));
                }
            } else {
                if (i3 != 7) {
                    throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i3, "Starting Recents mixed animation with unknown or illegal type: "));
                }
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -4327489982751689646L, 1, Long.valueOf(transitionInfo.getDebugId()));
                }
                if (this.mInfo == null) {
                    this.mInfo = transitionInfo;
                    this.mFinishT = transaction2;
                    this.mFinishCB = transitionFinishCallback2;
                }
                RecentsMixedTransition$$ExternalSyntheticLambda0 recentsMixedTransition$$ExternalSyntheticLambda0 = new RecentsMixedTransition$$ExternalSyntheticLambda0();
                recentsMixedTransition$$ExternalSyntheticLambda0.f$0 = this;
                recentsMixedTransition$$ExternalSyntheticLambda0.f$1 = (DefaultMixedHandler$$ExternalSyntheticLambda4) transitionFinishCallback2;
                VarHandle.storeStoreFence();
                this.mInFlightSubAnimations++;
                if (!this.mRecentsHandler.startAnimation(this.mTransition, transitionInfo, transaction, transaction2, recentsMixedTransition$$ExternalSyntheticLambda0)) {
                    this.mInFlightSubAnimations--;
                    return false;
                }
                DesktopTasksController desktopTasksController = this.mDesktopTasksController;
                if (desktopTasksController != null) {
                    if (((DesktopConfigImpl) desktopTasksController.desktopConfig).useRoundedCorners) {
                        float dimensionPixelSize = desktopTasksController.context.getResources().getDimensionPixelSize(R.dimen.desktop_windowing_freeform_rounded_corner_radius);
                        List changes = transitionInfo.getChanges();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : changes) {
                            ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) obj).getTaskInfo();
                            if (taskInfo != null && taskInfo.getWindowingMode() == 5) {
                                arrayList.add(obj);
                            }
                        }
                        int size = arrayList.size();
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            transaction2.setCornerRadius(((TransitionInfo.Change) obj2).getLeash(), dimensionPixelSize);
                        }
                    }
                    return true;
                }
            }
            return false;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -7057538322415863605L, 1, Long.valueOf(transitionInfo.getDebugId()));
        }
        int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1);
        while (true) {
            StageCoordinator stageCoordinator = this.mSplitHandler;
            if (iM < 0) {
                RecentsMixedTransition$$ExternalSyntheticLambda1 recentsMixedTransition$$ExternalSyntheticLambda1 = new RecentsMixedTransition$$ExternalSyntheticLambda1();
                recentsMixedTransition$$ExternalSyntheticLambda1.f$0 = this;
                recentsMixedTransition$$ExternalSyntheticLambda1.f$1 = transaction2;
                recentsMixedTransition$$ExternalSyntheticLambda1.f$2 = (DefaultMixedHandler$$ExternalSyntheticLambda4) transitionFinishCallback;
                VarHandle.storeStoreFence();
                this.mInFlightSubAnimations = 1;
                stageCoordinator.getClass();
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -5213330322118069807L, 1, Long.valueOf(transitionInfo.getDebugId()));
                }
                if (stageCoordinator.isSplitScreenVisible()) {
                    for (int i4 = 0; i4 < transitionInfo.getChanges().size(); i4++) {
                        TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i4);
                        if (TransitionUtil.isClosingType(change.getMode()) && change.getTaskInfo() != null && (stageCoordinator.mMainStage.getTopVisibleChildTaskId() == (i = change.getTaskInfo().taskId) || stageCoordinator.mSideStage.getTopVisibleChildTaskId() == i)) {
                            stageCoordinator.mPausingTasks.add(Integer.valueOf(i));
                        }
                    }
                }
                stageCoordinator.addDividerBarToTransition(transitionInfo, false);
                stageCoordinator.addAllDimLayersToTransition(transitionInfo, false);
                stageCoordinator.mSplitLayout.removeTouchZones();
                boolean zStartAnimation = this.mLeftoversHandler.startAnimation(this.mTransition, transitionInfo, transaction, transaction2, recentsMixedTransition$$ExternalSyntheticLambda1);
                if (!zStartAnimation) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -6931743103654743905L, 0, null);
                    }
                    stageCoordinator.mPausingTasks.clear();
                    stageCoordinator.setSplitsVisible(false);
                    WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                    windowContainerTransaction.setReparentLeafTaskIfRelaunch(stageCoordinator.mSplitMultiDisplayHelper.getDisplayRootTaskInfo().token, true);
                    stageCoordinator.mTaskOrganizer.applyTransaction(windowContainerTransaction);
                }
                return zStartAnimation;
            }
            TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (this.mPipHandler.isEnteringPip$1(change2, transitionInfo.getType()) && stageCoordinator.getSplitItemPosition(change2.getLastParent()) != -1) {
                return MixedTransitionHelper.animateEnterPipFromSplit(this, transitionInfo, transaction, transaction2, transitionFinishCallback2, this.mPlayer, this.mMixedHandler, this.mPipHandler, this.mSplitHandler, false);
            }
            iM--;
            transitionFinishCallback2 = transitionFinishCallback;
        }
    }
}
