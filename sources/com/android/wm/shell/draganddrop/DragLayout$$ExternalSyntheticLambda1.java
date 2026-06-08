package com.android.wm.shell.draganddrop;

import android.view.DragEvent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DragLayout$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ DragLayout f$0;
    public /* synthetic */ Runnable f$1;
    public /* synthetic */ DragEvent f$2;

    @Override // java.lang.Runnable
    public final void run() {
        DragLayout dragLayout = this.f$0;
        Runnable runnable = this.f$1;
        DragEvent dragEvent = this.f$2;
        dragLayout.getClass();
        if (runnable != null) {
            runnable.run();
        }
        int action = dragEvent.getAction();
        if (action == 3 || action == 4) {
            dragLayout.mSession = null;
        }
    }
}
