package com.android.wm.shell.transition;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.OneShotRemoteHandler;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OneShotRemoteHandler$2$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ OneShotRemoteHandler.AnonymousClass2 f$0;
    public /* synthetic */ Transitions.TransitionFinishCallback f$1;
    public /* synthetic */ WindowContainerTransaction f$2;

    @Override // java.lang.Runnable
    public final void run() {
        OneShotRemoteHandler.AnonymousClass2 anonymousClass2 = this.f$0;
        this.f$1.onTransitionFinished(this.f$2);
        OneShotRemoteHandler.this.mRemote = null;
    }
}
