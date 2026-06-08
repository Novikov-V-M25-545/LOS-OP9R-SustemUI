package com.android.wm.shell.common;

import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SurfaceUtils {
    public static SurfaceControl makeColorLayer(SurfaceControl surfaceControl, String str) {
        return new SurfaceControl.Builder().setParent(surfaceControl).setColorLayer().setName(str).setCallsite("SurfaceUtils.makeColorLayer").build();
    }
}
