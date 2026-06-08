package com.android.wm.shell.common;

import android.view.InsetsSourceControl;
import android.view.InsetsState;
import com.android.wm.shell.common.DisplayInsetsController;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ DisplayInsetsController.PerDisplay.DisplayWindowInsetsControllerImpl f$0;
    public /* synthetic */ InsetsState f$1;
    public /* synthetic */ InsetsSourceControl[] f$2;

    @Override // java.lang.Runnable
    public final void run() {
        DisplayInsetsController.PerDisplay.DisplayWindowInsetsControllerImpl displayWindowInsetsControllerImpl = this.f$0;
        InsetsState insetsState = this.f$1;
        InsetsSourceControl[] insetsSourceControlArr = this.f$2;
        DisplayInsetsController.PerDisplay perDisplay = DisplayInsetsController.PerDisplay.this;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) perDisplay.this$0.mListeners.get(perDisplay.mDisplayId);
        if (copyOnWriteArrayList == null) {
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((DisplayInsetsController.OnInsetsChangedListener) it.next()).insetsControlChanged(insetsState, insetsSourceControlArr);
        }
    }
}
