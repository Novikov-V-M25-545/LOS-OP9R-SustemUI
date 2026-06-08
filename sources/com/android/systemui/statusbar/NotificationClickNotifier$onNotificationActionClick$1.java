package com.android.systemui.statusbar;

import android.app.Notification;
import android.os.RemoteException;
import com.android.internal.statusbar.NotificationVisibility;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationClickNotifier$onNotificationActionClick$1 implements Runnable {
    public /* synthetic */ Notification.Action $action;
    public /* synthetic */ int $actionIndex;
    public /* synthetic */ boolean $generatedByAssistant;
    public /* synthetic */ String $key;
    public /* synthetic */ NotificationVisibility $visibility;
    public /* synthetic */ NotificationClickNotifier this$0;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.this$0.barService.onNotificationActionClick(this.$key, this.$actionIndex, this.$action, this.$visibility, this.$generatedByAssistant);
        } catch (RemoteException unused) {
        }
        NotificationClickNotifier notificationClickNotifier = this.this$0;
        String str = this.$key;
        Iterator it = notificationClickNotifier.listeners.iterator();
        while (it.hasNext()) {
            ((NotificationInteractionTracker) it.next()).interactions.put(str, Boolean.TRUE);
        }
    }
}
