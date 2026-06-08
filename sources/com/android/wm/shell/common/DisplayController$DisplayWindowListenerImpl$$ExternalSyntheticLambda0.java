package com.android.wm.shell.common;

import com.android.wm.shell.common.DisplayController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DisplayController.DisplayWindowListenerImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        DisplayController.DisplayWindowListenerImpl displayWindowListenerImpl = this.f$0;
        int i = this.f$1;
        boolean z = this.f$2;
        DisplayController displayController = DisplayController.this;
        synchronized (displayController.mDisplays) {
            try {
                DisplayController.DisplayRecord displayRecord = (DisplayController.DisplayRecord) displayController.mDisplays.get(i);
                if (displayRecord != null) {
                    displayRecord.mAnimationsDisabled = z;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
