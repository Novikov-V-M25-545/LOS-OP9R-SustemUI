package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarHeadsUpChangeListener_Factory implements Provider {
    public static StatusBarHeadsUpChangeListener newInstance(NotificationShadeWindowController notificationShadeWindowController, StatusBarWindowControllerStore statusBarWindowControllerStore, ShadeViewController shadeViewController, PanelExpansionInteractor panelExpansionInteractor, NotificationStackScrollLayoutController notificationStackScrollLayoutController, KeyguardBypassController keyguardBypassController, HeadsUpManager headsUpManager, StatusBarStateController statusBarStateController, NotificationRemoteInputManager notificationRemoteInputManager) {
        StatusBarHeadsUpChangeListener statusBarHeadsUpChangeListener = new StatusBarHeadsUpChangeListener();
        statusBarHeadsUpChangeListener.mNotificationShadeWindowController = notificationShadeWindowController;
        statusBarHeadsUpChangeListener.mStatusBarWindowControllerStore = statusBarWindowControllerStore;
        statusBarHeadsUpChangeListener.mShadeViewController = shadeViewController;
        statusBarHeadsUpChangeListener.mPanelExpansionInteractor = panelExpansionInteractor;
        statusBarHeadsUpChangeListener.mNsslController = notificationStackScrollLayoutController;
        statusBarHeadsUpChangeListener.mKeyguardBypassController = keyguardBypassController;
        statusBarHeadsUpChangeListener.mHeadsUpManager = headsUpManager;
        statusBarHeadsUpChangeListener.mStatusBarStateController = statusBarStateController;
        statusBarHeadsUpChangeListener.mNotificationRemoteInputManager = notificationRemoteInputManager;
        VarHandle.storeStoreFence();
        return statusBarHeadsUpChangeListener;
    }
}
