package com.android.wm.shell.common;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DisplayImeController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DisplayImeController f$0;

    @Override // java.lang.Runnable
    public final void run() {
        DisplayImeController displayImeController = this.f$0;
        displayImeController.mDisplayController.addDisplayWindowListener(displayImeController);
    }
}
