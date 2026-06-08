package com.android.systemui.mediaprojection.appselector.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.animation.DecelerateInterpolator;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.RemoteTransitionStub;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.app.viewcapture.LooperExecutor;
import com.android.app.viewcapture.ViewCapture;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteRecentSplitTaskTransitionRunner extends RemoteTransitionStub {
    public int firstTaskId;
    public MediaProjectionRecentsViewController$$ExternalSyntheticLambda0 handleResult;
    public Rect screenBounds;
    public int secondTaskId;
    public int[] viewPosition;

    /* JADX INFO: renamed from: com.android.systemui.mediaprojection.appselector.view.RemoteRecentSplitTaskTransitionRunner$startAnimation$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ int $endX;
        public /* synthetic */ int $endY;
        public /* synthetic */ IRemoteTransitionFinishedCallback $finishedCallback;
        public /* synthetic */ AnimatorSet $launchAnimation;
        public /* synthetic */ Ref$ObjectRef $rootCandidate;
        public /* synthetic */ int $startX;
        public /* synthetic */ int $startY;
        public /* synthetic */ SurfaceControl.Transaction $t;
        public /* synthetic */ RemoteRecentSplitTaskTransitionRunner this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            int i = this.$startX;
            int i2 = this.$endX;
            int i3 = this.$startY;
            int i4 = this.$endY;
            SurfaceControl.Transaction transaction = this.$t;
            Ref$ObjectRef ref$ObjectRef = this.$rootCandidate;
            final RemoteRecentSplitTaskTransitionRunner remoteRecentSplitTaskTransitionRunner = this.this$0;
            final IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback = this.$finishedCallback;
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.5f));
            valueAnimatorOfFloat.setDuration(336L);
            RemoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1 remoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1 = new RemoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1();
            remoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1.$startX = i;
            remoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1.$endX = i2;
            remoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1.$startY = i3;
            remoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1.$endY = i4;
            remoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1.$t = transaction;
            remoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1.$rootCandidate = ref$ObjectRef;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(remoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.mediaprojection.appselector.view.RemoteRecentSplitTaskTransitionRunner$startAnimation$3$1$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    try {
                        remoteRecentSplitTaskTransitionRunner.handleResult.invoke();
                        iRemoteTransitionFinishedCallback.onTransitionFinished((WindowContainerTransaction) null, (SurfaceControl.Transaction) null);
                    } catch (RemoteException e) {
                        Log.e("MediaProjectionAppSelectorActivity", "Failed to call transition finished callback", e);
                    }
                }
            });
            this.$launchAnimation.play(valueAnimatorOfFloat);
            this.$launchAnimation.start();
        }
    }

    public final void onTransitionConsumed(IBinder iBinder, boolean z) {
        Log.w("MediaProjectionAppSelectorActivity", "unexpected consumption of app selector transition: aborted=" + z);
    }

    public final void startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
        Object next;
        ActivityManager.RunningTaskInfo taskInfo;
        AnimatorSet animatorSet = new AnimatorSet();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        transitionInfo.getClass();
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TransitionInfo.Change change = (TransitionInfo.Change) next;
            ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
            if ((taskInfo2 != null && taskInfo2.taskId == this.firstTaskId) || ((taskInfo = change.getTaskInfo()) != null && taskInfo.taskId == this.secondTaskId)) {
                break;
            }
        }
        ref$ObjectRef.element = next;
        if (next == null) {
            throw new IllegalStateException("Could not find a split root candidate");
        }
        WindowContainerToken parent = ((TransitionInfo.Change) next).getParent();
        while (parent != null) {
            TransitionInfo.Change change2 = transitionInfo.getChange(parent);
            if (change2 == null) {
                break;
            }
            ref$ObjectRef.element = change2;
            parent = change2.getParent();
        }
        if (ref$ObjectRef.element == null) {
            throw new IllegalStateException("Failed to find a root leash");
        }
        int[] iArr = this.viewPosition;
        int i = iArr[0];
        int i2 = iArr[1];
        Rect rect = this.screenBounds;
        int i3 = rect.left;
        int i4 = rect.top;
        LooperExecutor looperExecutor = ViewCapture.MAIN_EXECUTOR;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$launchAnimation = animatorSet;
        anonymousClass3.$startX = i;
        anonymousClass3.$endX = i3;
        anonymousClass3.$startY = i2;
        anonymousClass3.$endY = i4;
        anonymousClass3.$t = transaction;
        anonymousClass3.$rootCandidate = ref$ObjectRef;
        anonymousClass3.this$0 = this;
        anonymousClass3.$finishedCallback = iRemoteTransitionFinishedCallback;
        VarHandle.storeStoreFence();
        looperExecutor.execute(anonymousClass3);
    }
}
