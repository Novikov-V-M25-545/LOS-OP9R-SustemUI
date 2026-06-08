package com.android.wm.shell.pip2.phone.transition;

import android.view.SurfaceControl;
import android.window.TransitionInfo;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipExpandHandler$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ PipExpandHandler f$0;
    public /* synthetic */ TransitionInfo.Change f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;
    public /* synthetic */ SurfaceControl f$3;

    @Override // java.lang.Runnable
    public final void run() {
        PipExpandHandler pipExpandHandler = this.f$0;
        TransitionInfo.Change change = this.f$1;
        SurfaceControl.Transaction transaction = this.f$2;
        SurfaceControl surfaceControl = this.f$3;
        if (change == null) {
            transaction.setPosition(surfaceControl, 0.0f, 0.0f);
        }
        pipExpandHandler.finishTransition$2();
        pipExpandHandler.mPipInteractionHandler.mInteractionJankMonitor.end(35);
    }
}
