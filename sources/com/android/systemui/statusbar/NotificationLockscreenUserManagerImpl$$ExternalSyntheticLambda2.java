package com.android.systemui.statusbar;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ NotificationLockscreenUserManagerImpl f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = this.f$0;
        Boolean bool = (Boolean) obj;
        notificationLockscreenUserManagerImpl.getClass();
        if (!bool.booleanValue()) {
            notificationLockscreenUserManagerImpl.mLastLockTime.set(System.currentTimeMillis());
        }
        notificationLockscreenUserManagerImpl.mLocked.set(!bool.booleanValue());
        notificationLockscreenUserManagerImpl.notifyNotificationStateChanged();
    }
}
