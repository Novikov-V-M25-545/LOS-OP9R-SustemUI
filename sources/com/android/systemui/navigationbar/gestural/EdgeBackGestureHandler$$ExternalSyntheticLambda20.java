package com.android.systemui.navigationbar.gestural;

import com.android.systemui.topui.TopUiControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EdgeBackGestureHandler$$ExternalSyntheticLambda20 implements Runnable {
    public /* synthetic */ EdgeBackGestureHandler f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        EdgeBackGestureHandler edgeBackGestureHandler = this.f$0;
        ((TopUiControllerImpl) edgeBackGestureHandler.mTopUiController).setRequestTopUi("ShellBackPreview", this.f$1);
    }
}
