package com.android.systemui.clipboardoverlay;

import android.view.ViewTreeObserver;
import android.view.WindowInsets;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClipboardOverlayWindow$$ExternalSyntheticLambda1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ ClipboardOverlayWindow f$0;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ClipboardOverlayWindow clipboardOverlayWindow = this.f$0;
        WindowInsets windowInsets = clipboardOverlayWindow.mWindowManager.getCurrentWindowMetrics().getWindowInsets();
        boolean zIsVisible = windowInsets.isVisible(WindowInsets.Type.ime());
        if (zIsVisible != clipboardOverlayWindow.mKeyboardVisible) {
            clipboardOverlayWindow.mKeyboardVisible = zIsVisible;
            clipboardOverlayWindow.mOnKeyboardChangeListener.accept(windowInsets, Integer.valueOf(clipboardOverlayWindow.mOrientation));
        }
    }
}
