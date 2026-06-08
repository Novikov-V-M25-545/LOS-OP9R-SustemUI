package com.android.systemui.animation;

import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Log;
import android.view.SurfaceControl;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.shared.CounterRotator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteAnimationRunnerCompat$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ CounterRotator f$0;
    public /* synthetic */ CounterRotator f$1;
    public /* synthetic */ TransitionInfo f$2;
    public /* synthetic */ ArrayMap f$3;
    public /* synthetic */ IRemoteTransitionFinishedCallback f$4;

    @Override // java.lang.Runnable
    public final void run() {
        CounterRotator counterRotator = this.f$0;
        CounterRotator counterRotator2 = this.f$1;
        TransitionInfo transitionInfo = this.f$2;
        ArrayMap arrayMap = this.f$3;
        IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback = this.f$4;
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        counterRotator.cleanUp(transaction);
        counterRotator2.cleanUp(transaction);
        transitionInfo.releaseAllSurfaces();
        arrayMap.clear();
        try {
            iRemoteTransitionFinishedCallback.onTransitionFinished((WindowContainerTransaction) null, transaction);
            transaction.close();
        } catch (RemoteException e) {
            Log.e("RemoteAnimRunnerCompat", "Failed to call app controlled animation finished callback", e);
        }
    }
}
