package com.android.wm.shell.windowdecor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CaptionWindowDecoration$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ CaptionWindowDecoration f$0;
    public /* synthetic */ DragResizeWindowGeometry f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        CaptionWindowDecoration captionWindowDecoration = this.f$0;
        captionWindowDecoration.mDragResizeListener.setGeometry(this.f$1, this.f$2);
    }
}
