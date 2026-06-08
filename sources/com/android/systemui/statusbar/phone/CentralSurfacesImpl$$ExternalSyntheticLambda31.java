package com.android.systemui.statusbar.phone;

import com.android.systemui.topui.TopUiControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda31 implements Runnable {
    public /* synthetic */ CentralSurfacesImpl f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        ((TopUiControllerImpl) centralSurfacesImpl.mTopUiController).setRequestTopUi("ShellStartingWindow", this.f$1);
    }
}
