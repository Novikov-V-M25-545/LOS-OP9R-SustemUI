package com.android.systemui.keyguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.RemoteException;
import android.view.RemoteAnimationTarget;
import android.view.SyncRtSurfaceTransactionApplier;
import com.android.app.animation.Interpolators;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2 implements Runnable {
    public /* synthetic */ SyncRtSurfaceTransactionApplier $applier;
    public /* synthetic */ RemoteAnimationTarget $target;
    public /* synthetic */ WindowManagerOcclusionManager$unoccludeAnimationRunner$1 this$0;
    public /* synthetic */ WindowManagerOcclusionManager this$1;

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator = this.this$0.unoccludeAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        WindowManagerOcclusionManager$unoccludeAnimationRunner$1 windowManagerOcclusionManager$unoccludeAnimationRunner$1 = this.this$0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        RemoteAnimationTarget remoteAnimationTarget = this.$target;
        final WindowManagerOcclusionManager$unoccludeAnimationRunner$1 windowManagerOcclusionManager$unoccludeAnimationRunner$12 = this.this$0;
        final WindowManagerOcclusionManager windowManagerOcclusionManager = this.this$1;
        SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier = this.$applier;
        valueAnimatorOfFloat.setDuration(250);
        valueAnimatorOfFloat.setInterpolator(Interpolators.TOUCH_RESPONSE);
        WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1 windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1 = new WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1();
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1.$target = remoteAnimationTarget;
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1.this$0 = windowManagerOcclusionManager$unoccludeAnimationRunner$12;
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1.this$1 = windowManagerOcclusionManager;
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1.$applier = syncRtSurfaceTransactionApplier;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.keyguard.WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                try {
                    WindowManagerOcclusionManager$occludeAnimationRunner$1$onAnimationStart$1 windowManagerOcclusionManager$occludeAnimationRunner$1$onAnimationStart$1 = windowManagerOcclusionManager.unoccludeAnimationFinishedCallback;
                    if (windowManagerOcclusionManager$occludeAnimationRunner$1$onAnimationStart$1 != null) {
                        windowManagerOcclusionManager$occludeAnimationRunner$1$onAnimationStart$1.onAnimationFinished();
                    }
                    windowManagerOcclusionManager$unoccludeAnimationRunner$12.unoccludeAnimator = null;
                    windowManagerOcclusionManager.interactionJankMonitor.end(64);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        });
        valueAnimatorOfFloat.start();
        windowManagerOcclusionManager$unoccludeAnimationRunner$1.unoccludeAnimator = valueAnimatorOfFloat;
    }
}
