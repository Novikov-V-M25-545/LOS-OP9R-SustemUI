package com.android.wm.shell.windowdecor.common.viewhost;

import android.graphics.Region;
import android.view.SurfaceControlViewHost;
import android.view.WindowlessWindowManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowDecorWindowlessWindowManager extends WindowlessWindowManager {
    public final void setTouchRegion(SurfaceControlViewHost surfaceControlViewHost, Region region) {
        setTouchRegion(surfaceControlViewHost.getWindowToken().asBinder(), region);
    }
}
