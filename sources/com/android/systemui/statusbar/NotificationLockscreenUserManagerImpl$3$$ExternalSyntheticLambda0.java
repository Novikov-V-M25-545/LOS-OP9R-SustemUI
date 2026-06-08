package com.android.systemui.statusbar;

import android.os.UserHandle;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationLockscreenUserManagerImpl$3$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NotificationLockscreenUserManagerImpl.AnonymousClass1 f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationLockscreenUserManagerImpl.AnonymousClass1 anonymousClass1 = this.f$0;
        int i = this.f$1;
        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = anonymousClass1.this$0;
        notificationLockscreenUserManagerImpl.mLockscreenSettingsObserver.onChange(false, notificationLockscreenUserManagerImpl.mLockScreenUris, 0, UserHandle.of(i));
        notificationLockscreenUserManagerImpl.updateDpcSettings(i);
        notificationLockscreenUserManagerImpl.mKeyguardAllowingNotifications = notificationLockscreenUserManagerImpl.mKeyguardManager.getPrivateNotificationsAllowed();
    }
}
