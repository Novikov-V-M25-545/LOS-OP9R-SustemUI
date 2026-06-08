package com.android.wm.shell.windowdecor.additionalviewcontainer;

import android.view.SurfaceControl;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AdditionalViewContainer {
    public abstract View getView();

    public abstract void releaseView();

    public abstract void setPosition(SurfaceControl.Transaction transaction, float f, float f2);
}
