package com.android.wm.shell.windowdecor;

import android.util.Size;
import com.android.wm.shell.common.DisplayLayout;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DragResizeInputListener$$ExternalSyntheticLambda3 implements Supplier {
    public /* synthetic */ DragResizeInputListener f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        DragResizeInputListener dragResizeInputListener = this.f$0;
        DisplayLayout displayLayout = dragResizeInputListener.mDisplayController.getDisplayLayout(dragResizeInputListener.mDisplayId);
        return new Size(displayLayout.mWidth, displayLayout.mHeight);
    }
}
