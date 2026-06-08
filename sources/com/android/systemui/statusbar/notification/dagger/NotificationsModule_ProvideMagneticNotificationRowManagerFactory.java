package com.android.systemui.statusbar.notification.dagger;

import com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManagerImpl;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationsModule_ProvideMagneticNotificationRowManagerFactory implements Provider {
    public static MagneticNotificationRowManagerImpl provideMagneticNotificationRowManager(Provider provider) {
        MagneticNotificationRowManagerImpl magneticNotificationRowManagerImpl = (MagneticNotificationRowManagerImpl) provider.get();
        magneticNotificationRowManagerImpl.getClass();
        return magneticNotificationRowManagerImpl;
    }
}
