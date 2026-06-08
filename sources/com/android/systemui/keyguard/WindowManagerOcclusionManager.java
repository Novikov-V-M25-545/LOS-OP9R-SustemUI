package com.android.systemui.keyguard;

import android.app.ActivityManager;
import android.content.Context;
import android.os.IBinder;
import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.RemoteTransitionStub;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowManagerOcclusionManager {
    public final ActivityTransitionAnimator activityTransitionAnimator;
    public final CoroutineScope applicationScope;
    public final Context context;
    public final InteractionJankMonitor interactionJankMonitor;
    public final KeyguardOcclusionInteractor keyguardOcclusionInteractor;
    public final Lazy keyguardViewController;
    public final WindowManagerOcclusionManager$occludeAnimationController$1 occludeAnimationController;
    public WindowManagerOcclusionManager$occludeAnimationRunner$1$onAnimationStart$1 occludeAnimationFinishedCallback;
    public final int powerButtonY;
    public WindowManagerOcclusionManager$occludeAnimationRunner$1$onAnimationStart$1 unoccludeAnimationFinishedCallback;
    public final WindowManagerOcclusionManager$unoccludeAnimationRunner$1 unoccludeAnimationRunner;
    public final float windowCornerRadius;
    public final WindowManagerOcclusionManager$occludeTransition$1 occludeTransition = new RemoteTransitionStub() { // from class: com.android.systemui.keyguard.WindowManagerOcclusionManager$occludeTransition$1
        public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            Log.d("WindowManagerOcclusion", "occludeTransition#mergeAnimation");
        }

        public final void onTransitionConsumed(IBinder iBinder, boolean z) {
            Log.d("WindowManagerOcclusion", "occludeTransition#onTransitionConsumed");
        }

        public final void startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, final IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            List changes;
            Object next;
            Log.d("WindowManagerOcclusion", "occludeTransition#startAnimation");
            final WindowManagerOcclusionManager windowManagerOcclusionManager = this.this$0;
            new IRemoteTransitionFinishedCallback.Stub() { // from class: com.android.systemui.keyguard.WindowManagerOcclusionManager$occludeTransition$1$startAnimation$1
                public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction2) {
                    IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback2 = iRemoteTransitionFinishedCallback;
                    if (iRemoteTransitionFinishedCallback2 != null) {
                        iRemoteTransitionFinishedCallback2.onTransitionFinished(windowContainerTransaction, transaction2);
                    }
                    windowManagerOcclusionManager.getClass();
                }
            };
            KeyguardOcclusionInteractor keyguardOcclusionInteractor = this.this$0.keyguardOcclusionInteractor;
            ActivityManager.RunningTaskInfo taskInfo = null;
            if (transitionInfo != null && (changes = transitionInfo.getChanges()) != null) {
                Iterator it = changes.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (((TransitionInfo.Change) next).getMode() == 1) {
                            break;
                        }
                    }
                }
                TransitionInfo.Change change = (TransitionInfo.Change) next;
                if (change != null) {
                    taskInfo = change.getTaskInfo();
                }
            }
            keyguardOcclusionInteractor.setWmNotifiedShowWhenLockedActivityOnTop(taskInfo, true);
            ActivityTransitionAnimator activityTransitionAnimator = this.this$0.activityTransitionAnimator;
            new LinkedHashMap();
            activityTransitionAnimator.getClass();
            throw new IllegalStateException("Attempted to use the new APIs, but the animationLibraryShellMigration flag is disabled");
        }
    };
    public final WindowManagerOcclusionManager$occludeAnimationRunner$1 occludeAnimationRunner = new IRemoteAnimationRunner.Stub() { // from class: com.android.systemui.keyguard.WindowManagerOcclusionManager$occludeAnimationRunner$1
        public final void onAnimationCancelled() {
            Log.d("WindowManagerOcclusion", "occludeAnimationRunner#onAnimationCancelled");
        }

        public final void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            Log.d("WindowManagerOcclusion", "occludeAnimationRunner#onAnimationStart");
            this.this$0.occludeAnimationFinishedCallback = new WindowManagerOcclusionManager$occludeAnimationRunner$1$onAnimationStart$1(iRemoteAnimationFinishedCallback, this.this$0, 0);
            KeyguardOcclusionInteractor keyguardOcclusionInteractor = this.this$0.keyguardOcclusionInteractor;
            RemoteAnimationTarget remoteAnimationTarget = remoteAnimationTargetArr.length == 0 ? null : remoteAnimationTargetArr[0];
            keyguardOcclusionInteractor.setWmNotifiedShowWhenLockedActivityOnTop(remoteAnimationTarget != null ? remoteAnimationTarget.taskInfo : null, true);
            WindowManagerOcclusionManager windowManagerOcclusionManager = this.this$0;
            windowManagerOcclusionManager.activityTransitionAnimator.createEphemeralRunner(windowManagerOcclusionManager.occludeAnimationController).onAnimationStart(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, this.this$0.occludeAnimationFinishedCallback);
        }
    };

    /* JADX WARN: Type inference failed for: r1v4, types: [com.android.systemui.keyguard.WindowManagerOcclusionManager$occludeTransition$1] */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.android.systemui.keyguard.WindowManagerOcclusionManager$occludeAnimationRunner$1] */
    public WindowManagerOcclusionManager(KeyguardOcclusionInteractor keyguardOcclusionInteractor, ActivityTransitionAnimator activityTransitionAnimator, Lazy lazy, Context context, InteractionJankMonitor interactionJankMonitor, Executor executor, CoroutineScope coroutineScope) {
        this.keyguardOcclusionInteractor = keyguardOcclusionInteractor;
        this.activityTransitionAnimator = activityTransitionAnimator;
        this.keyguardViewController = lazy;
        this.context = context;
        this.interactionJankMonitor = interactionJankMonitor;
        this.applicationScope = coroutineScope;
        this.powerButtonY = context.getResources().getDimensionPixelSize(R.dimen.physical_power_button_center_screen_location_y);
        this.windowCornerRadius = ScreenDecorationsUtils.getWindowCornerRadius(context);
        this.unoccludeAnimationRunner = new WindowManagerOcclusionManager$unoccludeAnimationRunner$1(this, executor);
        WindowManagerOcclusionManager$occludeAnimationController$1 windowManagerOcclusionManager$occludeAnimationController$1 = new WindowManagerOcclusionManager$occludeAnimationController$1();
        windowManagerOcclusionManager$occludeAnimationController$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.occludeAnimationController = windowManagerOcclusionManager$occludeAnimationController$1;
    }

    public static /* synthetic */ void getOccludeAnimationController$annotations() {
    }
}
