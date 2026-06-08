package com.android.wm.shell.windowdecor;

import android.window.WindowContainerTransaction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CaptionWindowDecoration$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ CaptionWindowDecoration f$0;
    public /* synthetic */ WindowContainerTransaction f$1;

    @Override // java.lang.Runnable
    public final void run() {
        CaptionWindowDecoration captionWindowDecoration = this.f$0;
        captionWindowDecoration.mTaskOrganizer.applyTransaction(this.f$1);
    }
}
