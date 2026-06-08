package com.android.systemui.screenshot;

import android.widget.Toast;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TakeScreenshotService$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ TakeScreenshotService f$0;
    public /* synthetic */ String f$1;

    @Override // java.lang.Runnable
    public final void run() {
        TakeScreenshotService takeScreenshotService = this.f$0;
        Toast.makeText(takeScreenshotService.mContext, this.f$1, 0).show();
    }
}
