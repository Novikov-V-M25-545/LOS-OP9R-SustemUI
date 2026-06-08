package com.android.wm.shell.common;

import android.view.IDisplayChangeWindowCallback;
import android.window.DisplayAreaInfo;
import com.android.wm.shell.common.DisplayChangeController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DisplayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DisplayChangeController.DisplayChangeWindowControllerImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ DisplayAreaInfo f$4;
    public /* synthetic */ IDisplayChangeWindowCallback f$5;

    @Override // java.lang.Runnable
    public final void run() {
        DisplayChangeController.DisplayChangeWindowControllerImpl displayChangeWindowControllerImpl = this.f$0;
        DisplayChangeController.this.onDisplayChange(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5);
    }
}
