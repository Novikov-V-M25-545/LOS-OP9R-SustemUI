package com.android.wm.shell.windowdecor;

import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WindowDecoration$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ SurfaceControlViewHost f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ WindowManager.LayoutParams f$2;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.setView(this.f$1, this.f$2);
    }
}
