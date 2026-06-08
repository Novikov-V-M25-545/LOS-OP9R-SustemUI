package com.android.wm.shell.pip;

import android.app.ActivityTaskManager;
import android.app.PictureInPictureUiState;
import android.app.TaskInfo;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipMenuController;
import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.pip.phone.PhonePipMenuController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.Transitions;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PipTransitionController implements Transitions.TransitionHandler {
    public DefaultMixedHandler mMixedHandler;
    public final AnonymousClass1 mPipAnimationCallback;
    public final PipBoundsAlgorithm mPipBoundsAlgorithm;
    public final PipBoundsState mPipBoundsState;
    public final PipMenuController mPipMenuController;
    public PipTaskOrganizer mPipOrganizer;
    public final Map mPipTransitionCallbacks = new HashMap();
    public final ShellTaskOrganizer mShellTaskOrganizer;
    public final Transitions mTransitions;

    /* JADX INFO: renamed from: com.android.wm.shell.pip.PipTransitionController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends PipAnimationController.PipAnimationCallback {
        public /* synthetic */ PipTransitionController this$0;

        @Override // com.android.wm.shell.pip.PipAnimationController.PipAnimationCallback
        public final void onPipAnimationCancel(PipAnimationController.PipTransitionAnimator pipTransitionAnimator) {
            PipTaskOrganizer pipTaskOrganizer;
            SurfaceControl surfaceControl;
            PipTransitionController pipTransitionController = this.this$0;
            if (PipAnimationController.isInPipDirection(pipTransitionAnimator.getTransitionDirection()) && (surfaceControl = (pipTaskOrganizer = pipTransitionController.mPipOrganizer).mPipOverlay) != null) {
                pipTaskOrganizer.fadeOutAndRemoveOverlay(surfaceControl, true);
            }
            pipTransitionController.sendOnPipTransitionCancelled$1(pipTransitionAnimator.getTransitionDirection());
        }

        @Override // com.android.wm.shell.pip.PipAnimationController.PipAnimationCallback
        public final void onPipAnimationEnd(TaskInfo taskInfo, SurfaceControl.Transaction transaction, PipAnimationController.PipTransitionAnimator pipTransitionAnimator) {
            PipTaskOrganizer pipTaskOrganizer;
            SurfaceControl surfaceControl;
            int transitionDirection = pipTransitionAnimator.getTransitionDirection();
            PipTransitionController pipTransitionController = this.this$0;
            pipTransitionController.mPipBoundsState.setBounds(pipTransitionAnimator.mDestinationBounds);
            if (transitionDirection == 5) {
                return;
            }
            if (PipAnimationController.isInPipDirection(transitionDirection) && (surfaceControl = (pipTaskOrganizer = pipTransitionController.mPipOrganizer).mPipOverlay) != null) {
                pipTaskOrganizer.fadeOutAndRemoveOverlay(surfaceControl, true);
            }
            pipTransitionController.onFinishResize(taskInfo, pipTransitionAnimator.mDestinationBounds, new Point(pipTransitionAnimator.mLeashOffset), transitionDirection, transaction);
            pipTransitionController.sendOnPipTransitionFinished(transitionDirection);
        }

        @Override // com.android.wm.shell.pip.PipAnimationController.PipAnimationCallback
        public final void onPipAnimationStart(PipAnimationController.PipTransitionAnimator pipTransitionAnimator) {
            this.this$0.sendOnPipTransitionStarted$1(pipTransitionAnimator.getTransitionDirection());
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface PipTransitionCallback {
        void onPipTransitionCanceled(int i);

        void onPipTransitionFinished(int i);

        void onPipTransitionStarted(int i, Rect rect);
    }

    public PipTransitionController(ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, PipBoundsState pipBoundsState, PhonePipMenuController phonePipMenuController, PipBoundsAlgorithm pipBoundsAlgorithm) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPipAnimationCallback = anonymousClass1;
        this.mPipBoundsState = pipBoundsState;
        this.mPipMenuController = phonePipMenuController;
        this.mShellTaskOrganizer = shellTaskOrganizer;
        this.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        this.mTransitions = transitions;
        PipTransitionController$$ExternalSyntheticLambda0 pipTransitionController$$ExternalSyntheticLambda0 = new PipTransitionController$$ExternalSyntheticLambda0();
        pipTransitionController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(pipTransitionController$$ExternalSyntheticLambda0, this);
    }

    public static TransitionInfo.Change findFixedRotationChange(TransitionInfo transitionInfo) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change.getEndFixedRotation() != -1) {
                return change;
            }
        }
        return null;
    }

    public abstract void augmentRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo, WindowContainerTransaction windowContainerTransaction);

    public abstract void cleanUpState();

    public abstract void end();

    public void end(PipTaskOrganizer$$ExternalSyntheticLambda10 pipTaskOrganizer$$ExternalSyntheticLambda10) {
    }

    public boolean handleRotateDisplay(int i, int i2, WindowContainerTransaction windowContainerTransaction) {
        return false;
    }

    public abstract boolean isEnteringPip$1(TransitionInfo.Change change, int i);

    public abstract boolean isInSwipePipToHomeTransition();

    public abstract boolean isPackageActiveInPip(String str);

    public abstract void onInit();

    public final void sendOnPipTransitionCancelled$1(int i) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -356640916490602654L, 1, Long.valueOf(i));
        }
        for (Map.Entry entry : ((HashMap) this.mPipTransitionCallbacks).entrySet()) {
            Executor executor = (Executor) entry.getValue();
            PipTransitionController$$ExternalSyntheticLambda1 pipTransitionController$$ExternalSyntheticLambda1 = new PipTransitionController$$ExternalSyntheticLambda1(1);
            pipTransitionController$$ExternalSyntheticLambda1.f$0 = entry;
            pipTransitionController$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            executor.execute(pipTransitionController$$ExternalSyntheticLambda1);
        }
    }

    public final void sendOnPipTransitionFinished(int i) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1875374233534254061L, 1, Long.valueOf(i));
        }
        for (Map.Entry entry : ((HashMap) this.mPipTransitionCallbacks).entrySet()) {
            Executor executor = (Executor) entry.getValue();
            PipTransitionController$$ExternalSyntheticLambda1 pipTransitionController$$ExternalSyntheticLambda1 = new PipTransitionController$$ExternalSyntheticLambda1(0);
            pipTransitionController$$ExternalSyntheticLambda1.f$0 = entry;
            pipTransitionController$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            executor.execute(pipTransitionController$$ExternalSyntheticLambda1);
        }
        if (PipAnimationController.isInPipDirection(i)) {
            try {
                ActivityTaskManager.getService().onPictureInPictureUiStateChanged(new PictureInPictureUiState.Builder().setTransitioningToPip(false).build());
            } catch (RemoteException | IllegalStateException unused) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                    ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8189372673897383003L, 0, null);
                }
            }
        }
    }

    public final void sendOnPipTransitionStarted$1(int i) {
        Rect bounds = this.mPipBoundsState.getBounds();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2546532866731920044L, 1, Long.valueOf(i), String.valueOf(bounds));
        }
        for (Map.Entry entry : ((HashMap) this.mPipTransitionCallbacks).entrySet()) {
            Executor executor = (Executor) entry.getValue();
            PipTransitionController$$ExternalSyntheticLambda2 pipTransitionController$$ExternalSyntheticLambda2 = new PipTransitionController$$ExternalSyntheticLambda2();
            pipTransitionController$$ExternalSyntheticLambda2.f$0 = entry;
            pipTransitionController$$ExternalSyntheticLambda2.f$1 = i;
            pipTransitionController$$ExternalSyntheticLambda2.f$2 = bounds;
            VarHandle.storeStoreFence();
            executor.execute(pipTransitionController$$ExternalSyntheticLambda2);
        }
        if (!PipAnimationController.isInPipDirection(i) || isInSwipePipToHomeTransition()) {
            return;
        }
        try {
            ActivityTaskManager.getService().onPictureInPictureUiStateChanged(new PictureInPictureUiState.Builder().setTransitioningToPip(true).build());
        } catch (RemoteException | IllegalStateException unused) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8189372673897383003L, 0, null);
            }
        }
    }

    public abstract void setEnterAnimationType(int i);

    public abstract boolean syncPipSurfaceState(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2);

    public void forceFinishTransition() {
    }

    public void onFixedRotationFinished$1() {
    }

    public void onFixedRotationStarted() {
    }

    public void dump$1(String str, PrintWriter printWriter) {
    }

    public void startExitTransition(int i, WindowContainerTransaction windowContainerTransaction, Rect rect) {
    }

    public void startEnterAnimation(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
    }

    public void onFinishResize(TaskInfo taskInfo, Rect rect, Point point, int i, SurfaceControl.Transaction transaction) {
    }
}
