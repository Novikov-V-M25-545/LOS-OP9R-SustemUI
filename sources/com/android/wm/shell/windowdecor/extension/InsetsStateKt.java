package com.android.wm.shell.windowdecor.extension;

import android.view.InsetsSource;
import android.view.InsetsState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class InsetsStateKt {
    public static final boolean isVisible(int i, InsetsState insetsState) {
        int iSourceSize = insetsState.sourceSize();
        for (int i2 = 0; i2 < iSourceSize; i2++) {
            InsetsSource insetsSourceSourceAt = insetsState.sourceAt(i2);
            if (insetsSourceSourceAt.getType() == i) {
                return insetsSourceSourceAt.isVisible();
            }
        }
        return false;
    }
}
