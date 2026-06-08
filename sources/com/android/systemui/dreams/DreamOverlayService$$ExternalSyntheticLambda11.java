package com.android.systemui.dreams;

import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DreamOverlayService$$ExternalSyntheticLambda11 implements Runnable {
    public /* synthetic */ DreamOverlayService f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Runnable f$2;

    @Override // java.lang.Runnable
    public final void run() {
        DreamOverlayService dreamOverlayService = this.f$0;
        String str = this.f$1;
        Runnable runnable = this.f$2;
        if (!dreamOverlayService.mStarted || dreamOverlayService.mEnded) {
            Log.d("DreamOverlayService", "could not execute when not dreaming:".concat(str));
        } else {
            runnable.run();
        }
    }
}
