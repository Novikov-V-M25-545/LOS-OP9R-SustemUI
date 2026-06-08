package com.android.wm.shell.desktopmode;

import android.hardware.display.DisplayManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopWallpaperActivity$displayRemovedListener$1 implements DisplayManager.DisplayListener {
    public /* synthetic */ DesktopWallpaperActivity this$0;

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        Integer num = this.this$0.initialDisplayId;
        if (num == null || i != num.intValue() || this.this$0.getDisplay().canHostTasks()) {
            return;
        }
        this.this$0.finish();
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
        Integer num = this.this$0.initialDisplayId;
        if (num != null && i == num.intValue()) {
            this.this$0.finish();
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }
}
