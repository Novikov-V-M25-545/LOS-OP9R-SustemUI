package com.android.wm.shell.common;

import android.util.Slog;
import com.android.wm.shell.common.DisplayController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ DisplayController.DisplayWindowListenerImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        DisplayController.DisplayWindowListenerImpl displayWindowListenerImpl = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        DisplayController displayController = DisplayController.this;
        synchronized (displayController.mDisplays) {
            try {
                if (displayController.mDisplays.get(i) != null && displayController.mDisplayManager.getDisplay(i) != null) {
                    for (int size = displayController.mDisplayChangedListeners.size() - 1; size >= 0; size--) {
                        ((DisplayController.OnDisplaysChangedListener) displayController.mDisplayChangedListeners.get(size)).onFixedRotationStarted(i2);
                    }
                    return;
                }
                Slog.w("DisplayController", "Skipping onFixedRotationStarted on unknown display, displayId=" + i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
