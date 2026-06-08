package com.android.wm.shell.windowdecor.additionalviewcontainer;

import android.view.SurfaceControl;
import android.view.View;
import android.view.WindowManager;
import com.android.wm.shell.windowdecor.WindowManagerWrapper;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AdditionalSystemViewContainer extends AdditionalViewContainer {
    public final WindowManager.LayoutParams lp;
    public final View view;
    public final WindowManagerWrapper windowManagerWrapper;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
    }

    public AdditionalSystemViewContainer(WindowManagerWrapper windowManagerWrapper, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, View view) {
        this.windowManagerWrapper = windowManagerWrapper;
        this.view = view;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i4, i5, i2, i3, 2041, i6, -2);
        layoutParams.setTitle("Additional view container of Task=" + i);
        layoutParams.gravity = 51;
        layoutParams.setTrustedOverlay();
        layoutParams.forciblyShownTypes = i7;
        if (z) {
            layoutParams.setFitInsetsTypes(0);
            layoutParams.layoutInDisplayCutoutMode = 3;
        }
        this.lp = layoutParams;
        windowManagerWrapper.windowManager.addView(view, layoutParams);
    }

    @Override // com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewContainer
    public final View getView() {
        return this.view;
    }

    @Override // com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewContainer
    public final void releaseView() {
        this.windowManagerWrapper.windowManager.removeViewImmediate(this.view);
    }

    @Override // com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewContainer
    public final void setPosition(SurfaceControl.Transaction transaction, float f, float f2) {
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.view.getLayoutParams();
        layoutParams.x = (int) f;
        layoutParams.y = (int) f2;
        this.windowManagerWrapper.windowManager.updateViewLayout(this.view, layoutParams);
    }

    public /* synthetic */ AdditionalSystemViewContainer(WindowManagerWrapper windowManagerWrapper, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, View view, int i8) {
        this(windowManagerWrapper, i, i2, i3, i4, i5, i6, (i8 & 128) != 0 ? 0 : i7, (i8 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? false : z, view);
    }
}
