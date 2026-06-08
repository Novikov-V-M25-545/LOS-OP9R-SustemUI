package com.android.wm.shell.common;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Slog;
import android.view.Display;
import com.android.wm.shell.common.DisplayController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda7 implements Runnable {
    public /* synthetic */ DisplayController.DisplayWindowListenerImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Configuration f$2;

    @Override // java.lang.Runnable
    public final void run() {
        DisplayController.DisplayWindowListenerImpl displayWindowListenerImpl = this.f$0;
        int i = this.f$1;
        Configuration configuration = this.f$2;
        DisplayController displayController = DisplayController.this;
        synchronized (displayController.mDisplays) {
            try {
                DisplayController.DisplayRecord displayRecord = (DisplayController.DisplayRecord) displayController.mDisplays.get(i);
                if (displayRecord == null) {
                    Slog.w("DisplayController", "Skipping Display Configuration change on non-added display.");
                    return;
                }
                Display display = displayController.mDisplayManager.getDisplay(i);
                if (display == null) {
                    Slog.w("DisplayController", "Skipping Display Configuration change on invalid display. It may have been removed.");
                    return;
                }
                Context contextCreateDisplayContext = i == 0 ? displayController.mContext : displayController.mContext.createDisplayContext(display);
                DisplayLayout displayLayout = displayRecord.mDisplayLayout;
                Context contextCreateConfigurationContext = contextCreateDisplayContext.createConfigurationContext(configuration);
                displayRecord.setDisplayLayout(contextCreateConfigurationContext, displayRecord.createLayout(contextCreateConfigurationContext, display));
                for (int i2 = 0; i2 < displayController.mDisplayChangedListeners.size(); i2++) {
                    ((DisplayController.OnDisplaysChangedListener) displayController.mDisplayChangedListeners.get(i2)).onDisplayConfigurationChanged(i, configuration, displayLayout);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
