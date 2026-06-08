package com.android.wm.shell.common.split;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DividerView$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DividerView f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        DividerView dividerView = this.f$0;
        dividerView.mSplitLayout.setDividerPosition(this.f$1, true);
    }
}
