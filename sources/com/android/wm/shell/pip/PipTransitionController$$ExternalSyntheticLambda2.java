package com.android.wm.shell.pip;

import android.graphics.Rect;
import com.android.wm.shell.pip.PipTransitionController;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTransitionController$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ Map.Entry f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Rect f$2;

    @Override // java.lang.Runnable
    public final void run() {
        Map.Entry entry = this.f$0;
        ((PipTransitionController.PipTransitionCallback) entry.getKey()).onPipTransitionStarted(this.f$1, this.f$2);
    }
}
