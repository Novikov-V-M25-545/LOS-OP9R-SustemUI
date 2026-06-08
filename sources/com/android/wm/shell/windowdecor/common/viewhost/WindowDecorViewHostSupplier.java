package com.android.wm.shell.windowdecor.common.viewhost;

import android.content.Context;
import android.view.Display;
import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface WindowDecorViewHostSupplier {
    WindowDecorViewHost acquire(Context context, Display display);

    void release(WindowDecorViewHost windowDecorViewHost, SurfaceControl.Transaction transaction);
}
