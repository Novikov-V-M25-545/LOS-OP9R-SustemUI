package com.android.wm.shell.pip2.phone.transition;

import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipExpandHandler$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ PipExpandHandler f$0;
    public /* synthetic */ SurfaceControl f$1;

    @Override // java.lang.Runnable
    public final void run() {
        PipExpandHandler pipExpandHandler = this.f$0;
        pipExpandHandler.mPipInteractionHandler.begin(this.f$1, 1);
    }
}
