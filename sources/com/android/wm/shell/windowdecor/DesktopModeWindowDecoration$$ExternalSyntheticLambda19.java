package com.android.wm.shell.windowdecor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeWindowDecoration$$ExternalSyntheticLambda19 implements Runnable {
    public /* synthetic */ DesktopModeWindowDecoration$$ExternalSyntheticLambda3 f$0;
    public /* synthetic */ DragResizeInputListener f$1;
    public /* synthetic */ DragResizeWindowGeometry f$2;
    public /* synthetic */ int f$3;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.accept(Boolean.valueOf(this.f$1.setGeometry(this.f$2, this.f$3)));
    }
}
