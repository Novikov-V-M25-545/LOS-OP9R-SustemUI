package com.android.systemui.statusbar.notification;

import android.util.ArraySet;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DynamicPrivacyController_Factory implements Provider {
    public static DynamicPrivacyController newInstance(NotificationLockscreenUserManager notificationLockscreenUserManager, KeyguardStateController keyguardStateController, StatusBarStateController statusBarStateController) {
        DynamicPrivacyController dynamicPrivacyController = new DynamicPrivacyController();
        dynamicPrivacyController.mListeners = new ArraySet();
        dynamicPrivacyController.mLockscreenUserManager = notificationLockscreenUserManager;
        dynamicPrivacyController.mStateController = statusBarStateController;
        dynamicPrivacyController.mKeyguardStateController = keyguardStateController;
        ((KeyguardStateControllerImpl) keyguardStateController).addCallback(dynamicPrivacyController);
        dynamicPrivacyController.mLastDynamicUnlocked = dynamicPrivacyController.isDynamicallyUnlocked();
        VarHandle.storeStoreFence();
        return dynamicPrivacyController;
    }
}
