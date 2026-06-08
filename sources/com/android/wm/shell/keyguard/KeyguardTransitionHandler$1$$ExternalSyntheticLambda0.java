package com.android.wm.shell.keyguard;

import android.os.IBinder;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardTransitionHandler$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ KeyguardTransitionHandler.AnonymousClass1 f$0;
    public /* synthetic */ IBinder f$1;
    public /* synthetic */ Transitions.TransitionFinishCallback f$2;
    public /* synthetic */ WindowContainerTransaction f$3;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardTransitionHandler.AnonymousClass1 anonymousClass1 = this.f$0;
        IBinder iBinder = this.f$1;
        Transitions.TransitionFinishCallback transitionFinishCallback = this.f$2;
        WindowContainerTransaction windowContainerTransaction = this.f$3;
        KeyguardTransitionHandler.this.mStartedTransitions.remove(iBinder);
        transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
    }
}
