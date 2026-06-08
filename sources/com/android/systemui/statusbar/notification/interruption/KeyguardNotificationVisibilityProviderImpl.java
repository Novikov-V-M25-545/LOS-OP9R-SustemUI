package com.android.systemui.statusbar.notification.interruption;

import android.app.NotificationChannel;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.provider.Settings;
import android.util.IndentingPrintWriter;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.CoreStartable;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.ListenerSet;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.GlobalSettingsImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SecureSettingsImpl;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyguardNotificationVisibilityProviderImpl implements CoreStartable {
    public final GlobalSettings globalSettings;
    public final Handler handler;
    public boolean hideSilentNotificationsOnLockscreen;
    public final HighPriorityProvider highPriorityProvider;
    public final KeyguardStateController keyguardStateController;
    public final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public final KeyguardNotificationVisibilityProviderImpl$keyguardUpdateMonitorCallback$1 keyguardUpdateMonitorCallback;
    public final NotificationLockscreenUserManager lockscreenUserManager;
    public final ListenerSet onStateChangedListeners;
    public final Lazy secureLockDeviceInteractor;
    public final SecureSettings secureSettings;
    public final Uri showSilentNotifsUri;
    public final StatusBarStateControllerImpl statusBarStateController;
    public final UserTracker userTracker;
    public final KeyguardNotificationVisibilityProviderImpl$userTrackerCallback$1 userTrackerCallback;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.interruption.KeyguardNotificationVisibilityProviderImpl$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ KeyguardNotificationVisibilityProviderImpl this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            KeyguardNotificationVisibilityProviderImpl.access$notifyStateChanged(this.this$0, "onKeyguardShowingChanged");
        }

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onUnlockedChanged() {
            KeyguardNotificationVisibilityProviderImpl.access$notifyStateChanged(this.this$0, "onUnlockedChanged");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.interruption.KeyguardNotificationVisibilityProviderImpl$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements StatusBarStateController.StateListener {
        public /* synthetic */ KeyguardNotificationVisibilityProviderImpl this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            KeyguardNotificationVisibilityProviderImpl.access$notifyStateChanged(this.this$0, "onStatusBarStateChanged");
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onUpcomingStateChanged(int i) {
            KeyguardNotificationVisibilityProviderImpl.access$notifyStateChanged(this.this$0, "onStatusBarUpcomingStateChanged");
        }
    }

    public KeyguardNotificationVisibilityProviderImpl(Handler handler, KeyguardStateController keyguardStateController, NotificationLockscreenUserManager notificationLockscreenUserManager, KeyguardUpdateMonitor keyguardUpdateMonitor, HighPriorityProvider highPriorityProvider, StatusBarStateControllerImpl statusBarStateControllerImpl, UserTracker userTracker, SecureSettings secureSettings, GlobalSettings globalSettings, Lazy lazy) {
        this.handler = handler;
        this.keyguardStateController = keyguardStateController;
        this.lockscreenUserManager = notificationLockscreenUserManager;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.highPriorityProvider = highPriorityProvider;
        this.statusBarStateController = statusBarStateControllerImpl;
        this.userTracker = userTracker;
        this.secureSettings = secureSettings;
        this.globalSettings = globalSettings;
        this.secureLockDeviceInteractor = lazy;
        ((SecureSettingsImpl) secureSettings).getClass();
        this.showSilentNotifsUri = Settings.Secure.getUriFor("lock_screen_show_silent_notifications");
        this.onStateChangedListeners = new ListenerSet();
        KeyguardNotificationVisibilityProviderImpl$userTrackerCallback$1 keyguardNotificationVisibilityProviderImpl$userTrackerCallback$1 = new KeyguardNotificationVisibilityProviderImpl$userTrackerCallback$1();
        keyguardNotificationVisibilityProviderImpl$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = keyguardNotificationVisibilityProviderImpl$userTrackerCallback$1;
        KeyguardNotificationVisibilityProviderImpl$keyguardUpdateMonitorCallback$1 keyguardNotificationVisibilityProviderImpl$keyguardUpdateMonitorCallback$1 = new KeyguardNotificationVisibilityProviderImpl$keyguardUpdateMonitorCallback$1();
        keyguardNotificationVisibilityProviderImpl$keyguardUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardUpdateMonitorCallback = keyguardNotificationVisibilityProviderImpl$keyguardUpdateMonitorCallback$1;
    }

    public static final void access$notifyStateChanged(KeyguardNotificationVisibilityProviderImpl keyguardNotificationVisibilityProviderImpl, String str) {
        Iterator it = keyguardNotificationVisibilityProviderImpl.onStateChangedListeners.listeners.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(str);
        }
    }

    public static final boolean userSettingsDisallowNotification$disallowForUser(KeyguardNotificationVisibilityProviderImpl keyguardNotificationVisibilityProviderImpl, NotificationEntry notificationEntry, int i) {
        KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardNotificationVisibilityProviderImpl.keyguardUpdateMonitor;
        NotificationLockscreenUserManager notificationLockscreenUserManager = keyguardNotificationVisibilityProviderImpl.lockscreenUserManager;
        if (keyguardUpdateMonitor.isUserInLockdown(i)) {
            return true;
        }
        if (!((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager).isLockscreenPublicMode(i)) {
            return false;
        }
        NotificationChannel channel = notificationEntry.mRanking.getChannel();
        return (channel != null && channel.getLockscreenVisibility() == -1) || !((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager).userAllowsNotificationsInPublic(i);
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isLockedOrLocking", Boolean.valueOf(isLockedOrLocking()));
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "keyguardStateController.isShowing", Boolean.valueOf(((KeyguardStateControllerImpl) this.keyguardStateController).mShowing));
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "statusBarStateController.currentOrUpcomingState", Integer.valueOf(this.statusBarStateController.mUpcomingState));
            indentingPrintWriterAsIndenting.decreaseIndent();
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "hideSilentNotificationsOnLockscreen", Boolean.valueOf(this.hideSilentNotificationsOnLockscreen));
        } catch (Throwable th) {
            indentingPrintWriterAsIndenting.decreaseIndent();
            throw th;
        }
    }

    public final boolean isLockedOrLocking() {
        return ((KeyguardStateControllerImpl) this.keyguardStateController).mShowing || this.statusBarStateController.mUpcomingState == 1;
    }

    public final void readShowSilentNotificationSetting() {
        this.hideSilentNotificationsOnLockscreen = !this.secureSettings.getBoolForUser(-2, "lock_screen_show_silent_notifications", false);
    }

    public final boolean shouldHideNotification(NotificationEntry notificationEntry) {
        if (isLockedOrLocking()) {
            NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = (NotificationLockscreenUserManagerImpl) this.lockscreenUserManager;
            if (notificationLockscreenUserManagerImpl.mShowLockscreenNotifications && !((Boolean) ((SecureLockDeviceInteractor) this.secureLockDeviceInteractor.get()).isSecureLockDeviceEnabled.$$delegate_0.getValue()).booleanValue()) {
                int i = notificationLockscreenUserManagerImpl.mCurrentUserId;
                int identifier = notificationEntry.mSbn.getUser().getIdentifier();
                if (!(userSettingsDisallowNotification$disallowForUser(this, notificationEntry, i) ? true : (identifier == -1 || identifier == i) ? false : userSettingsDisallowNotification$disallowForUser(this, notificationEntry, identifier)) && notificationEntry.mSbn.getNotification().visibility != -1) {
                    if (!this.highPriorityProvider.isHighPriority(notificationEntry, false) && (notificationEntry.mRanking.isAmbient() || this.hideSilentNotificationsOnLockscreen)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        readShowSilentNotificationSetting();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        ((KeyguardStateControllerImpl) this.keyguardStateController).addCallback(anonymousClass1);
        this.keyguardUpdateMonitor.registerCallback(this.keyguardUpdateMonitorCallback);
        final Handler handler = this.handler;
        ContentObserver contentObserver = new ContentObserver(handler) { // from class: com.android.systemui.statusbar.notification.interruption.KeyguardNotificationVisibilityProviderImpl$start$settingsObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                if (Intrinsics.areEqual(uri, this.this$0.showSilentNotifsUri)) {
                    this.this$0.readShowSilentNotificationSetting();
                }
                if (this.this$0.isLockedOrLocking()) {
                    KeyguardNotificationVisibilityProviderImpl.access$notifyStateChanged(this.this$0, "Settings " + uri + " changed");
                }
            }
        };
        SecureSettings secureSettings = this.secureSettings;
        secureSettings.registerContentObserverForUserSync("lock_screen_show_notifications", contentObserver, -1);
        secureSettings.registerContentObserverForUserSync("lock_screen_allow_private_notifications", true, contentObserver, -1);
        GlobalSettings globalSettings = this.globalSettings;
        globalSettings.registerContentObserverSync(((GlobalSettingsImpl) globalSettings).getUriFor("zen_mode"), contentObserver);
        secureSettings.registerContentObserverForUserSync("lock_screen_show_silent_notifications", contentObserver, -1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarStateController.addCallback((StatusBarStateController.StateListener) anonymousClass2);
        ((UserTrackerImpl) this.userTracker).addCallback(this.userTrackerCallback, new HandlerExecutor(handler));
    }
}
