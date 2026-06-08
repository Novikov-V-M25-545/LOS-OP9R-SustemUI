package com.android.systemui.statusbar.notification.collection.inflation;

import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifUiAdjustmentProvider$notifStateChangedListener$1 implements NotificationLockscreenUserManager.NotificationStateChangedListener {
    public /* synthetic */ NotifUiAdjustmentProvider this$0;

    @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.NotificationStateChangedListener
    public final void onNotificationStateChanged() {
        Iterator<E> it = this.this$0.dirtyListeners.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}
