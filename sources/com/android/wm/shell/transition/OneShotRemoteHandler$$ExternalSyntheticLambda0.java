package com.android.wm.shell.transition;

import android.os.IBinder;
import android.util.Log;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OneShotRemoteHandler$$ExternalSyntheticLambda0 implements IBinder.DeathRecipient {
    public /* synthetic */ OneShotRemoteHandler f$0;
    public /* synthetic */ Transitions.TransitionFinishCallback f$1;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        OneShotRemoteHandler oneShotRemoteHandler = this.f$0;
        Transitions.TransitionFinishCallback transitionFinishCallback = this.f$1;
        oneShotRemoteHandler.getClass();
        Log.e("ShellTransitions", "Remote transition died, finishing");
        ShellExecutor shellExecutor = oneShotRemoteHandler.mMainExecutor;
        OneShotRemoteHandler$$ExternalSyntheticLambda1 oneShotRemoteHandler$$ExternalSyntheticLambda1 = new OneShotRemoteHandler$$ExternalSyntheticLambda1();
        oneShotRemoteHandler$$ExternalSyntheticLambda1.f$0 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(oneShotRemoteHandler$$ExternalSyntheticLambda1);
    }
}
