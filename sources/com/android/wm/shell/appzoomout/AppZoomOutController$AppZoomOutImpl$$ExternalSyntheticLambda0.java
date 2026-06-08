package com.android.wm.shell.appzoomout;

import android.os.Handler;
import com.android.wm.shell.appzoomout.AppZoomOutController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AppZoomOutController.AppZoomOutImpl f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ Handler f$3;

    @Override // java.lang.Runnable
    public final void run() {
        AppZoomOutController.AppZoomOutImpl appZoomOutImpl = this.f$0;
        appZoomOutImpl.this$0.mTopLevelDisplayAreaOrganizer.setProgress(this.f$1, this.f$2, this.f$3);
    }
}
