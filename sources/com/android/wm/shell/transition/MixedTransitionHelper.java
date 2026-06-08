package com.android.wm.shell.transition;

import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.splitscreen.StageCoordinator;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MixedTransitionHelper {
    public static boolean animateEnterPipFromSplit(DefaultMixedHandler.MixedTransition mixedTransition, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback, Transitions transitions, DefaultMixedHandler defaultMixedHandler, PipTransitionController pipTransitionController, StageCoordinator stageCoordinator, boolean z) {
        int i;
        SurfaceControl.Transaction transaction3;
        SurfaceControl.Transaction transaction4;
        Transitions.TransitionFinishCallback transitionFinishCallback2;
        int splitItemStage;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 3121430122282955888L, 0, null);
        }
        TransitionInfo transitionInfoSubCopy = DefaultMixedHandler.subCopy(transitionInfo, 4, true);
        TransitionInfo.Change change = null;
        TransitionInfo.Change change2 = null;
        TransitionInfo.Change change3 = null;
        boolean z2 = false;
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change4 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (pipTransitionController.isEnteringPip$1(change4, transitionInfo.getType())) {
                if (change != null) {
                    throw new IllegalStateException("More than 1 pip-entering changes in one transition? " + transitionInfo);
                }
                transitionInfoSubCopy.getChanges().remove(iM);
                change = change4;
            } else if (change4.getTaskInfo() == null && change4.getParent() != null && change != null && change4.getParent().equals(change.getContainer())) {
                transitionInfoSubCopy.getChanges().remove(iM);
                change3 = change4;
            } else if (change4.getTaskInfo() != null && change4.getTaskInfo().getActivityType() == 2) {
                z2 = true;
            } else if ((change4.getFlags() & 2) != 0) {
                change2 = change4;
            }
        }
        if (change == null) {
            return false;
        }
        MixedTransitionHelper$$ExternalSyntheticLambda0 mixedTransitionHelper$$ExternalSyntheticLambda0 = new MixedTransitionHelper$$ExternalSyntheticLambda0();
        mixedTransitionHelper$$ExternalSyntheticLambda0.f$0 = mixedTransition;
        mixedTransitionHelper$$ExternalSyntheticLambda0.f$1 = z2;
        mixedTransitionHelper$$ExternalSyntheticLambda0.f$2 = stageCoordinator;
        mixedTransitionHelper$$ExternalSyntheticLambda0.f$3 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        if (!z2 && stageCoordinator.getSplitItemPosition(change.getLastParent()) == -1) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7735013801377545332L, 0, null);
            }
            mixedTransition.mInFlightSubAnimations = 1;
            pipTransitionController.startAnimation(mixedTransition.mTransition, transitionInfo, transaction, transaction2, mixedTransitionHelper$$ExternalSyntheticLambda0);
            return true;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -1810151520396169018L, 0, null);
            i = 2;
        } else {
            i = 2;
        }
        mixedTransition.mInFlightSubAnimations = i;
        if (change2 != null) {
            transaction3 = transaction;
            transaction3.show(change2.getLeash()).setAlpha(change2.getLeash(), 1.0f);
        } else {
            transaction3 = transaction;
        }
        SurfaceControl.Transaction transaction5 = new SurfaceControl.Transaction();
        if (stageCoordinator.isSplitScreenVisible() && !z) {
            int iM2 = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1);
            while (true) {
                if (iM2 < 0) {
                    splitItemStage = -1;
                    break;
                }
                TransitionInfo.Change change5 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM2);
                if (change5 != change && (splitItemStage = stageCoordinator.getSplitItemStage(change5.getLastParent())) != -1) {
                    break;
                }
                iM2--;
            }
            stageCoordinator.prepareDismissAnimation(splitItemStage, 9, transitionInfoSubCopy, transaction5, transaction2);
        }
        int iM3 = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfoSubCopy, 1);
        while (true) {
            if (iM3 < 0) {
                break;
            }
            if ((((TransitionInfo.Change) transitionInfoSubCopy.getChanges().get(iM3)).getFlags() & 16777216) != 0) {
                transitionInfoSubCopy.getChanges().remove(iM3);
                break;
            }
            iM3--;
        }
        pipTransitionController.setEnterAnimationType(1);
        Lazy lazy = PipFlags.isPip2ExperimentEnabled$delegate;
        if (PipFlags.Companion.isPip2ExperimentEnabled()) {
            TransitionInfo transitionInfoSubCopy2 = DefaultMixedHandler.subCopy(transitionInfo, 10, false);
            transitionInfoSubCopy2.getChanges().add(change);
            if (change3 != null) {
                transitionInfoSubCopy2.getChanges().add(change3);
            }
            transitionFinishCallback2 = mixedTransitionHelper$$ExternalSyntheticLambda0;
            pipTransitionController.startAnimation(mixedTransition.mTransition, transitionInfoSubCopy2, transaction3, transaction2, transitionFinishCallback2);
            transaction4 = transaction2;
        } else {
            transaction4 = transaction2;
            transitionFinishCallback2 = mixedTransitionHelper$$ExternalSyntheticLambda0;
            pipTransitionController.startEnterAnimation(change, transaction3, transaction4, transitionFinishCallback2);
        }
        mixedTransition.mLeftoversHandler = transitions.dispatchTransition(mixedTransition.mTransition, transitionInfoSubCopy, transaction5, transaction4, transitionFinishCallback2, defaultMixedHandler);
        return true;
    }

    public static boolean animateKeyguard(DefaultMixedHandler.MixedTransition mixedTransition, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback, KeyguardTransitionHandler keyguardTransitionHandler, PipTransitionController pipTransitionController) {
        if (mixedTransition.mFinishT == null) {
            mixedTransition.mFinishT = transaction2;
            mixedTransition.mFinishCB = transitionFinishCallback;
        }
        if (pipTransitionController != null) {
            pipTransitionController.syncPipSurfaceState(transitionInfo, transaction, transaction2);
        }
        return mixedTransition.startSubAnimation(keyguardTransitionHandler, transitionInfo, transaction, transaction2);
    }
}
