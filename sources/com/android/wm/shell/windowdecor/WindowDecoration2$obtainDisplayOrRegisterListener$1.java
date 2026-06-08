package com.android.wm.shell.windowdecor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowDecoration2$obtainDisplayOrRegisterListener$1 implements Runnable {
    public /* synthetic */ WindowDecoration2 this$0;

    @Override // java.lang.Runnable
    public final void run() {
        WindowDecoration2 windowDecoration2 = this.this$0;
        windowDecoration2.displayController.addDisplayWindowListener(windowDecoration2.onDisplaysChangedListener);
    }
}
