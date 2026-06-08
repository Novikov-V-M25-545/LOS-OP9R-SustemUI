package com.android.systemui.appops;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AppOpsControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AppOpsControllerImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ boolean f$4;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.notifySuscribersWorker(this.f$1, this.f$2, this.f$3, this.f$4);
    }
}
