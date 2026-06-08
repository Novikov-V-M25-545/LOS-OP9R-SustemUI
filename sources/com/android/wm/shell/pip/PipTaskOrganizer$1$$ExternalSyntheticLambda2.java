package com.android.wm.shell.pip;

import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.pip.PipTaskOrganizer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTaskOrganizer$1$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ PipTaskOrganizer.AnonymousClass1 f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ Rect f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    @Override // java.lang.Runnable
    public final void run() {
        PipTaskOrganizer.AnonymousClass1 anonymousClass1 = this.f$0;
        SurfaceControl.Transaction transaction = this.f$1;
        Rect rect = this.f$2;
        int i = this.f$3;
        int i2 = this.f$4;
        PipTaskOrganizer pipTaskOrganizer = anonymousClass1.this$0;
        pipTaskOrganizer.finishResize(transaction, rect, i, i2);
        pipTaskOrganizer.sendOnPipTransitionFinished(i);
    }
}
