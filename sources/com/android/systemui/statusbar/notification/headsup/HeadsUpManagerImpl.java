package com.android.systemui.statusbar.notification.headsup;

import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Region;
import android.os.Handler;
import android.provider.Settings;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.EventLog;
import android.util.Log;
import android.util.Pools;
import android.view.View;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.policy.SystemBarUtils;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.provider.OnReorderingAllowedListener;
import com.android.systemui.statusbar.notification.collection.provider.VisualStabilityProvider;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManagerImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$$ExternalSyntheticLambda3;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.ShadeTouchableRegionManager;
import com.android.systemui.statusbar.phone.ShadeTouchableRegionManager$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.policy.AccessibilityManagerWrapper;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.ListenerSet;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Stack;
import java.util.stream.Stream;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpManagerImpl implements HeadsUpManager, OnHeadsUpChangedListener {
    public final AccessibilityManagerWrapper mAccessibilityMgr;
    public NotificationStackScrollLayoutController$$ExternalSyntheticLambda3 mAnimationStateHandler;
    public final int mAutoDismissTime;
    public final AvalancheController mAvalancheController;
    public final KeyguardBypassController mBypassController;
    public final Context mContext;
    public final HashSet mEntriesToRemoveAfterExpand;
    final ArraySet mEntriesToRemoveWhenReorderingAllowed;
    public final AnonymousClass1 mEntryPool;
    public final DelayableExecutor mExecutor;
    public final int mExtensionTime;
    public boolean mHasPinnedNotification;
    public final StateFlowImpl mHeadsUpAnimatingAway;
    final ArrayMap mHeadsUpEntryMap;
    public int mHeadsUpInset;
    public final StateFlowImpl mHeadsUpNotificationRows;
    public final List mHeadsUpPhoneListeners;
    public boolean mIsShadeOrQsExpanded;
    public final ListenerSet mListeners = new ListenerSet();
    public final HeadsUpManagerLogger mLogger;
    public final int mMinimumDisplayTimeDefault;
    public final int mMinimumDisplayTimeForUserInitiated;
    final OnReorderingAllowedListener mOnReorderingAllowedListener;
    public boolean mReleaseOnExpandFinish;
    public int mSnoozeLengthMs;
    public final ArrayMap mSnoozedPackages;
    public int mStatusBarState;
    public final AnonymousClass4 mStatusBarStateListener;
    public final int mStickyForSomeTimeAutoDismissTime;
    public final HashSet mSwipedOutKeys;
    public final SystemClock mSystemClock;
    public final StateFlowImpl mTopHeadsUpRow;
    public final int mTouchAcceptanceDelay;
    public final Region mTouchableRegion;
    public final StateFlowImpl mTrackingHeadsUp;
    public final UiEventLogger mUiEventLogger;
    public int mUser;
    public final VisualStabilityProvider mVisualStabilityProvider;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Pools.Pool {
        public final Object acquire() {
            throw new IllegalStateException("Legacy code path not supported when com.android.systemui.notification_avalanche_throttle_hun is enabled.");
        }

        public final boolean release(Object obj) {
            throw new IllegalStateException("Legacy code path not supported when com.android.systemui.notification_avalanche_throttle_hun is enabled.");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ HeadsUpManagerImpl this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            this.this$0.updateResources$4();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            this.this$0.updateResources$4();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements StatusBarStateController.StateListener {
        public /* synthetic */ HeadsUpManagerImpl this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozingChanged(boolean z) {
            if (z) {
                return;
            }
            Iterator it = this.this$0.getHeadsUpEntryList().iterator();
            while (it.hasNext()) {
                ((HeadsUpEntry) it.next()).updateEntry("onDozingChanged(false)", true);
            }
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            HeadsUpManagerImpl headsUpManagerImpl = this.this$0;
            int i2 = 0;
            boolean z = headsUpManagerImpl.mStatusBarState == 1;
            boolean z2 = i == 1;
            headsUpManagerImpl.mStatusBarState = i;
            if (z && !z2 && headsUpManagerImpl.mBypassController.getBypassEnabled()) {
                ArrayList arrayList = new ArrayList();
                for (HeadsUpEntry headsUpEntry : headsUpManagerImpl.getHeadsUpEntryList()) {
                    NotificationEntry notificationEntry = headsUpEntry.mEntry;
                    if (notificationEntry != null && notificationEntry.isBubble() && !headsUpEntry.isSticky()) {
                        arrayList.add(headsUpEntry.mEntry.key);
                    }
                }
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    headsUpManagerImpl.removeEntry((String) obj, "mStatusBarStateListener");
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HeadsUpEntry implements Comparable {
        public boolean extended;
        public ExecutorImpl.ExecutionToken mCancelRemoveRunnable;
        public long mEarliestRemovalTime;
        public NotificationEntry mEntry;
        public boolean mExpanded;
        public boolean mGutsShownPinned;
        public StateFlowImpl mPinnedStatus;
        public long mPostTime;
        public boolean mRemoteInputActivatedAtLeastOnce;
        public boolean mRemoteInputActive;
        public HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1 mRemoveRunnable;
        public PinnedStatus mRequestedPinnedStatus;
        public boolean mUserActionMayIndirectlyRemove;
        boolean mWasUnpinned;
        public /* synthetic */ HeadsUpManagerImpl this$0;

        public final void cancelAutoRemovalCallbacks(String str) {
            int i = 1;
            HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1 headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1 = new HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1(i);
            headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1.f$0 = this;
            headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1.f$1 = str;
            VarHandle.storeStoreFence();
            NotificationEntry notificationEntry = this.mEntry;
            if (notificationEntry == null || !this.this$0.isHeadsUpEntry(notificationEntry.key)) {
                headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1.run();
                return;
            }
            HeadsUpManagerLogger headsUpManagerLogger = this.this$0.mLogger;
            NotificationEntry notificationEntry2 = this.mEntry;
            LogBuffer logBuffer = headsUpManagerLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(i), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry2);
            logMessageImpl.str2 = str;
            logBuffer.commit(logMessageObtain);
            this.this$0.mAvalancheController.update(this, headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1, str.concat(" cancelAutoRemovalCallbacks"));
        }

        public final boolean equals(Object obj) {
            NotificationEntry notificationEntry;
            if (this == obj) {
                return true;
            }
            if (obj instanceof HeadsUpEntry) {
                HeadsUpEntry headsUpEntry = (HeadsUpEntry) obj;
                NotificationEntry notificationEntry2 = this.mEntry;
                if (notificationEntry2 != null && (notificationEntry = headsUpEntry.mEntry) != null) {
                    return notificationEntry2.key.equals(notificationEntry.key);
                }
            }
            return false;
        }

        public final int hashCode() {
            NotificationEntry notificationEntry = this.mEntry;
            return notificationEntry == null ? super.hashCode() : notificationEntry.key.hashCode() * 31;
        }

        public final boolean isSticky() {
            if (this.mGutsShownPinned) {
                return true;
            }
            NotificationEntry notificationEntry = this.mEntry;
            if (notificationEntry == null) {
                return false;
            }
            if (this.mRemoteInputActive || !this.mRemoteInputActivatedAtLeastOnce) {
                return (notificationEntry.isRowPinned() && this.mExpanded && !this.mEntry.mSbn.getNotification().isPromotedOngoing()) || this.mRemoteInputActive || HeadsUpManagerImpl.hasFullScreenIntent(this.mEntry);
            }
            return false;
        }

        public final void scheduleAutoRemovalCallback(HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0 headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0, String str) {
            NotificationEntry notificationEntry = this.mEntry;
            if (notificationEntry == null) {
                Log.wtf("BaseHeadsUpManager", "#scheduleAutoRemovalCallback with null mEntry; returning early");
                return;
            }
            LogBuffer logBuffer = this.this$0.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(4), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
            logMessageImpl.str2 = str;
            logBuffer.commit(logMessageObtain);
            HeadsUpManagerImpl$$ExternalSyntheticLambda0 headsUpManagerImpl$$ExternalSyntheticLambda0 = new HeadsUpManagerImpl$$ExternalSyntheticLambda0(2);
            headsUpManagerImpl$$ExternalSyntheticLambda0.f$2 = this;
            headsUpManagerImpl$$ExternalSyntheticLambda0.f$0 = headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0;
            headsUpManagerImpl$$ExternalSyntheticLambda0.f$1 = str;
            VarHandle.storeStoreFence();
            this.this$0.mAvalancheController.update(this, headsUpManagerImpl$$ExternalSyntheticLambda0, str.concat(" scheduleAutoRemovalCallback"));
        }

        public void setRowPinnedStatus(PinnedStatus pinnedStatus) {
            ExpandableNotificationRow expandableNotificationRow;
            NotificationEntry notificationEntry = this.mEntry;
            if (notificationEntry != null && (expandableNotificationRow = notificationEntry.row) != null) {
                int intrinsicHeight = expandableNotificationRow.getIntrinsicHeight();
                boolean zIsAboveShelf = expandableNotificationRow.isAboveShelf();
                expandableNotificationRow.mPinnedStatus = pinnedStatus;
                if (intrinsicHeight != expandableNotificationRow.getIntrinsicHeight()) {
                    expandableNotificationRow.notifyHeightChanged(false);
                }
                if (pinnedStatus.isPinned()) {
                    expandableNotificationRow.setAnimationRunning(true);
                    expandableNotificationRow.mExpandedWhenPinned = false;
                } else if (expandableNotificationRow.mExpandedWhenPinned) {
                    expandableNotificationRow.setUserExpanded(true, false);
                }
                expandableNotificationRow.updateBackgroundTint();
                expandableNotificationRow.setChronometerRunning(expandableNotificationRow.mLastChronometerRunning);
                if (expandableNotificationRow.isAboveShelf() != zIsAboveShelf) {
                    expandableNotificationRow.mAboveShelfChangedListener.onAboveShelfStateChanged(!zIsAboveShelf);
                }
            }
            this.mPinnedStatus.setValue(pinnedStatus);
        }

        public final void updateEntry(String str, boolean z) {
            updateEntry(z, true, false, str);
        }

        @Override // java.lang.Comparable
        public final int compareTo(HeadsUpEntry headsUpEntry) {
            NotificationEntry notificationEntry = this.mEntry;
            int i = 0;
            if (notificationEntry == null && headsUpEntry.mEntry == null) {
                return 0;
            }
            if (headsUpEntry.mEntry != null) {
                if (notificationEntry != null) {
                    boolean zIsRowPinned = notificationEntry.isRowPinned();
                    boolean zIsRowPinned2 = headsUpEntry.mEntry.isRowPinned();
                    if (!zIsRowPinned || zIsRowPinned2) {
                        if (zIsRowPinned || !zIsRowPinned2) {
                            NotificationEntry notificationEntry2 = this.mEntry;
                            if (notificationEntry2 != null || headsUpEntry.mEntry != null) {
                                if (headsUpEntry.mEntry != null) {
                                    if (notificationEntry2 != null) {
                                        boolean zHasFullScreenIntent = HeadsUpManagerImpl.hasFullScreenIntent(notificationEntry2);
                                        boolean zHasFullScreenIntent2 = HeadsUpManagerImpl.hasFullScreenIntent(headsUpEntry.mEntry);
                                        if (!zHasFullScreenIntent || zHasFullScreenIntent2) {
                                            if (zHasFullScreenIntent || !zHasFullScreenIntent2) {
                                                boolean zM2576$$Nest$smisCriticalCallNotif = HeadsUpManagerImpl.m2576$$Nest$smisCriticalCallNotif(this.mEntry);
                                                boolean zM2576$$Nest$smisCriticalCallNotif2 = HeadsUpManagerImpl.m2576$$Nest$smisCriticalCallNotif(headsUpEntry.mEntry);
                                                if (!zM2576$$Nest$smisCriticalCallNotif || zM2576$$Nest$smisCriticalCallNotif2) {
                                                    if (zM2576$$Nest$smisCriticalCallNotif || !zM2576$$Nest$smisCriticalCallNotif2) {
                                                        boolean z = this.mRemoteInputActive;
                                                        if (!z || headsUpEntry.mRemoteInputActive) {
                                                            if (!z && headsUpEntry.mRemoteInputActive) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = 1;
                                }
                                i = -1;
                            }
                            if (i != 0) {
                                return i;
                            }
                            long j = this.mPostTime;
                            long j2 = headsUpEntry.mPostTime;
                            if (j <= j2) {
                                if (j == j2) {
                                    return this.mEntry.key.compareTo(headsUpEntry.mEntry.key);
                                }
                            }
                        }
                    }
                }
                return 1;
            }
            return -1;
        }

        public final void updateEntry(boolean z, boolean z2, boolean z3, String str) {
            HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda3 headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda3 = new HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda3();
            headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda3.f$0 = this;
            headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda3.f$1 = z;
            headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda3.f$2 = str;
            headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda3.f$3 = z2;
            VarHandle.storeStoreFence();
            this.this$0.mAvalancheController.update(this, headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda3, KeyguardLogger$$ExternalSyntheticOutline0.m("updateEntry reason:", str, " updatePostTime:", z));
            if (!z3 && isSticky()) {
                cancelAutoRemovalCallbacks("updateEntry (sticky)");
                return;
            }
            HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0 headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0 = new HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0(1);
            headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            scheduleAutoRemovalCallback(headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0, "updateEntry (not sticky)");
            HeadsUpManagerImpl headsUpManagerImpl = this.this$0;
            headsUpManagerImpl.mTopHeadsUpRow.setValue(headsUpManagerImpl.getTopHeadsUpEntry());
            this.this$0.mEntriesToRemoveAfterExpand.remove(this.mEntry);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class NotificationPeekEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ NotificationPeekEvent[] $VALUES;
        public static final NotificationPeekEvent NOTIFICATION_PEEK;
        private int mId;

        /* JADX INFO: Fake field, exist only in values array */
        NotificationPeekEvent EF0;

        static {
            NotificationPeekEvent notificationPeekEvent = new NotificationPeekEvent("NOTIFICATION_PEEK", 0);
            notificationPeekEvent.mId = 801;
            VarHandle.storeStoreFence();
            NOTIFICATION_PEEK = notificationPeekEvent;
            $VALUES = new NotificationPeekEvent[]{notificationPeekEvent};
        }

        public static NotificationPeekEvent valueOf(String str) {
            return (NotificationPeekEvent) Enum.valueOf(NotificationPeekEvent.class, str);
        }

        public static NotificationPeekEvent[] values() {
            return (NotificationPeekEvent[]) $VALUES.clone();
        }

        public final int getId() {
            return this.mId;
        }
    }

    /* JADX INFO: renamed from: -$$Nest$smisCriticalCallNotif, reason: not valid java name */
    public static boolean m2576$$Nest$smisCriticalCallNotif(NotificationEntry notificationEntry) {
        Notification notification = notificationEntry.mSbn.getNotification();
        return (notification.isStyle(Notification.CallStyle.class) && notification.extras.getInt("android.callType") == 1) || (notificationEntry.mSbn.isOngoing() && "call".equals(notification.category));
    }

    public HeadsUpManagerImpl(Context context, HeadsUpManagerLogger headsUpManagerLogger, StatusBarStateController statusBarStateController, KeyguardBypassController keyguardBypassController, GroupMembershipManagerImpl groupMembershipManagerImpl, VisualStabilityProvider visualStabilityProvider, ConfigurationController configurationController, Handler handler, final GlobalSettings globalSettings, SystemClock systemClock, DelayableExecutor delayableExecutor, AccessibilityManagerWrapper accessibilityManagerWrapper, UiEventLogger uiEventLogger, JavaAdapter javaAdapter, ShadeInteractor shadeInteractor, AvalancheController avalancheController) {
        PinnedStatus pinnedStatus = PinnedStatus.NotPinned;
        this.mHeadsUpPhoneListeners = new ArrayList();
        this.mHeadsUpEntryMap = new ArrayMap();
        this.mTopHeadsUpRow = StateFlowKt.MutableStateFlow(null);
        this.mHeadsUpNotificationRows = StateFlowKt.MutableStateFlow(new HashSet());
        Boolean bool = Boolean.FALSE;
        this.mHeadsUpAnimatingAway = StateFlowKt.MutableStateFlow(bool);
        this.mTrackingHeadsUp = StateFlowKt.MutableStateFlow(bool);
        this.mSwipedOutKeys = new HashSet();
        this.mEntriesToRemoveAfterExpand = new HashSet();
        this.mEntriesToRemoveWhenReorderingAllowed = new ArraySet();
        this.mTouchableRegion = new Region();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        new Stack();
        VarHandle.storeStoreFence();
        this.mEntryPool = anonymousClass1;
        HeadsUpManagerImpl$$ExternalSyntheticLambda1 headsUpManagerImpl$$ExternalSyntheticLambda1 = new HeadsUpManagerImpl$$ExternalSyntheticLambda1();
        headsUpManagerImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnReorderingAllowedListener = headsUpManagerImpl$$ExternalSyntheticLambda1;
        HeadsUpManagerImpl$$ExternalSyntheticLambda2 headsUpManagerImpl$$ExternalSyntheticLambda2 = new HeadsUpManagerImpl$$ExternalSyntheticLambda2();
        headsUpManagerImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarStateListener = anonymousClass4;
        this.mLogger = headsUpManagerLogger;
        this.mExecutor = delayableExecutor;
        this.mSystemClock = systemClock;
        this.mContext = context;
        this.mAccessibilityMgr = accessibilityManagerWrapper;
        this.mUiEventLogger = uiEventLogger;
        this.mAvalancheController = avalancheController;
        HeadsUpManagerImpl$$ExternalSyntheticLambda3 headsUpManagerImpl$$ExternalSyntheticLambda3 = new HeadsUpManagerImpl$$ExternalSyntheticLambda3();
        headsUpManagerImpl$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        avalancheController.baseEntryMapStr = headsUpManagerImpl$$ExternalSyntheticLambda3;
        this.mBypassController = keyguardBypassController;
        this.mVisualStabilityProvider = visualStabilityProvider;
        Resources resources = context.getResources();
        this.mMinimumDisplayTimeDefault = resources.getInteger(R.integer.heads_up_notification_minimum_time_with_throttling);
        this.mMinimumDisplayTimeForUserInitiated = resources.getInteger(R.integer.heads_up_notification_minimum_time_for_user_initiated);
        this.mStickyForSomeTimeAutoDismissTime = resources.getInteger(R.integer.sticky_heads_up_notification_time);
        this.mAutoDismissTime = resources.getInteger(R.integer.heads_up_notification_decay);
        this.mExtensionTime = resources.getInteger(R.integer.ambient_notification_extension_time);
        this.mTouchAcceptanceDelay = resources.getInteger(R.integer.touch_acceptance_delay);
        this.mSnoozedPackages = new ArrayMap();
        this.mSnoozeLengthMs = globalSettings.getInt(resources.getInteger(R.integer.heads_up_default_snooze_length_ms), "heads_up_snooze_length_ms");
        globalSettings.registerContentObserverAsync(Settings.Global.getUriFor("heads_up_snooze_length_ms"), false, new ContentObserver(handler) { // from class: com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl.2
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                int i = globalSettings.getInt(-1, "heads_up_snooze_length_ms");
                if (i > -1) {
                    HeadsUpManagerImpl headsUpManagerImpl = HeadsUpManagerImpl.this;
                    if (i != headsUpManagerImpl.mSnoozeLengthMs) {
                        headsUpManagerImpl.mSnoozeLengthMs = i;
                        LogBuffer logBuffer = headsUpManagerImpl.mLogger.buffer;
                        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(6), null);
                        ((LogMessageImpl) logMessageObtain).int1 = i;
                        logBuffer.commit(logMessageObtain);
                    }
                }
            }
        });
        statusBarStateController.addCallback(anonymousClass4);
        updateResources$4();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass3);
        Flow flowIsAnyExpanded = ((ShadeInteractorImpl) shadeInteractor).baseShadeInteractor.isAnyExpanded();
        HeadsUpManagerImpl$$ExternalSyntheticLambda4 headsUpManagerImpl$$ExternalSyntheticLambda4 = new HeadsUpManagerImpl$$ExternalSyntheticLambda4();
        headsUpManagerImpl$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(flowIsAnyExpanded, headsUpManagerImpl$$ExternalSyntheticLambda4);
        visualStabilityProvider.banListeners.addIfAbsent(headsUpManagerImpl$$ExternalSyntheticLambda2);
        visualStabilityProvider.temporaryListeners.remove(headsUpManagerImpl$$ExternalSyntheticLambda1);
        visualStabilityProvider.allListeners.addIfAbsent(headsUpManagerImpl$$ExternalSyntheticLambda1);
    }

    public static boolean hasFullScreenIntent(NotificationEntry notificationEntry) {
        return (notificationEntry.mSbn.getNotification() == null || notificationEntry.mSbn.getNotification().fullScreenIntent == null) ? false : true;
    }

    public final void addListener(OnHeadsUpChangedListener onHeadsUpChangedListener) {
        this.mListeners.addIfAbsent(onHeadsUpChangedListener);
    }

    public final boolean canRemoveImmediately(String str) {
        ExpandableNotificationRow expandableNotificationRow;
        if (this.mSwipedOutKeys.contains(str)) {
            this.mSwipedOutKeys.remove(str);
            return true;
        }
        HeadsUpEntry headsUpEntry = (HeadsUpEntry) this.mHeadsUpEntryMap.get(str);
        HeadsUpEntry topHeadsUpEntry = getTopHeadsUpEntry();
        if (headsUpEntry != null && headsUpEntry == topHeadsUpEntry && !headsUpEntry.mUserActionMayIndirectlyRemove) {
            long j = headsUpEntry.mEarliestRemovalTime;
            ((SystemClockImpl) headsUpEntry.this$0.mSystemClock).getClass();
            if (j >= android.os.SystemClock.elapsedRealtime()) {
                NotificationEntry notificationEntry = headsUpEntry.mEntry;
                return (notificationEntry == null || (expandableNotificationRow = notificationEntry.row) == null || !expandableNotificationRow.mDismissed) ? false : true;
            }
        }
        return true;
    }

    public HeadsUpEntry createHeadsUpEntry(NotificationEntry notificationEntry) {
        HeadsUpEntry headsUpEntry = new HeadsUpEntry();
        headsUpEntry.this$0 = this;
        PinnedStatus pinnedStatus = PinnedStatus.NotPinned;
        headsUpEntry.mPinnedStatus = StateFlowKt.MutableStateFlow(pinnedStatus);
        headsUpEntry.mRequestedPinnedStatus = pinnedStatus;
        HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1 headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1 = new HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1(0);
        headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1.f$0 = headsUpEntry;
        headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1.f$1 = notificationEntry;
        VarHandle.storeStoreFence();
        headsUpEntry.mEntry = notificationEntry;
        headsUpEntry.mRemoveRunnable = headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1;
        ((SystemClockImpl) this.mSystemClock).getClass();
        headsUpEntry.mPostTime = android.os.SystemClock.elapsedRealtime() + ((long) this.mTouchAcceptanceDelay);
        headsUpEntry.updateEntry("setEntry", true);
        this.mEntriesToRemoveWhenReorderingAllowed.add(notificationEntry);
        if (!this.mVisualStabilityProvider.isReorderingAllowed) {
            notificationEntry.isSeenInShade = true;
        }
        return headsUpEntry;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("HeadsUpManager state:");
        printWriter.print("  mTouchAcceptanceDelay=");
        printWriter.println(this.mTouchAcceptanceDelay);
        printWriter.print("  mSnoozeLengthMs=");
        printWriter.println(this.mSnoozeLengthMs);
        printWriter.print("  now=");
        ((SystemClockImpl) this.mSystemClock).getClass();
        printWriter.println(android.os.SystemClock.elapsedRealtime());
        printWriter.print("  mUser=");
        printWriter.println(this.mUser);
        Iterator it = this.mHeadsUpEntryMap.values().iterator();
        while (it.hasNext()) {
            Object obj = ((HeadsUpEntry) it.next()).mEntry;
            if (obj == null) {
                obj = "null";
            }
            printWriter.println(obj);
        }
        int size = this.mSnoozedPackages.size();
        printWriter.println("  snoozed packages: " + size);
        for (int i = 0; i < size; i++) {
            printWriter.print("    ");
            printWriter.print(this.mSnoozedPackages.valueAt(i));
            printWriter.print(", ");
            printWriter.println((String) this.mSnoozedPackages.keyAt(i));
        }
        printWriter.print("  mBarState=");
        printWriter.println(this.mStatusBarState);
        printWriter.print("  mTouchableRegion=");
        printWriter.println(this.mTouchableRegion);
    }

    public final Stream getAllEntries() {
        return getHeadsUpEntryList().stream().map(new HeadsUpManagerImpl$$ExternalSyntheticLambda6());
    }

    public final long getEarliestRemovalTime(String str) {
        HeadsUpEntry headsUpEntry = (HeadsUpEntry) this.mHeadsUpEntryMap.get(str);
        if (headsUpEntry == null) {
            return 0L;
        }
        long j = headsUpEntry.mEarliestRemovalTime;
        ((SystemClockImpl) this.mSystemClock).getClass();
        return Math.max(0L, j - android.os.SystemClock.elapsedRealtime());
    }

    public HeadsUpEntry getHeadsUpEntry(String str) {
        return this.mHeadsUpEntryMap.containsKey(str) ? (HeadsUpEntry) this.mHeadsUpEntryMap.get(str) : this.mAvalancheController.getWaitingEntry(str);
    }

    public final List getHeadsUpEntryList() {
        ArrayList arrayList = new ArrayList(this.mHeadsUpEntryMap.values());
        AvalancheController avalancheController = this.mAvalancheController;
        arrayList.addAll(!avalancheController.isEnabled() ? new ArrayList() : CollectionsKt.toList(avalancheController.nextMap.keySet()));
        return arrayList;
    }

    public final HeadsUpEntry getTopHeadsUpEntry() {
        HeadsUpEntry headsUpEntry = null;
        if (this.mHeadsUpEntryMap.isEmpty()) {
            return null;
        }
        for (HeadsUpEntry headsUpEntry2 : this.mHeadsUpEntryMap.values()) {
            if (headsUpEntry == null || headsUpEntry2.compareTo(headsUpEntry) < 0) {
                headsUpEntry = headsUpEntry2;
            }
        }
        return headsUpEntry;
    }

    public final Region getTouchableRegion() {
        ExpandableNotificationRow expandableNotificationRow;
        HeadsUpEntry topHeadsUpEntry = getTopHeadsUpEntry();
        NotificationEntry notificationEntry = topHeadsUpEntry != null ? topHeadsUpEntry.mEntry : null;
        if (!this.mHasPinnedNotification || notificationEntry == null) {
            return null;
        }
        ExpandableNotificationRow expandableNotificationRow2 = notificationEntry.row;
        if (expandableNotificationRow2 != null && expandableNotificationRow2.isChildInGroup() && (expandableNotificationRow = expandableNotificationRow2.mNotificationParent) != null) {
            expandableNotificationRow2 = expandableNotificationRow;
        }
        int[] iArr = new int[2];
        expandableNotificationRow2.getLocationOnScreen(iArr);
        int i = iArr[0];
        int width = expandableNotificationRow2.getWidth() + i;
        int intrinsicHeight = expandableNotificationRow2.getIntrinsicHeight();
        int i2 = iArr[1];
        this.mTouchableRegion.set(i, i2 <= this.mHeadsUpInset ? 0 : i2, width, i2 + intrinsicHeight);
        return this.mTouchableRegion;
    }

    public final boolean hasNotifications() {
        if (!this.mHeadsUpEntryMap.isEmpty()) {
            return true;
        }
        AvalancheController avalancheController = this.mAvalancheController;
        return !(!avalancheController.isEnabled() ? new ArrayList() : CollectionsKt.toList(avalancheController.nextMap.keySet())).isEmpty();
    }

    public final boolean isHeadsUpEntry(String str) {
        return this.mHeadsUpEntryMap.containsKey(str) || this.mAvalancheController.isWaiting(str);
    }

    public void onEntryAdded(HeadsUpEntry headsUpEntry, PinnedStatus pinnedStatus) {
        NotificationEntry notificationEntry = headsUpEntry.mEntry;
        Objects.requireNonNull(notificationEntry);
        notificationEntry.setHeadsUp(true);
        NotificationEntry notificationEntry2 = headsUpEntry.mEntry;
        if (notificationEntry2 == null || !shouldHeadsUpBecomePinned(notificationEntry2)) {
            pinnedStatus = PinnedStatus.NotPinned;
        }
        setEntryPinned(headsUpEntry, pinnedStatus, "onEntryAdded");
        EventLog.writeEvent(36001, notificationEntry.key, 1);
        Iterator it = this.mListeners.listeners.iterator();
        while (it.hasNext()) {
            ((OnHeadsUpChangedListener) it.next()).onHeadsUpStateChanged(notificationEntry, true);
        }
        this.mTopHeadsUpRow.setValue(getTopHeadsUpEntry());
        HashSet hashSet = new HashSet(this.mHeadsUpEntryMap.values());
        StateFlowImpl stateFlowImpl = this.mHeadsUpNotificationRows;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, hashSet);
    }

    public void onEntryRemoved(HeadsUpEntry headsUpEntry, String str) {
        NotificationEntry notificationEntry = headsUpEntry.mEntry;
        Objects.requireNonNull(notificationEntry);
        notificationEntry.setHeadsUp(false);
        setEntryPinned(headsUpEntry, PinnedStatus.NotPinned, "onEntryRemoved");
        EventLog.writeEvent(36001, notificationEntry.key, 0);
        LogBuffer logBuffer = this.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(27), null);
        ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(notificationEntry);
        logBuffer.commit(logMessageObtain);
        Iterator it = this.mListeners.listeners.iterator();
        while (it.hasNext()) {
            ((OnHeadsUpChangedListener) it.next()).onHeadsUpStateChanged(notificationEntry, false);
        }
        this.mTopHeadsUpRow.setValue(getTopHeadsUpEntry());
        HashSet hashSet = new HashSet(this.mHeadsUpEntryMap.values());
        StateFlowImpl stateFlowImpl = this.mHeadsUpNotificationRows;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, hashSet);
        NotificationEntry notificationEntry2 = headsUpEntry.mEntry;
        if (notificationEntry2 == null || str.equals("mOnReorderingAllowedListener")) {
            return;
        }
        this.mEntriesToRemoveWhenReorderingAllowed.remove(notificationEntry2);
    }

    public final void releaseAllImmediately() {
        LogBuffer logBuffer = this.mLogger.buffer;
        logBuffer.commit(logBuffer.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(10), null));
        ArraySet arraySet = new ArraySet(this.mHeadsUpEntryMap.keySet());
        List waitingKeys = this.mAvalancheController.getWaitingKeys();
        Iterator it = arraySet.iterator();
        while (it.hasNext()) {
            removeEntry((String) it.next(), "releaseAllImmediately (keysToRemove)");
        }
        Iterator it2 = waitingKeys.iterator();
        while (it2.hasNext()) {
            removeEntry((String) it2.next(), "releaseAllImmediately (waitingKeysToRemove)");
        }
    }

    public final void removeEntry(String str, String str2) {
        boolean z;
        HeadsUpEntry waitingEntry = (HeadsUpEntry) this.mHeadsUpEntryMap.get(str);
        int i = 0;
        AvalancheController avalancheController = this.mAvalancheController;
        if (waitingEntry == null) {
            waitingEntry = avalancheController.getWaitingEntry(str);
            z = true;
        } else {
            z = false;
        }
        LogBuffer logBuffer = this.mLogger.buffer;
        LogLevel logLevel = LogLevel.INFO;
        HeadsUpManagerLogger$$ExternalSyntheticLambda7 headsUpManagerLogger$$ExternalSyntheticLambda7 = new HeadsUpManagerLogger$$ExternalSyntheticLambda7(i);
        headsUpManagerLogger$$ExternalSyntheticLambda7.f$0 = z;
        VarHandle.storeStoreFence();
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", logLevel, headsUpManagerLogger$$ExternalSyntheticLambda7, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = NotificationUtils.logKey(str);
        logMessageImpl.str2 = str2;
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
        HeadsUpManagerImpl$$ExternalSyntheticLambda5 headsUpManagerImpl$$ExternalSyntheticLambda5 = new HeadsUpManagerImpl$$ExternalSyntheticLambda5(i);
        headsUpManagerImpl$$ExternalSyntheticLambda5.f$0 = this;
        headsUpManagerImpl$$ExternalSyntheticLambda5.f$1 = str;
        headsUpManagerImpl$$ExternalSyntheticLambda5.f$2 = str2;
        headsUpManagerImpl$$ExternalSyntheticLambda5.f$3 = z;
        headsUpManagerImpl$$ExternalSyntheticLambda5.f$4 = waitingEntry;
        VarHandle.storeStoreFence();
        avalancheController.delete(waitingEntry, headsUpManagerImpl$$ExternalSyntheticLambda5, "removeEntry");
    }

    public final boolean removeNotification(String str, String str2, boolean z) {
        AvalancheController avalancheController = this.mAvalancheController;
        boolean zIsWaiting = avalancheController.isWaiting(str);
        HeadsUpManagerLogger headsUpManagerLogger = this.mLogger;
        LogBuffer logBuffer = headsUpManagerLogger.buffer;
        LogLevel logLevel = LogLevel.INFO;
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", logLevel, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(21), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = NotificationUtils.logKey(str);
        logMessageImpl.bool1 = z;
        logMessageImpl.bool2 = zIsWaiting;
        logMessageImpl.str2 = str2;
        logBuffer.commit(logMessageObtain);
        if (avalancheController.isWaiting(str)) {
            removeEntry(str, "removeNotification (isWaiting)");
            return true;
        }
        HeadsUpEntry headsUpEntry = (HeadsUpEntry) this.mHeadsUpEntryMap.get(str);
        if (headsUpEntry == null) {
            LogBuffer logBuffer2 = headsUpManagerLogger.buffer;
            LogMessage logMessageObtain2 = logBuffer2.obtain("HeadsUpManager", logLevel, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(23), null);
            LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
            logMessageImpl2.str1 = NotificationUtils.logKey(str);
            logMessageImpl2.str2 = str2;
            logBuffer2.commit(logMessageObtain2);
            return true;
        }
        if (z) {
            removeEntry(str, "removeNotification (releaseImmediately)");
            return true;
        }
        if (canRemoveImmediately(str)) {
            removeEntry(str, "removeNotification (canRemoveImmediately)");
            return true;
        }
        if (headsUpEntry.mRemoveRunnable != null) {
            HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0 headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0 = new HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0(0);
            headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0.f$0 = headsUpEntry;
            VarHandle.storeStoreFence();
            headsUpEntry.scheduleAutoRemovalCallback(headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0, "removeAsSoonAsPossible");
        }
        return false;
    }

    public final boolean removeNotification$1(String str, String str2, boolean z) {
        if (z) {
            return removeNotification(str, "removeNotification(animate: true), reason: ".concat(str2), true);
        }
        ((NotificationStackScrollLayout) this.mAnimationStateHandler.f$0).mHeadsUpGoingAwayAnimationsAllowed = false;
        boolean zRemoveNotification = removeNotification(str, "removeNotification(animate: false), reason: ".concat(str2), true);
        ((NotificationStackScrollLayout) this.mAnimationStateHandler.f$0).mHeadsUpGoingAwayAnimationsAllowed = true;
        return zRemoveNotification;
    }

    public final void setEntryPinned(HeadsUpEntry headsUpEntry, PinnedStatus pinnedStatus, String str) {
        boolean z;
        PinnedStatus pinnedStatus2;
        NotificationEntry notificationEntry;
        NotificationEntry notificationEntry2 = headsUpEntry.mEntry;
        Objects.requireNonNull(notificationEntry2);
        HeadsUpManagerLogger headsUpManagerLogger = this.mLogger;
        LogBuffer logBuffer = headsUpManagerLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.VERBOSE, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(5), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry2);
        logMessageImpl.str2 = str;
        logMessageImpl.str3 = pinnedStatus.name();
        logBuffer.commit(logMessageObtain);
        boolean zIsPinned = pinnedStatus.isPinned();
        if (!zIsPinned) {
            headsUpEntry.mWasUnpinned = true;
        }
        if (headsUpEntry.mPinnedStatus.getValue() != pinnedStatus) {
            headsUpEntry.setRowPinnedStatus(pinnedStatus);
            Iterator it = this.mHeadsUpEntryMap.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                HeadsUpEntry headsUpEntry2 = getHeadsUpEntry((String) it.next());
                if (headsUpEntry2 != null && (notificationEntry = headsUpEntry2.mEntry) != null && notificationEntry.isRowPinned()) {
                    z = true;
                    break;
                }
            }
            Iterator it2 = this.mHeadsUpEntryMap.keySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    pinnedStatus2 = PinnedStatus.NotPinned;
                    break;
                }
                HeadsUpEntry headsUpEntry3 = getHeadsUpEntry((String) it2.next());
                NotificationEntry notificationEntry3 = headsUpEntry3.mEntry;
                if (notificationEntry3 != null && notificationEntry3.isRowPinned()) {
                    ExpandableNotificationRow expandableNotificationRow = headsUpEntry3.mEntry.row;
                    pinnedStatus2 = expandableNotificationRow != null ? expandableNotificationRow.mPinnedStatus : PinnedStatus.NotPinned;
                }
            }
            boolean z2 = this.mHasPinnedNotification;
            ListenerSet listenerSet = this.mListeners;
            if (z != z2) {
                LogBuffer logBuffer2 = headsUpManagerLogger.buffer;
                LogMessage logMessageObtain2 = logBuffer2.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(2), null);
                LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                logMessageImpl2.bool1 = z;
                logMessageImpl2.str1 = pinnedStatus2.name();
                logBuffer2.commit(logMessageObtain2);
                this.mHasPinnedNotification = z;
                if (z) {
                    MetricsLogger.count(this.mContext, "note_peek", 1);
                }
                Iterator it3 = listenerSet.listeners.iterator();
                while (it3.hasNext()) {
                    ((OnHeadsUpChangedListener) it3.next()).onHeadsUpPinnedModeChanged(z);
                }
            }
            if (zIsPinned) {
                this.mUiEventLogger.logWithInstanceId(NotificationPeekEvent.NOTIFICATION_PEEK, notificationEntry2.mSbn.getUid(), notificationEntry2.mSbn.getPackageName(), notificationEntry2.mSbn.getInstanceId());
            }
            for (OnHeadsUpChangedListener onHeadsUpChangedListener : listenerSet.listeners) {
                if (zIsPinned) {
                    onHeadsUpChangedListener.onHeadsUpPinned(notificationEntry2);
                } else {
                    onHeadsUpChangedListener.onHeadsUpUnPinned(notificationEntry2);
                }
            }
        }
    }

    public final void setHeadsUpAnimatingAway(boolean z) {
        StateFlowImpl stateFlowImpl = this.mHeadsUpAnimatingAway;
        if (z != ((Boolean) stateFlowImpl.getValue()).booleanValue()) {
            Iterator it = this.mHeadsUpPhoneListeners.iterator();
            while (it.hasNext()) {
                ShadeTouchableRegionManager shadeTouchableRegionManager = ((ShadeTouchableRegionManager$$ExternalSyntheticLambda0) it.next()).f$0;
                if (z) {
                    shadeTouchableRegionManager.updateTouchableRegion();
                } else {
                    View view = shadeTouchableRegionManager.mNotificationPanelView;
                    if (view != null) {
                        shadeTouchableRegionManager.mForceCollapsedUntilLayout = true;
                        ShadeTouchableRegionManager.AnonymousClass3 anonymousClass3 = new ShadeTouchableRegionManager.AnonymousClass3();
                        anonymousClass3.this$0 = shadeTouchableRegionManager;
                        VarHandle.storeStoreFence();
                        view.addOnLayoutChangeListener(anonymousClass3);
                    }
                }
            }
            UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, stateFlowImpl, null);
        }
    }

    public final void setRemoteInputActive(NotificationEntry notificationEntry, boolean z) {
        HeadsUpEntry headsUpEntry = (HeadsUpEntry) this.mHeadsUpEntryMap.get(notificationEntry.key);
        if (headsUpEntry == null || headsUpEntry.mRemoteInputActive == z) {
            return;
        }
        headsUpEntry.mRemoteInputActive = z;
        if (z) {
            headsUpEntry.mRemoteInputActivatedAtLeastOnce = true;
        }
        if (z) {
            headsUpEntry.cancelAutoRemovalCallbacks("setRemoteInputActive(true)");
        } else {
            headsUpEntry.updateEntry("setRemoteInputActive(false)", false);
        }
        this.mTopHeadsUpRow.setValue(getTopHeadsUpEntry());
    }

    public boolean shouldHeadsUpBecomePinned(NotificationEntry notificationEntry) {
        if (notificationEntry != null) {
            boolean z = this.mStatusBarState == 0 && !this.mIsShadeOrQsExpanded;
            if (this.mBypassController.getBypassEnabled()) {
                z |= this.mStatusBarState == 1;
            }
            if (!z) {
                HeadsUpEntry headsUpEntry = getHeadsUpEntry(notificationEntry.key);
                if (headsUpEntry == null) {
                    return hasFullScreenIntent(notificationEntry);
                }
                if (!hasFullScreenIntent(notificationEntry) || headsUpEntry.mWasUnpinned) {
                }
            }
            return true;
        }
        return false;
    }

    public final void snooze() {
        NotificationEntry notificationEntry;
        ArrayList arrayList = new ArrayList(this.mHeadsUpEntryMap.keySet());
        arrayList.addAll(this.mAvalancheController.getWaitingKeys());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            HeadsUpEntry headsUpEntry = getHeadsUpEntry((String) obj);
            if (headsUpEntry != null && (notificationEntry = headsUpEntry.mEntry) != null) {
                String packageName = notificationEntry.mSbn.getPackageName();
                String str = this.mUser + "," + packageName;
                LogBuffer logBuffer = this.mLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(25), null);
                ((LogMessageImpl) logMessageObtain).str1 = str;
                logBuffer.commit(logMessageObtain);
                ArrayMap arrayMap = this.mSnoozedPackages;
                ((SystemClockImpl) this.mSystemClock).getClass();
                arrayMap.put(str, Long.valueOf(android.os.SystemClock.elapsedRealtime() + ((long) this.mSnoozeLengthMs)));
            }
        }
        this.mReleaseOnExpandFinish = true;
    }

    public final void unpinAll() {
        for (String str : this.mHeadsUpEntryMap.keySet()) {
            HeadsUpEntry headsUpEntry = getHeadsUpEntry(str);
            if (headsUpEntry == null) {
                Log.wtf("BaseHeadsUpManager", "Couldn't find entry " + str + " in unpinAll");
            } else {
                LogBuffer logBuffer = this.mLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(26), null);
                ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(str);
                logBuffer.commit(logMessageObtain);
                HeadsUpManagerImpl$$ExternalSyntheticLambda0 headsUpManagerImpl$$ExternalSyntheticLambda0 = new HeadsUpManagerImpl$$ExternalSyntheticLambda0(0);
                headsUpManagerImpl$$ExternalSyntheticLambda0.f$0 = this;
                headsUpManagerImpl$$ExternalSyntheticLambda0.f$1 = str;
                headsUpManagerImpl$$ExternalSyntheticLambda0.f$2 = headsUpEntry;
                VarHandle.storeStoreFence();
                this.mAvalancheController.delete(headsUpEntry, headsUpManagerImpl$$ExternalSyntheticLambda0, "unpinAll");
            }
        }
    }

    public final void updateNotification(String str, PinnedStatus pinnedStatus) {
        HeadsUpEntry headsUpEntry = (HeadsUpEntry) this.mHeadsUpEntryMap.get(str);
        int i = 1;
        boolean z = headsUpEntry != null;
        LogBuffer logBuffer = this.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(19), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = NotificationUtils.logKey(str);
        logMessageImpl.bool1 = z;
        logMessageImpl.str2 = pinnedStatus.name();
        logBuffer.commit(logMessageObtain);
        HeadsUpManagerImpl$$ExternalSyntheticLambda0 headsUpManagerImpl$$ExternalSyntheticLambda0 = new HeadsUpManagerImpl$$ExternalSyntheticLambda0(i);
        headsUpManagerImpl$$ExternalSyntheticLambda0.f$0 = this;
        headsUpManagerImpl$$ExternalSyntheticLambda0.f$1 = str;
        headsUpManagerImpl$$ExternalSyntheticLambda0.f$2 = pinnedStatus;
        VarHandle.storeStoreFence();
        this.mAvalancheController.update(headsUpEntry, headsUpManagerImpl$$ExternalSyntheticLambda0, "updateNotification");
    }

    public final void updateNotificationInternal(String str, PinnedStatus pinnedStatus) {
        HeadsUpEntry headsUpEntry = (HeadsUpEntry) this.mHeadsUpEntryMap.get(str);
        boolean z = headsUpEntry != null;
        LogBuffer logBuffer = this.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(18), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = NotificationUtils.logKey(str);
        logMessageImpl.bool1 = z;
        logMessageImpl.str2 = pinnedStatus.name();
        logBuffer.commit(logMessageObtain);
        if (headsUpEntry != null && pinnedStatus.isPinned()) {
            headsUpEntry.updateEntry("updateNotification", true);
            NotificationEntry notificationEntry = headsUpEntry.mEntry;
            if (notificationEntry == null || !shouldHeadsUpBecomePinned(notificationEntry)) {
                pinnedStatus = PinnedStatus.NotPinned;
            }
            setEntryPinned(headsUpEntry, pinnedStatus, "updateNotificationInternal");
        }
    }

    public final void updateResources$4() {
        Resources resources = this.mContext.getResources();
        this.mHeadsUpInset = resources.getDimensionPixelSize(R.dimen.heads_up_status_bar_padding) + SystemBarUtils.getStatusBarHeight(this.mContext);
    }
}
