package com.android.wm.shell.keyguard;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardTransitionHandler$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ KeyguardTransitionHandler f$0;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardTransitionHandler keyguardTransitionHandler = this.f$0;
        keyguardTransitionHandler.mTransitions.addHandler(keyguardTransitionHandler);
        keyguardTransitionHandler.mShellController.addKeyguardChangeListener(keyguardTransitionHandler);
        keyguardTransitionHandler.mTaskStackListener.addListener(keyguardTransitionHandler);
    }
}
