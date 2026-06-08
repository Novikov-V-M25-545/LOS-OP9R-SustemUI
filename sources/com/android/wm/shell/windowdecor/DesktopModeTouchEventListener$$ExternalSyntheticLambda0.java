package com.android.wm.shell.windowdecor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeTouchEventListener$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DesktopModeTouchEventListener f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ WindowDecorationWrapper f$2;

    @Override // java.lang.Runnable
    public final void run() {
        DesktopModeTouchEventListener desktopModeTouchEventListener = this.f$0;
        String str = this.f$1;
        WindowDecorationWrapper windowDecorationWrapper = this.f$2;
        desktopModeTouchEventListener.logD("handleNonFreeformMotionEvent(%s) drag interrupted", str);
        desktopModeTouchEventListener.mDragInterrupted = true;
        desktopModeTouchEventListener.setIsDragging(windowDecorationWrapper, false);
    }
}
