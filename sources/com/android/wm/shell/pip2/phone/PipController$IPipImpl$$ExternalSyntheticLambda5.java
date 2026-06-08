package com.android.wm.shell.pip2.phone;

import com.android.wm.shell.pip2.phone.PipController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$IPipImpl$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ PipController.IPipImpl f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        PipController pipController = (PipController) obj;
        pipController.mPipRecentsAnimationListener = this.f$0.mPipAnimationListener;
        pipController.onPipResourceDimensionsChanged$1();
    }
}
