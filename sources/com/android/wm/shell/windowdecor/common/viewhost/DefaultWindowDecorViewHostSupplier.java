package com.android.wm.shell.windowdecor.common.viewhost;

import android.content.Context;
import android.view.Display;
import android.view.SurfaceControl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultWindowDecorViewHostSupplier implements WindowDecorViewHostSupplier {
    public CoroutineScope mainScope;

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier
    public final WindowDecorViewHost acquire(Context context, Display display) {
        return new DefaultWindowDecorViewHost(context, this.mainScope, display, new SurfaceControlViewHostAdapter(context, display));
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier
    public final void release(WindowDecorViewHost windowDecorViewHost, SurfaceControl.Transaction transaction) {
        windowDecorViewHost.release(transaction);
    }
}
