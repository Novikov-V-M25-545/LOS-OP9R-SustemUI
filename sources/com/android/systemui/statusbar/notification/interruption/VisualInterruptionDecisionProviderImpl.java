package com.android.systemui.statusbar.notification.interruption;

import android.app.NotificationManager;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.hardware.display.AmbientDisplayConfiguration;
import android.os.Handler;
import android.os.PowerManager;
import android.os.Trace;
import android.util.EventLog;
import android.util.Log;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor;
import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.interruption.FullScreenIntentDecisionProvider;
import com.android.systemui.statusbar.notification.interruption.NotificationInterruptStateProviderImpl;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionSuppressor;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import com.android.systemui.util.EventLogImpl;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SystemSettingsImpl;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VisualInterruptionDecisionProviderImpl implements VisualInterruptionDecisionProvider {
    public final AmbientDisplayConfiguration ambientDisplayConfiguration;
    public final AvalancheProvider avalancheProvider;
    public final BatteryController batteryController;
    public final Optional bubbles;
    public final List conditions;
    public final Context context;
    public final DeviceProvisioningInteractor deviceProvisioningInteractor;
    public final EventLogImpl eventLog;
    public final List filters;
    public final FullScreenIntentDecisionProvider fullScreenIntentDecisionProvider;
    public final GlobalSettings globalSettings;
    public final HeadsUpManager headsUpManager;
    public final KeyguardNotificationVisibilityProviderImpl keyguardNotificationVisibilityProvider;
    public final Set legacySuppressors;
    public final VisualInterruptionDecisionLogger logger;
    public final Handler mainHandler;
    public final NotificationManager notificationManager;
    public final PackageManager packageManager;
    public final PowerManager powerManager;
    public final NotificationSettingsInteractor settingsInteractor;
    public boolean started;
    public final StatusBarStateController statusBarStateController;
    public final SystemClock systemClock;
    public final SystemSettingsImpl systemSettings;
    public final UiEventLogger uiEventLogger;
    public final UserTracker userTracker;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DecisionImpl implements VisualInterruptionDecisionProvider.Decision {
        public final String logReason;
        public final boolean shouldInterrupt;

        public DecisionImpl(String str, boolean z) {
            this.shouldInterrupt = z;
            this.logReason = str;
        }

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.Decision
        public final String getLogReason() {
            return this.logReason;
        }

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.Decision
        public final boolean getShouldInterrupt() {
            return this.shouldInterrupt;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FullScreenIntentDecisionImpl implements VisualInterruptionDecisionProvider.FullScreenIntentDecision, Loggable {
        public NotificationEntry entry;
        public FullScreenIntentDecisionProvider.Decision fsiDecision;
        public boolean hasBeenLogged;

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl.Loggable
        public final VisualInterruptionSuppressor.EventLogData getEventLogData() {
            return ((FullScreenIntentDecisionProvider.DecisionImpl) this.fsiDecision).getEventLogData();
        }

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.Decision
        public final String getLogReason() {
            return ((FullScreenIntentDecisionProvider.DecisionImpl) this.fsiDecision).getLogReason();
        }

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.Decision
        public final boolean getShouldInterrupt() {
            return ((FullScreenIntentDecisionProvider.DecisionImpl) this.fsiDecision).getShouldFsi();
        }

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl.Loggable
        public final UiEventLogger.UiEventEnum getUiEventId() {
            return ((FullScreenIntentDecisionProvider.DecisionImpl) this.fsiDecision).getUiEventId();
        }

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.FullScreenIntentDecision
        public final boolean getWouldInterruptWithoutDnd() {
            return ((FullScreenIntentDecisionProvider.DecisionImpl) this.fsiDecision).getWouldFsiWithoutDnd();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Loggable {
        VisualInterruptionSuppressor.EventLogData getEventLogData();

        UiEventLogger.UiEventEnum getUiEventId();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LoggableDecision implements Loggable {
        public static final LoggableDecision unsuppressed = new LoggableDecision(new DecisionImpl("not suppressed", true));
        public final DecisionImpl decision;
        public final VisualInterruptionSuppressor.EventLogData eventLogData;
        public final boolean isSpammy;
        public final UiEventLogger.UiEventEnum uiEventId;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract class Companion {
            public static LoggableDecision suppressed(NotificationInterruptSuppressor notificationInterruptSuppressor, String str) {
                return new LoggableDecision(new DecisionImpl("StatusBarNotificationPresenter.".concat(str), false));
            }
        }

        public /* synthetic */ LoggableDecision(DecisionImpl decisionImpl) {
            this(decisionImpl, null, null, false);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LoggableDecision)) {
                return false;
            }
            LoggableDecision loggableDecision = (LoggableDecision) obj;
            return Intrinsics.areEqual(this.decision, loggableDecision.decision) && Intrinsics.areEqual(this.uiEventId, loggableDecision.uiEventId) && Intrinsics.areEqual(this.eventLogData, loggableDecision.eventLogData) && this.isSpammy == loggableDecision.isSpammy;
        }

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl.Loggable
        public final VisualInterruptionSuppressor.EventLogData getEventLogData() {
            return this.eventLogData;
        }

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl.Loggable
        public final UiEventLogger.UiEventEnum getUiEventId() {
            return this.uiEventId;
        }

        public final int hashCode() {
            int iHashCode = this.decision.hashCode() * 31;
            UiEventLogger.UiEventEnum uiEventEnum = this.uiEventId;
            int iHashCode2 = (iHashCode + (uiEventEnum == null ? 0 : uiEventEnum.hashCode())) * 31;
            VisualInterruptionSuppressor.EventLogData eventLogData = this.eventLogData;
            return Boolean.hashCode(this.isSpammy) + ((iHashCode2 + (eventLogData != null ? eventLogData.hashCode() : 0)) * 31);
        }

        public final String toString() {
            return "LoggableDecision(decision=" + this.decision + ", uiEventId=" + this.uiEventId + ", eventLogData=" + this.eventLogData + ", isSpammy=" + this.isSpammy + ")";
        }

        public LoggableDecision(DecisionImpl decisionImpl, UiEventLogger.UiEventEnum uiEventEnum, VisualInterruptionSuppressor.EventLogData eventLogData, boolean z) {
            this.decision = decisionImpl;
            this.uiEventId = uiEventEnum;
            this.eventLogData = eventLogData;
            this.isSpammy = z;
        }
    }

    public VisualInterruptionDecisionProviderImpl(AmbientDisplayConfiguration ambientDisplayConfiguration, BatteryController batteryController, DeviceProvisionedController deviceProvisionedController, EventLogImpl eventLogImpl, GlobalSettings globalSettings, HeadsUpManager headsUpManager, KeyguardNotificationVisibilityProviderImpl keyguardNotificationVisibilityProviderImpl, KeyguardStateController keyguardStateController, VisualInterruptionDecisionLogger visualInterruptionDecisionLogger, Handler handler, PowerManager powerManager, StatusBarStateController statusBarStateController, SystemClock systemClock, UiEventLogger uiEventLogger, UserTracker userTracker, AvalancheProvider avalancheProvider, SystemSettingsImpl systemSettingsImpl, PackageManager packageManager, Optional optional, Context context, NotificationManager notificationManager, NotificationSettingsInteractor notificationSettingsInteractor, DeviceProvisioningInteractor deviceProvisioningInteractor) {
        this.ambientDisplayConfiguration = ambientDisplayConfiguration;
        this.batteryController = batteryController;
        this.eventLog = eventLogImpl;
        this.globalSettings = globalSettings;
        this.headsUpManager = headsUpManager;
        this.keyguardNotificationVisibilityProvider = keyguardNotificationVisibilityProviderImpl;
        this.logger = visualInterruptionDecisionLogger;
        this.mainHandler = handler;
        this.powerManager = powerManager;
        this.statusBarStateController = statusBarStateController;
        this.systemClock = systemClock;
        this.uiEventLogger = uiEventLogger;
        this.userTracker = userTracker;
        this.avalancheProvider = avalancheProvider;
        this.systemSettings = systemSettingsImpl;
        this.packageManager = packageManager;
        this.bubbles = optional;
        this.context = context;
        this.notificationManager = notificationManager;
        this.settingsInteractor = notificationSettingsInteractor;
        this.deviceProvisioningInteractor = deviceProvisioningInteractor;
        FullScreenIntentDecisionProvider fullScreenIntentDecisionProvider = new FullScreenIntentDecisionProvider();
        fullScreenIntentDecisionProvider.deviceProvisionedController = deviceProvisionedController;
        fullScreenIntentDecisionProvider.keyguardStateController = keyguardStateController;
        fullScreenIntentDecisionProvider.powerManager = powerManager;
        fullScreenIntentDecisionProvider.statusBarStateController = statusBarStateController;
        VarHandle.storeStoreFence();
        this.fullScreenIntentDecisionProvider = fullScreenIntentDecisionProvider;
        this.legacySuppressors = new LinkedHashSet();
        this.conditions = new ArrayList();
        this.filters = new ArrayList();
    }

    public final void addCondition(VisualInterruptionCondition visualInterruptionCondition) {
        this.conditions.add(visualInterruptionCondition);
        visualInterruptionCondition.start();
    }

    public final void addFilter(VisualInterruptionFilter visualInterruptionFilter) {
        this.filters.add(visualInterruptionFilter);
        visualInterruptionFilter.getClass();
    }

    public final LoggableDecision checkConditions(VisualInterruptionType visualInterruptionType) {
        Object next;
        Iterator it = this.conditions.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            VisualInterruptionCondition visualInterruptionCondition = (VisualInterruptionCondition) next;
            if (visualInterruptionCondition.types.contains(visualInterruptionType) && visualInterruptionCondition.shouldSuppress()) {
                break;
            }
        }
        VisualInterruptionCondition visualInterruptionCondition2 = (VisualInterruptionCondition) next;
        if (visualInterruptionCondition2 != null) {
            return new LoggableDecision(new DecisionImpl(visualInterruptionCondition2.reason, false), null, null, false);
        }
        return null;
    }

    public final LoggableDecision checkFilters(VisualInterruptionType visualInterruptionType, NotificationEntry notificationEntry) {
        Object next;
        Iterator it = this.filters.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            VisualInterruptionFilter visualInterruptionFilter = (VisualInterruptionFilter) next;
            if (visualInterruptionFilter.types.contains(visualInterruptionType) && visualInterruptionFilter.shouldSuppress(notificationEntry)) {
                break;
            }
        }
        VisualInterruptionFilter visualInterruptionFilter2 = (VisualInterruptionFilter) next;
        if (visualInterruptionFilter2 != null) {
            return new LoggableDecision(new DecisionImpl(visualInterruptionFilter2.reason, false), visualInterruptionFilter2.uiEventId, null, visualInterruptionFilter2.isSpammy);
        }
        return null;
    }

    public final LoggableDecision checkSuppressAwakeInterruptions() {
        Object next;
        Iterator it = this.legacySuppressors.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((StatusBarNotificationPresenter.AnonymousClass3) ((NotificationInterruptSuppressor) next)).this$0.mVrMode) {
                break;
            }
        }
        NotificationInterruptSuppressor notificationInterruptSuppressor = (NotificationInterruptSuppressor) next;
        if (notificationInterruptSuppressor != null) {
            return LoggableDecision.Companion.suppressed(notificationInterruptSuppressor, "suppressAwakeInterruptions");
        }
        return null;
    }

    public final LoggableDecision checkSuppressInterruptions(NotificationEntry notificationEntry) {
        Object next;
        Iterator it = this.legacySuppressors.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!((((DisableFlagsModel) ((StatusBarNotificationPresenter.AnonymousClass3) ((NotificationInterruptSuppressor) next)).this$0.mNotificationAlertsInteractor.disableFlagsInteractor.disableFlags.$$delegate_0.getValue()).disable1 & LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT) == 0)) {
                break;
            }
        }
        NotificationInterruptSuppressor notificationInterruptSuppressor = (NotificationInterruptSuppressor) next;
        if (notificationInterruptSuppressor != null) {
            return LoggableDecision.Companion.suppressed(notificationInterruptSuppressor, "suppressInterruptions");
        }
        return null;
    }

    public final void logDecision(VisualInterruptionType visualInterruptionType, NotificationEntry notificationEntry, LoggableDecision loggableDecision) {
        if (!loggableDecision.isSpammy) {
            String strName = visualInterruptionType.name();
            DecisionImpl decisionImpl = loggableDecision.decision;
            LogBuffer logBuffer = this.logger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("VisualInterruptionDecisionProvider", LogLevel.DEBUG, new VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0(3), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = strName;
            logMessageImpl.bool1 = decisionImpl.getShouldInterrupt();
            logMessageImpl.str2 = decisionImpl.getLogReason();
            logMessageImpl.str3 = NotificationUtils.logKey(notificationEntry);
            logBuffer.commit(logMessageObtain);
        }
        logEvents(notificationEntry, loggableDecision);
    }

    public final void logEvents(NotificationEntry notificationEntry, Loggable loggable) {
        UiEventLogger.UiEventEnum uiEventId = loggable.getUiEventId();
        if (uiEventId != null) {
            this.uiEventLogger.log(uiEventId, notificationEntry.mSbn.getUid(), notificationEntry.mSbn.getPackageName());
        }
        VisualInterruptionSuppressor.EventLogData eventLogData = loggable.getEventLogData();
        if (eventLogData != null) {
            Object[] objArr = {eventLogData.number, Integer.valueOf(notificationEntry.mSbn.getUid()), eventLogData.description};
            this.eventLog.getClass();
            EventLog.writeEvent(1397638484, Arrays.copyOf(objArr, 3));
        }
    }

    public final void logFullScreenIntentDecision(VisualInterruptionDecisionProvider.FullScreenIntentDecision fullScreenIntentDecision) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "VisualInterruptionDecisionProviderImpl#logFullScreenIntentDecision");
        }
        try {
            if (!this.started) {
                throw new IllegalStateException("Check failed.");
            }
            if (!(fullScreenIntentDecision instanceof FullScreenIntentDecisionImpl)) {
                Log.wtf("VisualInterruptionDecisionProviderImpl", "FSI decision " + fullScreenIntentDecision + " was not created by this class");
                if (zIsTagEnabled) {
                    return;
                } else {
                    return;
                }
            }
            if (((FullScreenIntentDecisionImpl) fullScreenIntentDecision).hasBeenLogged) {
                Log.wtf("VisualInterruptionDecisionProviderImpl", "FSI decision " + fullScreenIntentDecision + " has already been logged");
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                    return;
                }
                return;
            }
            ((FullScreenIntentDecisionImpl) fullScreenIntentDecision).hasBeenLogged = true;
            if (!((FullScreenIntentDecisionProvider.DecisionImpl) ((FullScreenIntentDecisionImpl) fullScreenIntentDecision).fsiDecision).getShouldLog()) {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
            } else {
                this.logger.logFullScreenIntentDecision(((FullScreenIntentDecisionImpl) fullScreenIntentDecision).entry, fullScreenIntentDecision, ((FullScreenIntentDecisionProvider.DecisionImpl) ((FullScreenIntentDecisionImpl) fullScreenIntentDecision).fsiDecision).isWarning());
                logEvents(((FullScreenIntentDecisionImpl) fullScreenIntentDecision).entry, (Loggable) fullScreenIntentDecision);
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
            }
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final VisualInterruptionDecisionProvider.Decision makeAndLogHeadsUpDecision(NotificationEntry notificationEntry) {
        LoggableDecision loggableDecisionMakeLoggablePeekDecision;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "VisualInterruptionDecisionProviderImpl#makeAndLogHeadsUpDecision");
        }
        try {
            if (!this.started) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.statusBarStateController.isDozing()) {
                VisualInterruptionType visualInterruptionType = VisualInterruptionType.PULSE;
                loggableDecisionMakeLoggablePeekDecision = checkConditions(visualInterruptionType);
                if (loggableDecisionMakeLoggablePeekDecision == null && (loggableDecisionMakeLoggablePeekDecision = checkFilters(visualInterruptionType, notificationEntry)) == null && (loggableDecisionMakeLoggablePeekDecision = checkSuppressInterruptions(notificationEntry)) == null) {
                    loggableDecisionMakeLoggablePeekDecision = LoggableDecision.unsuppressed;
                }
                logDecision(visualInterruptionType, notificationEntry, loggableDecisionMakeLoggablePeekDecision);
            } else {
                loggableDecisionMakeLoggablePeekDecision = makeLoggablePeekDecision(notificationEntry);
                logDecision(VisualInterruptionType.PEEK, notificationEntry, loggableDecisionMakeLoggablePeekDecision);
            }
            DecisionImpl decisionImpl = loggableDecisionMakeLoggablePeekDecision.decision;
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            return decisionImpl;
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl.LoggableDecision makeLoggablePeekDecision(com.android.systemui.statusbar.notification.collection.NotificationEntry r9) {
        /*
            r8 = this;
            com.android.systemui.statusbar.notification.interruption.VisualInterruptionType r0 = com.android.systemui.statusbar.notification.interruption.VisualInterruptionType.PEEK
            com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl$LoggableDecision r1 = r8.checkConditions(r0)
            if (r1 != 0) goto L94
            com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl$LoggableDecision r0 = r8.checkFilters(r0, r9)
            if (r0 != 0) goto L93
            com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl$LoggableDecision r0 = r8.checkSuppressInterruptions(r9)
            if (r0 != 0) goto L93
            com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl$LoggableDecision r0 = r8.checkSuppressAwakeInterruptions()
            if (r0 != 0) goto L93
            java.util.Set r8 = r8.legacySuppressors
            java.util.Iterator r8 = r8.iterator()
        L20:
            boolean r0 = r8.hasNext()
            r1 = 0
            if (r0 == 0) goto L81
            java.lang.Object r0 = r8.next()
            r2 = r0
            com.android.systemui.statusbar.notification.interruption.NotificationInterruptSuppressor r2 = (com.android.systemui.statusbar.notification.interruption.NotificationInterruptSuppressor) r2
            com.android.systemui.statusbar.phone.StatusBarNotificationPresenter$3 r2 = (com.android.systemui.statusbar.phone.StatusBarNotificationPresenter.AnonymousClass3) r2
            r2.getClass()
            android.service.notification.StatusBarNotification r3 = r9.mSbn
            com.android.systemui.statusbar.phone.StatusBarNotificationPresenter r2 = r2.this$0
            com.android.systemui.statusbar.policy.KeyguardStateController r4 = r2.mKeyguardStateController
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r4 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r4
            boolean r4 = r4.mOccluded
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L75
            com.android.systemui.statusbar.NotificationLockscreenUserManager r4 = r2.mLockscreenUserManager
            r7 = r4
            com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl r7 = (com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl) r7
            int r7 = r7.mCurrentUserId
            com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl r4 = (com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl) r4
            boolean r4 = r4.isLockscreenPublicMode(r7)
            if (r4 != 0) goto L61
            com.android.systemui.statusbar.NotificationLockscreenUserManager r4 = r2.mLockscreenUserManager
            int r3 = r3.getUserId()
            com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl r4 = (com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl) r4
            boolean r3 = r4.isLockscreenPublicMode(r3)
            if (r3 == 0) goto L5f
            goto L61
        L5f:
            r3 = r5
            goto L62
        L61:
            r3 = r6
        L62:
            com.android.systemui.statusbar.NotificationLockscreenUserManager r4 = r2.mLockscreenUserManager
            com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl r4 = (com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl) r4
            int r4 = r4.getRedactionType(r9)
            if (r4 == 0) goto L6e
            r4 = r6
            goto L6f
        L6e:
            r4 = r5
        L6f:
            if (r3 == 0) goto L75
            if (r4 == 0) goto L75
        L73:
            r5 = r6
            goto L7e
        L75:
            com.android.systemui.statusbar.CommandQueue r2 = r2.mCommandQueue
            boolean r2 = r2.panelsEnabled()
            if (r2 != 0) goto L7e
            goto L73
        L7e:
            if (r5 == 0) goto L20
            goto L82
        L81:
            r0 = r1
        L82:
            com.android.systemui.statusbar.notification.interruption.NotificationInterruptSuppressor r0 = (com.android.systemui.statusbar.notification.interruption.NotificationInterruptSuppressor) r0
            if (r0 == 0) goto L8d
            java.lang.String r8 = "suppressAwakeHeadsUp"
            com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl$LoggableDecision r1 = com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl.LoggableDecision.Companion.suppressed(r0, r8)
        L8d:
            if (r1 != 0) goto L92
            com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl$LoggableDecision r8 = com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl.LoggableDecision.unsuppressed
            return r8
        L92:
            return r1
        L93:
            return r0
        L94:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl.makeLoggablePeekDecision(com.android.systemui.statusbar.notification.collection.NotificationEntry):com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl$LoggableDecision");
    }

    public final VisualInterruptionDecisionProvider.FullScreenIntentDecision makeUnloggedFullScreenIntentDecision(NotificationEntry notificationEntry) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "VisualInterruptionDecisionProviderImpl#makeUnloggedFullScreenIntentDecision");
        }
        try {
            if (!this.started) {
                throw new IllegalStateException("Check failed.");
            }
            FullScreenIntentDecisionProvider.Decision decisionMakeFullScreenIntentDecision = this.fullScreenIntentDecisionProvider.makeFullScreenIntentDecision(notificationEntry, ((DecisionImpl) makeUnloggedHeadsUpDecision(notificationEntry)).shouldInterrupt);
            FullScreenIntentDecisionImpl fullScreenIntentDecisionImpl = new FullScreenIntentDecisionImpl();
            fullScreenIntentDecisionImpl.entry = notificationEntry;
            fullScreenIntentDecisionImpl.fsiDecision = decisionMakeFullScreenIntentDecision;
            VarHandle.storeStoreFence();
            return fullScreenIntentDecisionImpl;
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final VisualInterruptionDecisionProvider.Decision makeUnloggedHeadsUpDecision(NotificationEntry notificationEntry) {
        LoggableDecision loggableDecisionMakeLoggablePeekDecision;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "VisualInterruptionDecisionProviderImpl#makeUnloggedHeadsUpDecision");
        }
        try {
            if (!this.started) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.statusBarStateController.isDozing()) {
                VisualInterruptionType visualInterruptionType = VisualInterruptionType.PULSE;
                loggableDecisionMakeLoggablePeekDecision = checkConditions(visualInterruptionType);
                if (loggableDecisionMakeLoggablePeekDecision == null && (loggableDecisionMakeLoggablePeekDecision = checkFilters(visualInterruptionType, notificationEntry)) == null && (loggableDecisionMakeLoggablePeekDecision = checkSuppressInterruptions(notificationEntry)) == null) {
                    loggableDecisionMakeLoggablePeekDecision = LoggableDecision.unsuppressed;
                }
            } else {
                loggableDecisionMakeLoggablePeekDecision = makeLoggablePeekDecision(notificationEntry);
            }
            return loggableDecisionMakeLoggablePeekDecision.decision;
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    public void removeCondition(VisualInterruptionCondition visualInterruptionCondition) {
        this.conditions.remove(visualInterruptionCondition);
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    public void removeFilter(VisualInterruptionFilter visualInterruptionFilter) {
        this.filters.remove(visualInterruptionFilter);
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    public final void removeLegacySuppressor(NotificationInterruptSuppressor notificationInterruptSuppressor) {
        this.legacySuppressors.remove(notificationInterruptSuppressor);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (this.started) {
            throw new IllegalStateException("Check failed.");
        }
        VisualInterruptionType visualInterruptionType = VisualInterruptionType.PEEK;
        PeekDisabledSuppressor peekDisabledSuppressor = new PeekDisabledSuppressor(Collections.singleton(visualInterruptionType), "peek disabled by global setting");
        peekDisabledSuppressor.globalSettings = this.globalSettings;
        HeadsUpManager headsUpManager = this.headsUpManager;
        peekDisabledSuppressor.headsUpManager = headsUpManager;
        peekDisabledSuppressor.logger = this.logger;
        peekDisabledSuppressor.mainHandler = this.mainHandler;
        VarHandle.storeStoreFence();
        addCondition(peekDisabledSuppressor);
        AmbientDisplayConfiguration ambientDisplayConfiguration = this.ambientDisplayConfiguration;
        UserTracker userTracker = this.userTracker;
        VisualInterruptionType visualInterruptionType2 = VisualInterruptionType.PULSE;
        PulseDisabledSuppressor pulseDisabledSuppressor = new PulseDisabledSuppressor(Collections.singleton(visualInterruptionType2), "pulse disabled by user setting");
        pulseDisabledSuppressor.ambientDisplayConfiguration = ambientDisplayConfiguration;
        pulseDisabledSuppressor.userTracker = userTracker;
        VarHandle.storeStoreFence();
        addCondition(pulseDisabledSuppressor);
        PulseBatterySaverSuppressor pulseBatterySaverSuppressor = new PulseBatterySaverSuppressor(Collections.singleton(visualInterruptionType2), "pulse disabled by battery saver");
        pulseBatterySaverSuppressor.batteryController = this.batteryController;
        VarHandle.storeStoreFence();
        addCondition(pulseBatterySaverSuppressor);
        PeekPackageSnoozedSuppressor peekPackageSnoozedSuppressor = new PeekPackageSnoozedSuppressor(Collections.singleton(visualInterruptionType), "package snoozed");
        peekPackageSnoozedSuppressor.headsUpManager = headsUpManager;
        VarHandle.storeStoreFence();
        addFilter(peekPackageSnoozedSuppressor);
        Optional optional = this.bubbles;
        PeekAlreadyBubbledSuppressor peekAlreadyBubbledSuppressor = new PeekAlreadyBubbledSuppressor(Collections.singleton(visualInterruptionType), "already bubbled");
        StatusBarStateController statusBarStateController = this.statusBarStateController;
        peekAlreadyBubbledSuppressor.statusBarStateController = statusBarStateController;
        peekAlreadyBubbledSuppressor.bubbles = optional;
        VarHandle.storeStoreFence();
        addFilter(peekAlreadyBubbledSuppressor);
        addFilter(new PeekDndSuppressor(Collections.singleton(visualInterruptionType), "suppressed by DND"));
        addFilter(new PeekNotImportantSuppressor(Collections.singleton(visualInterruptionType), "importance < HIGH"));
        PowerManager powerManager = this.powerManager;
        PeekDeviceNotInUseSuppressor peekDeviceNotInUseSuppressor = new PeekDeviceNotInUseSuppressor(Collections.singleton(visualInterruptionType), "device not in use");
        peekDeviceNotInUseSuppressor.powerManager = powerManager;
        peekDeviceNotInUseSuppressor.statusBarStateController = statusBarStateController;
        VarHandle.storeStoreFence();
        addCondition(peekDeviceNotInUseSuppressor);
        PeekOldWhenSuppressor peekOldWhenSuppressor = new PeekOldWhenSuppressor(Collections.singleton(visualInterruptionType), "has old `when`", NotificationInterruptStateProviderImpl.NotificationInterruptEvent.HUN_SUPPRESSED_OLD_WHEN, 24);
        SystemClock systemClock = this.systemClock;
        peekOldWhenSuppressor.systemClock = systemClock;
        VarHandle.storeStoreFence();
        addFilter(peekOldWhenSuppressor);
        addFilter(new PulseEffectSuppressor(Collections.singleton(visualInterruptionType2), "suppressed by DND"));
        addFilter(new PulseLockscreenVisibilityPrivateSuppressor(Collections.singleton(visualInterruptionType2), "hidden by lockscreen visibility override"));
        addFilter(new PulseLowImportanceSuppressor(Collections.singleton(visualInterruptionType2), "importance < DEFAULT"));
        VisualInterruptionType visualInterruptionType3 = VisualInterruptionType.BUBBLE;
        addFilter(new BubbleNotAllowedSuppressor(Collections.singleton(visualInterruptionType3), "cannot bubble", null, 12));
        addFilter(new BubbleNoMetadataSuppressor(Collections.singleton(visualInterruptionType3), "has no or invalid bubble metadata"));
        addFilter(new HunGroupAlertBehaviorSuppressor(ArraysKt.toSet(new VisualInterruptionType[]{visualInterruptionType, visualInterruptionType2}), "suppressive group alert behavior"));
        addFilter(new HunSilentNotificationSuppressor(ArraysKt.toSet(new VisualInterruptionType[]{visualInterruptionType, visualInterruptionType2}), "notification isSilent"));
        addFilter(new HunJustLaunchedFsiSuppressor(ArraysKt.toSet(new VisualInterruptionType[]{visualInterruptionType, visualInterruptionType2}), "just launched FSI"));
        addFilter(new AlertAppSuspendedSuppressor(ArraysKt.toSet(new VisualInterruptionType[]{visualInterruptionType, visualInterruptionType2, visualInterruptionType3}), "app is suspended"));
        AlertKeyguardVisibilitySuppressor alertKeyguardVisibilitySuppressor = new AlertKeyguardVisibilitySuppressor(ArraysKt.toSet(new VisualInterruptionType[]{visualInterruptionType, visualInterruptionType2, visualInterruptionType3}), "hidden on keyguard");
        alertKeyguardVisibilitySuppressor.keyguardNotificationVisibilityProvider = this.keyguardNotificationVisibilityProvider;
        VarHandle.storeStoreFence();
        addFilter(alertKeyguardVisibilitySuppressor);
        PackageManager packageManager = this.packageManager;
        UiEventLogger uiEventLogger = this.uiEventLogger;
        Context context = this.context;
        NotificationManager notificationManager = this.notificationManager;
        AvalancheSuppressor avalancheSuppressor = new AvalancheSuppressor(ArraysKt.toSet(new VisualInterruptionType[]{visualInterruptionType, visualInterruptionType2}), "avalanche");
        AvalancheProvider avalancheProvider = this.avalancheProvider;
        avalancheSuppressor.avalancheProvider = avalancheProvider;
        avalancheSuppressor.systemClock = systemClock;
        avalancheSuppressor.settingsInteractor = this.settingsInteractor;
        avalancheSuppressor.packageManager = packageManager;
        avalancheSuppressor.uiEventLogger = uiEventLogger;
        avalancheSuppressor.context = context;
        avalancheSuppressor.notificationManager = notificationManager;
        avalancheSuppressor.systemSettings = this.systemSettings;
        avalancheSuppressor.deviceProvisioningInteractor = this.deviceProvisioningInteractor;
        avalancheSuppressor.prefs = context.getSharedPreferences(context.getPackageName(), 0);
        VarHandle.storeStoreFence();
        addFilter(avalancheSuppressor);
        avalancheProvider.getClass();
        IntentFilter intentFilter = new IntentFilter();
        Iterator it = avalancheProvider.avalancheTriggerIntents.iterator();
        while (it.hasNext()) {
            intentFilter.addAction((String) it.next());
        }
        BroadcastDispatcher.registerReceiver$default(avalancheProvider.broadcastDispatcher, avalancheProvider.broadcastReceiver, intentFilter, null, null, 0, 60);
        this.started = true;
    }
}
