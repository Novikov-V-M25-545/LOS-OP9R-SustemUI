package com.android.systemui.clipboardoverlay;

import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClipboardOverlayWindow$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ClipboardOverlayWindow f$0;

    @Override // java.lang.Runnable
    public final void run() {
        ClipboardOverlayWindow clipboardOverlayWindow = this.f$0;
        clipboardOverlayWindow.mKeyboardVisible = clipboardOverlayWindow.mWindowManager.getCurrentWindowMetrics().getWindowInsets().isVisible(WindowInsets.Type.ime());
        ViewTreeObserver viewTreeObserver = clipboardOverlayWindow.peekDecorView().getViewTreeObserver();
        ClipboardOverlayWindow$$ExternalSyntheticLambda1 clipboardOverlayWindow$$ExternalSyntheticLambda1 = new ClipboardOverlayWindow$$ExternalSyntheticLambda1();
        clipboardOverlayWindow$$ExternalSyntheticLambda1.f$0 = clipboardOverlayWindow;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnGlobalLayoutListener(clipboardOverlayWindow$$ExternalSyntheticLambda1);
        clipboardOverlayWindow.peekDecorView().getViewRootImpl().setActivityConfigCallback(clipboardOverlayWindow);
    }
}
