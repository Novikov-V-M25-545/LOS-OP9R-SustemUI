package com.android.wm.shell.back;

import android.content.Context;
import android.os.Handler;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.window.IOnBackInvokedCallback;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BackAnimationRunner {
    public boolean mAnimationCancelled;
    public RemoteAnimationTarget[] mApps;
    public final IOnBackInvokedCallback mCallback;
    public final Context mContext;
    public final int mCujType;
    public BackAnimationController$$ExternalSyntheticLambda3 mFinishedCallback;
    public final Handler mHandler;
    public RemoteAnimationFinishedStub mRemoteCallback;
    public final IRemoteAnimationRunner mRunner;
    public boolean mWaitingAnimation;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RemoteAnimationFinishedStub extends IRemoteAnimationFinishedCallback.Stub {
        public boolean mAbandoned;
        public WeakReference mRunnerRef;

        public final void onAnimationFinished() {
            synchronized (this) {
                try {
                    if (this.mAbandoned) {
                        return;
                    }
                    BackAnimationRunner backAnimationRunner = (BackAnimationRunner) this.mRunnerRef.get();
                    if (backAnimationRunner == null) {
                        return;
                    }
                    Handler handler = backAnimationRunner.mHandler;
                    BackAnimationRunner$$ExternalSyntheticLambda0 backAnimationRunner$$ExternalSyntheticLambda0 = new BackAnimationRunner$$ExternalSyntheticLambda0();
                    backAnimationRunner$$ExternalSyntheticLambda0.f$0 = backAnimationRunner;
                    backAnimationRunner$$ExternalSyntheticLambda0.f$1 = this;
                    VarHandle.storeStoreFence();
                    handler.post(backAnimationRunner$$ExternalSyntheticLambda0);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public BackAnimationRunner(IOnBackInvokedCallback iOnBackInvokedCallback, IRemoteAnimationRunner iRemoteAnimationRunner, Context context, int i, Handler handler) {
        this.mCallback = iOnBackInvokedCallback;
        this.mRunner = iRemoteAnimationRunner;
        this.mCujType = i;
        this.mContext = context;
        this.mHandler = handler;
    }

    public boolean shouldMonitorCUJ(RemoteAnimationTarget[] remoteAnimationTargetArr) {
        return remoteAnimationTargetArr.length > 0 && this.mCujType != -1;
    }
}
