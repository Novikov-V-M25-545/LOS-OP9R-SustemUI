package com.android.systemui.biometrics;

import android.hardware.display.DisplayManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UdfpsHelper$displayListener$1 implements DisplayManager.DisplayListener {
    public /* synthetic */ UdfpsHelper this$0;

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        if (i == 0) {
            this.this$0.brightnessToAlpha();
            UdfpsHelper udfpsHelper = this.this$0;
            udfpsHelper.windowManager.updateViewLayout(udfpsHelper.view, udfpsHelper.dimLayoutParams);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
