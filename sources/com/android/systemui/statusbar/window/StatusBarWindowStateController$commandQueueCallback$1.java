package com.android.systemui.statusbar.window;

import com.android.systemui.statusbar.CommandQueue;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarWindowStateController$commandQueueCallback$1 implements CommandQueue.Callbacks {
    public /* synthetic */ StatusBarWindowStateController this$0;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setWindowState(int i, int i2, int i3) {
        StatusBarWindowStateController statusBarWindowStateController = this.this$0;
        if (i == statusBarWindowStateController.thisDisplayId && i2 == 1 && statusBarWindowStateController.windowState != i3) {
            statusBarWindowStateController.windowState = i3;
            Iterator it = statusBarWindowStateController.listeners.iterator();
            while (it.hasNext()) {
                ((StatusBarWindowStateListener) it.next()).onStatusBarWindowStateChanged(i3);
            }
        }
    }
}
