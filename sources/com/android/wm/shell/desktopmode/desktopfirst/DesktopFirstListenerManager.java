package com.android.wm.shell.desktopmode.desktopfirst;

import android.util.ArrayMap;
import android.util.ArraySet;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopFirstListenerManager implements DisplayController.OnDisplaysChangedListener {
    public DisplayController displayController;
    public ArraySet listeners;
    public ArrayMap notifiedIsDesktopFirstByDisplayId;
    public DesktopFirstListenerManager$rootTaskDisplayAreaListener$1 rootTaskDisplayAreaListener;
    public RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstListenerManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ DesktopFirstListenerManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            DesktopFirstListenerManager desktopFirstListenerManager = this.this$0;
            desktopFirstListenerManager.displayController.addDisplayWindowListener(desktopFirstListenerManager);
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayAdded(int i) {
        this.rootTaskDisplayAreaOrganizer.registerListener(i, this.rootTaskDisplayAreaListener);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayRemoved(int i) {
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.rootTaskDisplayAreaOrganizer;
        DesktopFirstListenerManager$rootTaskDisplayAreaListener$1 desktopFirstListenerManager$rootTaskDisplayAreaListener$1 = this.rootTaskDisplayAreaListener;
        ArrayList arrayList = (ArrayList) rootTaskDisplayAreaOrganizer.mListeners.get(i);
        if (arrayList != null) {
            arrayList.remove(desktopFirstListenerManager$rootTaskDisplayAreaListener$1);
        }
    }
}
