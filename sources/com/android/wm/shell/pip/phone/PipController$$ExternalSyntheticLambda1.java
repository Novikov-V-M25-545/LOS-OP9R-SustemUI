package com.android.wm.shell.pip.phone;

import java.util.function.IntConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda1 implements IntConsumer {
    public /* synthetic */ PipController f$0;

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        PipController pipController = this.f$0;
        pipController.mPipDisplayLayoutState.setDisplayId(i);
        pipController.onDisplayChanged(pipController.mDisplayController.getDisplayLayout(i), false);
    }
}
