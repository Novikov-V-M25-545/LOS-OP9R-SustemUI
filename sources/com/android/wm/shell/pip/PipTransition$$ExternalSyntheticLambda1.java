package com.android.wm.shell.pip;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTransition$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ PipTransition f$0;

    @Override // java.lang.Runnable
    public final void run() {
        PipTransition pipTransition = this.f$0;
        if (pipTransition.mHasFadeOut && pipTransition.mPipTransitionState.hasEnteredPip()) {
            pipTransition.fadeExistingPip(true);
        }
    }
}
