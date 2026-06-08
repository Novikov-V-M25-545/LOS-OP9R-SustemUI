package com.android.systemui.statusbar;

import android.content.pm.UserInfo;
import android.os.UserHandle;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = (NotificationLockscreenUserManagerImpl) obj;
                List users = notificationLockscreenUserManagerImpl.mUserManager.getUsers();
                for (int size = users.size() - 1; size >= 0; size--) {
                    int i2 = ((UserInfo) users.get(size)).id;
                    notificationLockscreenUserManagerImpl.mLockscreenSettingsObserver.onChange(false, notificationLockscreenUserManagerImpl.mLockScreenUris, 0, UserHandle.of(i2));
                    notificationLockscreenUserManagerImpl.updateDpcSettings(i2);
                    notificationLockscreenUserManagerImpl.mKeyguardAllowingNotifications = notificationLockscreenUserManagerImpl.mKeyguardManager.getPrivateNotificationsAllowed();
                }
                break;
            case 1:
                NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl2 = (NotificationLockscreenUserManagerImpl) obj;
                Iterator it = notificationLockscreenUserManagerImpl2.mListeners.iterator();
                while (it.hasNext()) {
                    ((NotificationLockscreenUserManager.UserChangedListener) it.next()).onCurrentProfilesChanged(notificationLockscreenUserManagerImpl2.mCurrentProfiles);
                }
                break;
            default:
                ((NotificationLockscreenUserManager.NotificationStateChangedListener) obj).onNotificationStateChanged();
                break;
        }
    }
}
