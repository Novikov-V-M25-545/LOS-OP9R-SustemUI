package com.android.wm.shell.windowdecor.viewholder;

import com.android.systemui.statusbar.layout.ui.viewmodel.AppHandlesViewModel$_appHandleBounds$1$listener$1;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHandleNotifier$addListener$1 implements Runnable {
    public /* synthetic */ Object $handlesToNotify;
    public /* synthetic */ AppHandlesViewModel$_appHandleBounds$1$listener$1 $listener;
    public final /* synthetic */ int $r8$classId;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.$listener.onAppHandlesUpdated((Map) this.$handlesToNotify);
                break;
            case 1:
                this.$listener.onAppHandlesUpdated((Map) this.$handlesToNotify);
                break;
            default:
                AppHandleNotifier appHandleNotifier = (AppHandleNotifier) this.$handlesToNotify;
                appHandleNotifier.listeners.remove(this.$listener);
                break;
        }
    }
}
