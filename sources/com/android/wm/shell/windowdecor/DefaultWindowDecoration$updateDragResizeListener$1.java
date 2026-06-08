package com.android.wm.shell.windowdecor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultWindowDecoration$updateDragResizeListener$1 implements Runnable {
    public /* synthetic */ DragResizeInputListener $listener;
    public /* synthetic */ DragResizeWindowGeometry $newGeometry;
    public /* synthetic */ DefaultWindowDecoration$$ExternalSyntheticLambda4 $onUpdateFinished;
    public /* synthetic */ int $touchSlop;

    @Override // java.lang.Runnable
    public final void run() {
        this.$onUpdateFinished.invoke(Boolean.valueOf(this.$listener.setGeometry(this.$newGeometry, this.$touchSlop)));
    }
}
