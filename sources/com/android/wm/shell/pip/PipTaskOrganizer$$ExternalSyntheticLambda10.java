package com.android.wm.shell.pip;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTaskOrganizer$$ExternalSyntheticLambda10 implements Runnable {
    public /* synthetic */ PipTaskOrganizer f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        PipTaskOrganizer pipTaskOrganizer = this.f$0;
        int i = this.f$1;
        boolean z = this.f$2;
        pipTaskOrganizer.mPipTransitionState.setTransitionState(4);
        pipTaskOrganizer.exitPip(i, z);
    }
}
