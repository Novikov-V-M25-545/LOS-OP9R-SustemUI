package com.android.wm.shell.common;

import android.util.ArraySet;
import android.util.Slog;
import com.android.wm.shell.common.DisplayController;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ DisplayController.DisplayWindowListenerImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ List f$2;
    public /* synthetic */ List f$3;

    @Override // java.lang.Runnable
    public final void run() {
        DisplayController.DisplayWindowListenerImpl displayWindowListenerImpl = this.f$0;
        int i = this.f$1;
        List list = this.f$2;
        List list2 = this.f$3;
        DisplayController displayController = DisplayController.this;
        ArraySet arraySet = new ArraySet(list);
        ArraySet arraySet2 = new ArraySet(list2);
        synchronized (displayController.mDisplays) {
            try {
                if (displayController.mDisplays.get(i) != null && displayController.mDisplayManager.getDisplay(i) != null) {
                    for (int size = displayController.mDisplayChangedListeners.size() - 1; size >= 0; size--) {
                        ((DisplayController.OnDisplaysChangedListener) displayController.mDisplayChangedListeners.get(size)).onKeepClearAreasChanged(i, arraySet, arraySet2);
                    }
                    return;
                }
                Slog.w("DisplayController", "Skipping onKeepClearAreasChanged on unknown display, displayId=" + i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
