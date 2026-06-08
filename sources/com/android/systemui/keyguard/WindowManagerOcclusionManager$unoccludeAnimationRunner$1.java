package com.android.systemui.keyguard;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.view.SyncRtSurfaceTransactionApplier;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowManagerOcclusionManager$unoccludeAnimationRunner$1 extends IRemoteAnimationRunner.Stub {
    public final /* synthetic */ Executor $executor;
    public final /* synthetic */ WindowManagerOcclusionManager this$0;
    public ValueAnimator unoccludeAnimator;
    public final Matrix unoccludeMatrix = new Matrix();

    public WindowManagerOcclusionManager$unoccludeAnimationRunner$1(WindowManagerOcclusionManager windowManagerOcclusionManager, Executor executor) {
        this.this$0 = windowManagerOcclusionManager;
        this.$executor = executor;
    }

    public final void onAnimationCancelled() {
        Log.d("WindowManagerOcclusion", "unoccludeAnimationRunner#onAnimationCancelled");
        Executor mainExecutor = this.this$0.context.getMainExecutor();
        WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1 windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1 = new WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1();
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1.this$0 = this;
        VarHandle.storeStoreFence();
        mainExecutor.execute(windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1);
        Log.d("WindowManagerOcclusion", "Unocclude animation cancelled.");
        this.this$0.interactionJankMonitor.cancel(64);
    }

    public final void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        Log.d("WindowManagerOcclusion", "unoccludeAnimationRunner#onAnimationStart");
        this.this$0.unoccludeAnimationFinishedCallback = new WindowManagerOcclusionManager$occludeAnimationRunner$1$onAnimationStart$1(iRemoteAnimationFinishedCallback, this.this$0, 1);
        KeyguardOcclusionInteractor keyguardOcclusionInteractor = this.this$0.keyguardOcclusionInteractor;
        RemoteAnimationTarget remoteAnimationTarget = remoteAnimationTargetArr.length == 0 ? null : remoteAnimationTargetArr[0];
        keyguardOcclusionInteractor.setWmNotifiedShowWhenLockedActivityOnTop(remoteAnimationTarget != null ? remoteAnimationTarget.taskInfo : null, false);
        WindowManagerOcclusionManager windowManagerOcclusionManager = this.this$0;
        windowManagerOcclusionManager.interactionJankMonitor.begin(InteractionJankMonitor.Configuration.Builder.withView(64, ((StatusBarKeyguardViewManager) windowManagerOcclusionManager.keyguardViewController.get()).getViewRootImpl().getView()).setTag("UNOCCLUDE"));
        if (remoteAnimationTargetArr.length == 0) {
            Log.d("WindowManagerOcclusion", "No apps provided to unocclude runner; skipping animation and unoccluding.");
            WindowManagerOcclusionManager$occludeAnimationRunner$1$onAnimationStart$1 windowManagerOcclusionManager$occludeAnimationRunner$1$onAnimationStart$1 = this.this$0.unoccludeAnimationFinishedCallback;
            if (windowManagerOcclusionManager$occludeAnimationRunner$1$onAnimationStart$1 != null) {
                windowManagerOcclusionManager$occludeAnimationRunner$1$onAnimationStart$1.onAnimationFinished();
                return;
            }
            return;
        }
        RemoteAnimationTarget remoteAnimationTarget2 = remoteAnimationTargetArr[0];
        SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier = new SyncRtSurfaceTransactionApplier(((StatusBarKeyguardViewManager) this.this$0.keyguardViewController.get()).getViewRootImpl().getView());
        Executor executor = this.$executor;
        WindowManagerOcclusionManager windowManagerOcclusionManager2 = this.this$0;
        WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2 windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2 = new WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2();
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2.this$0 = this;
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2.$target = remoteAnimationTarget2;
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2.this$1 = windowManagerOcclusionManager2;
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2.$applier = syncRtSurfaceTransactionApplier;
        VarHandle.storeStoreFence();
        executor.execute(windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2);
    }
}
