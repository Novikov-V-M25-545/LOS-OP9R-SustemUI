package com.android.wm.shell.common.split;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitLayout$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SplitLayout f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        SplitLayout splitLayout = this.f$0;
        boolean z = this.f$1;
        splitLayout.mSplitLayoutHandler.onSnappedToDismiss(this.f$2, z);
    }
}
