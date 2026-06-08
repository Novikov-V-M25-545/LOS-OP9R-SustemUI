package com.android.systemui.statusbar.phone;

import com.android.internal.graphics.ColorUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda18 implements Runnable {
    public /* synthetic */ CentralSurfacesImpl f$0;
    public /* synthetic */ float f$1;

    @Override // java.lang.Runnable
    public final void run() {
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        float f = this.f$1;
        ScrimController scrimController = centralSurfacesImpl.mScrimController;
        scrimController.getClass();
        float fCompositeAlpha = ColorUtils.compositeAlpha((int) (f * 255.0f), 51) / 255.0f;
        scrimController.mScrimBehindAlphaKeyguard = fCompositeAlpha;
        for (ScrimState scrimState : ScrimState.values()) {
            scrimState.mScrimBehindAlphaKeyguard = fCompositeAlpha;
        }
        scrimController.scheduleUpdate$1();
    }
}
