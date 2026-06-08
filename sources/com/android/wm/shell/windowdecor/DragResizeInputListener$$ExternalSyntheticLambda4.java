package com.android.wm.shell.windowdecor;

import android.graphics.Region;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DragResizeInputListener$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ DragResizeInputListener f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.updateSinkInputChannel((Region) obj);
    }
}
