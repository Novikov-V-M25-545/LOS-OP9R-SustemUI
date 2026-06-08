package com.android.wm.shell.windowdecor.common.viewhost;

import android.content.res.Configuration;
import android.graphics.Region;
import android.view.SurfaceControl;
import android.view.View;
import android.view.WindowManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface WindowDecorViewHost {
    int getDisplayId();

    SurfaceControl getSurfaceControl();

    void release(SurfaceControl.Transaction transaction);

    void reset();

    void updateView(View view, WindowManager.LayoutParams layoutParams, Configuration configuration, Region region, SurfaceControl.Transaction transaction);

    void updateViewAsync(View view, WindowManager.LayoutParams layoutParams, Configuration configuration, Region region);
}
