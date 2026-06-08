package com.android.systemui.statusbar.notification.interruption;

import android.database.ContentObserver;
import android.hardware.display.AmbientDisplayConfiguration;
import android.os.Handler;
import android.os.PowerManager;
import android.provider.Settings;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.util.EventLogImpl;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.time.SystemClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationInterruptStateProviderImpl {
    public final AmbientDisplayConfiguration mAmbientDisplayConfiguration;
    public final BatteryController mBatteryController;
    public final Optional mBubbles;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public final EventLogImpl mEventLog;
    public final GlobalSettings mGlobalSettings;
    public final HeadsUpManager mHeadsUpManager;
    public final KeyguardNotificationVisibilityProviderImpl mKeyguardNotificationVisibilityProvider;
    public final KeyguardStateController mKeyguardStateController;
    public final NotificationInterruptLogger mLogger;
    public final PowerManager mPowerManager;
    public final StatusBarStateController mStatusBarStateController;
    public final SystemClock mSystemClock;
    public final UiEventLogger mUiEventLogger;
    public final UserTracker mUserTracker;
    public final List mSuppressors = new ArrayList();
    protected boolean mUseHeadsUp = false;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public enum NotificationInterruptEvent implements UiEventLogger.UiEventEnum {
        FSI_SUPPRESSED_SUPPRESSIVE_GROUP_ALERT_BEHAVIOR(1235),
        FSI_SUPPRESSED_SUPPRESSIVE_BUBBLE_METADATA(1353),
        FSI_SUPPRESSED_NO_HUN_OR_KEYGUARD(1236),
        HUN_SUPPRESSED_OLD_WHEN(1237),
        /* JADX INFO: Fake field, exist only in values array */
        HUN_SNOOZE_BYPASSED_POTENTIALLY_SUPPRESSED_FSI(1269);

        public static final NotificationInterruptEvent HUN_SNOOZE_BYPASSED_POTENTIALLY_SUPPRESSED_FSI = null;
        private final int mId;

        NotificationInterruptEvent(int i) {
            this.mId = i;
        }

        public final int getId() {
            return this.mId;
        }
    }

    public NotificationInterruptStateProviderImpl(PowerManager powerManager, AmbientDisplayConfiguration ambientDisplayConfiguration, BatteryController batteryController, StatusBarStateController statusBarStateController, KeyguardStateController keyguardStateController, HeadsUpManager headsUpManager, NotificationInterruptLogger notificationInterruptLogger, Handler handler, KeyguardNotificationVisibilityProviderImpl keyguardNotificationVisibilityProviderImpl, UiEventLogger uiEventLogger, UserTracker userTracker, DeviceProvisionedController deviceProvisionedController, SystemClock systemClock, GlobalSettings globalSettings, EventLogImpl eventLogImpl, Optional optional) {
        this.mPowerManager = powerManager;
        this.mBatteryController = batteryController;
        this.mAmbientDisplayConfiguration = ambientDisplayConfiguration;
        this.mStatusBarStateController = statusBarStateController;
        this.mKeyguardStateController = keyguardStateController;
        this.mHeadsUpManager = headsUpManager;
        this.mLogger = notificationInterruptLogger;
        this.mKeyguardNotificationVisibilityProvider = keyguardNotificationVisibilityProviderImpl;
        this.mUiEventLogger = uiEventLogger;
        this.mUserTracker = userTracker;
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mSystemClock = systemClock;
        this.mGlobalSettings = globalSettings;
        this.mEventLog = eventLogImpl;
        this.mBubbles = optional;
        ContentObserver contentObserver = new ContentObserver(handler) { // from class: com.android.systemui.statusbar.notification.interruption.NotificationInterruptStateProviderImpl.1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                NotificationInterruptStateProviderImpl notificationInterruptStateProviderImpl = NotificationInterruptStateProviderImpl.this;
                boolean z2 = notificationInterruptStateProviderImpl.mUseHeadsUp;
                boolean z3 = notificationInterruptStateProviderImpl.mGlobalSettings.getInt(0, "heads_up_notifications_enabled") != 0;
                NotificationInterruptStateProviderImpl notificationInterruptStateProviderImpl2 = NotificationInterruptStateProviderImpl.this;
                notificationInterruptStateProviderImpl2.mUseHeadsUp = z3;
                LogBuffer logBuffer = notificationInterruptStateProviderImpl2.mLogger.buffer;
                LogLevel logLevel = LogLevel.INFO;
                final int i = 1;
                LogMessage logMessageObtain = logBuffer.obtain("InterruptionStateProvider", logLevel, new Function1() { // from class: com.android.systemui.statusbar.notification.interruption.NotificationInterruptLogger$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        LogMessage logMessage = (LogMessage) obj;
                        switch (i) {
                            case 0:
                                return "dismissing any existing heads up notification on disable event";
                            default:
                                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("heads up is enabled=", logMessage.getBool1());
                        }
                    }
                }, null);
                ((LogMessageImpl) logMessageObtain).bool1 = z3;
                logBuffer.commit(logMessageObtain);
                NotificationInterruptStateProviderImpl notificationInterruptStateProviderImpl3 = NotificationInterruptStateProviderImpl.this;
                boolean z4 = notificationInterruptStateProviderImpl3.mUseHeadsUp;
                if (z2 == z4 || z4) {
                    return;
                }
                LogBuffer logBuffer2 = notificationInterruptStateProviderImpl3.mLogger.buffer;
                final int i2 = 0;
                logBuffer2.commit(logBuffer2.obtain("InterruptionStateProvider", logLevel, new Function1() { // from class: com.android.systemui.statusbar.notification.interruption.NotificationInterruptLogger$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        LogMessage logMessage = (LogMessage) obj;
                        switch (i2) {
                            case 0:
                                return "dismissing any existing heads up notification on disable event";
                            default:
                                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("heads up is enabled=", logMessage.getBool1());
                        }
                    }
                }, null));
                ((HeadsUpManagerImpl) NotificationInterruptStateProviderImpl.this.mHeadsUpManager).releaseAllImmediately();
            }
        };
        globalSettings.registerContentObserverAsync(Settings.Global.getUriFor("heads_up_notifications_enabled"), true, contentObserver);
        globalSettings.registerContentObserverAsync(Settings.Global.getUriFor("ticker_gets_heads_up"), true, contentObserver);
        contentObserver.onChange(true);
    }
}
