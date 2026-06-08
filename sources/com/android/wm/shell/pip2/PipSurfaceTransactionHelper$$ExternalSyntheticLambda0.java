package com.android.wm.shell.pip2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipSurfaceTransactionHelper$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ PipSurfaceTransactionHelper f$0;

    @Override // java.lang.Runnable
    public final void run() {
        PipSurfaceTransactionHelper pipSurfaceTransactionHelper = this.f$0;
        pipSurfaceTransactionHelper.mPipDisplayLayoutState.addDisplayIdListener(pipSurfaceTransactionHelper);
        pipSurfaceTransactionHelper.reloadResources$2();
    }
}
