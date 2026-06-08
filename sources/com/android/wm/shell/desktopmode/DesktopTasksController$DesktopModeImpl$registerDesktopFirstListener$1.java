package com.android.wm.shell.desktopmode;

import com.android.systemui.desktop.DesktopFirstRepository;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstListenerManager;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstUtilsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$DesktopModeImpl$registerDesktopFirstListener$1 implements Runnable {
    public /* synthetic */ DesktopFirstRepository $listener;
    public /* synthetic */ DesktopTasksController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        DesktopFirstListenerManager desktopFirstListenerManager = (DesktopFirstListenerManager) this.this$0.desktopFirstListenerManager.get();
        DesktopFirstRepository desktopFirstRepository = this.$listener;
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = desktopFirstListenerManager.rootTaskDisplayAreaOrganizer;
        if (desktopFirstListenerManager.listeners.add(desktopFirstRepository)) {
            for (int i : rootTaskDisplayAreaOrganizer.getDisplayIds()) {
                desktopFirstRepository._isDisplayDesktopFirst.put(Integer.valueOf(i), Boolean.valueOf(DesktopFirstUtilsKt.isDisplayDesktopFirst(rootTaskDisplayAreaOrganizer, i)));
            }
        }
    }
}
