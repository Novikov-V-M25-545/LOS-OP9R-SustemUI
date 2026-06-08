package com.android.systemui.animation;

import android.os.IBinder;
import android.util.ArrayMap;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.SurfaceControl;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.RemoteTransitionStub;
import android.window.TransitionInfo;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class RemoteAnimationRunnerCompat extends IRemoteAnimationRunner.Stub {
    public static final /* synthetic */ int $r8$clinit = 0;

    /* JADX INFO: renamed from: com.android.systemui.animation.RemoteAnimationRunnerCompat$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends RemoteTransitionStub {
        public final ArrayMap mFinishRunnables = new ArrayMap();
        public final /* synthetic */ IRemoteAnimationRunner val$runner;

        /* JADX INFO: renamed from: com.android.systemui.animation.RemoteAnimationRunnerCompat$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class IRemoteAnimationFinishedCallbackC00421 implements IRemoteAnimationFinishedCallback {
            public /* synthetic */ AnonymousClass1 this$0;
            public /* synthetic */ RemoteAnimationRunnerCompat$1$$ExternalSyntheticLambda0 val$animationFinishedCallback;
            public /* synthetic */ IBinder val$token;

            public final IBinder asBinder() {
                return null;
            }

            public final void onAnimationFinished() {
                synchronized (this.this$0.mFinishRunnables) {
                    try {
                        if (this.this$0.mFinishRunnables.remove(this.val$token) == null) {
                            return;
                        }
                        this.val$animationFinishedCallback.run();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public AnonymousClass1(IRemoteAnimationRunner iRemoteAnimationRunner) {
            this.val$runner = iRemoteAnimationRunner;
        }

        public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            Runnable runnable;
            synchronized (this.mFinishRunnables) {
                runnable = (Runnable) this.mFinishRunnables.remove(iBinder2);
            }
            transaction.close();
            transitionInfo.releaseAllSurfaces();
            if (runnable == null) {
                return;
            }
            this.val$runner.onAnimationCancelled();
            runnable.run();
        }

        public final void onTransitionConsumed(IBinder iBinder, boolean z) {
            synchronized (this.mFinishRunnables) {
                this.mFinishRunnables.remove(iBinder);
            }
            this.val$runner.onAnimationCancelled();
        }

        /* JADX WARN: Removed duplicated region for block: B:110:0x02d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x017d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void startAnimation(android.os.IBinder r24, android.window.TransitionInfo r25, android.view.SurfaceControl.Transaction r26, android.window.IRemoteTransitionFinishedCallback r27) {
            /*
                Method dump skipped, instruction units count: 750
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.animation.RemoteAnimationRunnerCompat.AnonymousClass1.startAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.window.IRemoteTransitionFinishedCallback):void");
        }
    }
}
