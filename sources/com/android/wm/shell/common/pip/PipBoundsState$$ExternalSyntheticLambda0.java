package com.android.wm.shell.common.pip;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipBoundsState$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ PipBoundsState f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.mBoundsScale = Math.min(r1.mBounds.width() / r1.mMaxSize.x, 1.0f);
    }
}
