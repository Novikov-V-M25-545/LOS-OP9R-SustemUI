package com.android.systemui.statusbar.notification.collection.coordinator;

import android.os.Trace;
import android.util.Log;
import com.android.internal.widget.MessagingGroup;
import com.android.internal.widget.MessagingMessage;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.notification.ColorUpdateLogger;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.row.NotificationGutsManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewConfigCoordinator implements Coordinator, ConfigurationController.ConfigurationListener {
    public static final boolean DEBUG = Log.isLoggable("ViewConfigCoordinator", 3);
    public ColorUpdateLogger colorUpdateLogger;
    public ConfigurationController mConfigurationController;
    public boolean mDispatchUiModeChangeOnUserSwitched;
    public NotificationGutsManager mGutsManager;
    public boolean mIsSwitchingUser;
    public ViewConfigCoordinator$mKeyguardUpdateCallback$1 mKeyguardUpdateCallback;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public NotificationLockscreenUserManager mLockscreenUserManager;
    public NotifPipeline mPipeline;
    public boolean mReinflateNotificationsOnUserSwitched;
    public ViewConfigCoordinator$mUserChangedListener$1 mUserChangedListener;

    public static final void access$applyChangesOnUserSwitched(ViewConfigCoordinator viewConfigCoordinator) {
        ColorUpdateLogger colorUpdateLogger = viewConfigCoordinator.colorUpdateLogger;
        ColorUpdateLogger.Companion companion = ColorUpdateLogger.Companion;
        colorUpdateLogger.getClass();
        if (viewConfigCoordinator.mReinflateNotificationsOnUserSwitched) {
            viewConfigCoordinator.updateNotificationsOnDensityOrFontScaleChanged();
            viewConfigCoordinator.mReinflateNotificationsOnUserSwitched = false;
        }
        if (viewConfigCoordinator.mDispatchUiModeChangeOnUserSwitched) {
            viewConfigCoordinator.updateNotificationsOnUiModeChanged();
            viewConfigCoordinator.mDispatchUiModeChangeOnUserSwitched = false;
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        this.mPipeline = notifPipeline;
        NotificationLockscreenUserManager notificationLockscreenUserManager = this.mLockscreenUserManager;
        ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager).mListeners.add(this.mUserChangedListener);
        this.mConfigurationController.addCallback(this);
        this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateCallback);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        ColorUpdateLogger colorUpdateLogger = this.colorUpdateLogger;
        ColorUpdateLogger.Companion companion = ColorUpdateLogger.Companion;
        colorUpdateLogger.getClass();
        if (DEBUG) {
            boolean z = this.mKeyguardUpdateMonitor.mSwitchingUser;
            Log.d("ViewConfigCoordinator", "ViewConfigCoordinator.onDensityOrFontScaleChanged() isSwitchingUser=" + this.mIsSwitchingUser + " keyguardUpdateMonitor.isSwitchingUser=" + z);
        }
        MessagingMessage.dropCache();
        MessagingGroup.dropCache();
        if (this.mIsSwitchingUser) {
            this.mReinflateNotificationsOnUserSwitched = true;
        } else {
            updateNotificationsOnDensityOrFontScaleChanged();
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        ColorUpdateLogger colorUpdateLogger = this.colorUpdateLogger;
        ColorUpdateLogger.Companion companion = ColorUpdateLogger.Companion;
        colorUpdateLogger.getClass();
        onDensityOrFontScaleChanged();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        ColorUpdateLogger colorUpdateLogger = this.colorUpdateLogger;
        ColorUpdateLogger.Companion companion = ColorUpdateLogger.Companion;
        colorUpdateLogger.getClass();
        if (DEBUG) {
            boolean z = this.mKeyguardUpdateMonitor.mSwitchingUser;
            Log.d("ViewConfigCoordinator", "ViewConfigCoordinator.onUiModeChanged() isSwitchingUser=" + this.mIsSwitchingUser + " keyguardUpdateMonitor.isSwitchingUser=" + z);
        }
        if (this.mIsSwitchingUser) {
            this.mDispatchUiModeChangeOnUserSwitched = true;
        } else {
            updateNotificationsOnUiModeChanged();
        }
    }

    public final void updateNotificationsOnDensityOrFontScaleChanged() {
        Collection collectionUnmodifiableCollection;
        Collection allNotifs;
        ColorUpdateLogger colorUpdateLogger = this.colorUpdateLogger;
        ColorUpdateLogger.Companion companion = ColorUpdateLogger.Companion;
        colorUpdateLogger.getClass();
        NotifPipeline notifPipeline = this.mPipeline;
        if (notifPipeline != null && (allNotifs = notifPipeline.getAllNotifs()) != null) {
            Iterator it = allNotifs.iterator();
            while (it.hasNext()) {
                ExpandableNotificationRow expandableNotificationRow = ((NotificationEntry) it.next()).row;
                if (expandableNotificationRow != null) {
                    expandableNotificationRow.onDensityOrFontScaleChanged();
                }
            }
        }
        NotifPipeline notifPipeline2 = this.mPipeline;
        if (notifPipeline2 != null && (collectionUnmodifiableCollection = Collections.unmodifiableCollection(notifPipeline2.mShadeListBuilder.mIdToBundleEntry.values())) != null) {
            Iterator it2 = collectionUnmodifiableCollection.iterator();
            while (it2.hasNext()) {
                ExpandableNotificationRow expandableNotificationRow2 = ((BundleEntry) it2.next()).row;
                if (expandableNotificationRow2 != null) {
                    expandableNotificationRow2.onDensityOrFontScaleChanged();
                }
            }
        }
        NotificationGutsManager notificationGutsManager = this.mGutsManager;
        NotificationGuts notificationGuts = notificationGutsManager.mNotificationGutsExposed;
        if (notificationGuts != null) {
            notificationGuts.removeCallbacks(notificationGutsManager.mOpenRunnable);
            notificationGutsManager.mNotificationGutsExposed.closeControls(-1, -1, false, false);
        }
    }

    public final void updateNotificationsOnUiModeChanged() {
        Collection collectionUnmodifiableCollection;
        Collection allNotifs;
        ColorUpdateLogger colorUpdateLogger = this.colorUpdateLogger;
        this.mConfigurationController.getNightModeName();
        colorUpdateLogger.getClass();
        if (DEBUG) {
            Log.d("ViewConfigCoordinator", "ViewConfigCoordinator.updateNotificationsOnUiModeChanged()");
        }
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "updateNotifOnUiModeChanged");
        }
        try {
            NotifPipeline notifPipeline = this.mPipeline;
            if (notifPipeline != null && (allNotifs = notifPipeline.getAllNotifs()) != null) {
                Iterator it = allNotifs.iterator();
                while (it.hasNext()) {
                    ExpandableNotificationRow expandableNotificationRow = ((NotificationEntry) it.next()).row;
                    if (expandableNotificationRow != null) {
                        expandableNotificationRow.onUiModeChanged();
                    }
                }
            }
            NotifPipeline notifPipeline2 = this.mPipeline;
            if (notifPipeline2 != null && (collectionUnmodifiableCollection = Collections.unmodifiableCollection(notifPipeline2.mShadeListBuilder.mIdToBundleEntry.values())) != null) {
                Iterator it2 = collectionUnmodifiableCollection.iterator();
                while (it2.hasNext()) {
                    ExpandableNotificationRow expandableNotificationRow2 = ((BundleEntry) it2.next()).row;
                    if (expandableNotificationRow2 != null) {
                        expandableNotificationRow2.onUiModeChanged();
                    }
                }
            }
            NotificationGutsManager notificationGutsManager = this.mGutsManager;
            NotificationGuts notificationGuts = notificationGutsManager.mNotificationGutsExposed;
            if (notificationGuts != null) {
                notificationGuts.removeCallbacks(notificationGutsManager.mOpenRunnable);
                notificationGutsManager.mNotificationGutsExposed.closeControls(-1, -1, false, false);
            }
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }
}
