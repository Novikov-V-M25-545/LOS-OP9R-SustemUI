package com.android.systemui.statusbar.notification.collection;

import android.app.NotificationChannel;
import android.os.Handler;
import android.os.Trace;
import android.os.UserHandle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.ArrayMap;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.util.Pair;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.statusbar.NotificationVisibility;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.LogBufferEulogizer;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.NotificationListener;
import com.android.systemui.statusbar.notification.BundleInteractionLogger;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilder;
import com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.notifcollection.BindEntryEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.ChannelChangedEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.CleanUpEntryEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import com.android.systemui.statusbar.notification.collection.notifcollection.EntryAddedEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.EntryRemovedEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.EntryUpdatedEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.InitEntryEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionInconsistencyTracker;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionInconsistencyTracker$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger$$ExternalSyntheticLambda3;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLoggerKt;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import com.android.systemui.statusbar.notification.collection.notifcollection.RankingAppliedEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.RankingUpdatedEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.UpdateSource;
import com.android.systemui.statusbar.notification.collection.provider.NotificationDismissibilityProviderImpl;
import com.android.systemui.statusbar.notification.icon.IconPack;
import com.android.systemui.util.Assert;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.NamedListenerSet;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.systemui.wmshell.BubblesManager;
import com.android.systemui.wmshell.BubblesManager$$ExternalSyntheticLambda2;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleController$BubblesImpl$$ExternalSyntheticLambda19;
import com.android.wm.shell.bubbles.BubbleController$BubblesImpl$$ExternalSyntheticLambda20;
import com.android.wm.shell.bubbles.BubbleEntry;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.ShellExecutor$$ExternalSyntheticLambda1;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.flow.StateFlowKt;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifCollection implements Dumpable, PipelineDumpable {
    public boolean mAmDispatchingToOtherCode;
    public boolean mAttached;
    public final Executor mBgExecutor;
    public ShadeListBuilder.AnonymousClass1 mBuildListener;
    public final BundleInteractionLogger mBundleLogger;
    public final SystemClock mClock;
    public final List mDismissInterceptors;
    public final NotificationDismissibilityProviderImpl mDismissibilityProvider;
    public final DumpManager mDumpManager;
    public final LogBufferEulogizer mEulogizer;
    public final Queue mEventQueue;
    public final HashMap mFutureDismissals;
    public final NotifCollectionInconsistencyTracker mInconsistencyTracker;
    public final List mLifetimeExtenders;
    public final NotifCollectionLogger mLogger;
    public final Handler mMainHandler;
    public final NamedListenerSet mNotifCollectionListeners;
    public final AnonymousClass1 mNotifHandler;
    public final Map mNotificationSet;
    public final Collection mReadOnlyNotificationSet;
    public final NotifCollection$$ExternalSyntheticLambda0 mRebuildListRunnable;
    public final IStatusBarService mStatusBarService;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.NotifCollection$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements NotificationListener.NotificationHandler {
        public /* synthetic */ NotifCollection this$0;

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationChannelModified(String str, UserHandle userHandle, NotificationChannel notificationChannel, int i) {
            NotifCollection notifCollection = this.this$0;
            Assert.isMainThread();
            Queue queue = notifCollection.mEventQueue;
            ChannelChangedEvent channelChangedEvent = new ChannelChangedEvent("onNotificationChannelModified");
            channelChangedEvent.pkgName = str;
            channelChangedEvent.user = userHandle;
            channelChangedEvent.channel = notificationChannel;
            channelChangedEvent.modificationType = i;
            VarHandle.storeStoreFence();
            queue.add(channelChangedEvent);
            Trace.beginSection("NotifCollection.dispatchEventsAndAsynchronouslyRebuildList");
            notifCollection.dispatchEvents();
            Handler handler = notifCollection.mMainHandler;
            NotifCollection$$ExternalSyntheticLambda0 notifCollection$$ExternalSyntheticLambda0 = notifCollection.mRebuildListRunnable;
            if (!handler.hasCallbacks(notifCollection$$ExternalSyntheticLambda0)) {
                handler.postDelayed(notifCollection$$ExternalSyntheticLambda0, 1000L);
            }
            Trace.endSection();
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationPosted(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap) {
            NotifCollection notifCollection = this.this$0;
            notifCollection.getClass();
            Assert.isMainThread();
            String key = statusBarNotification.getKey();
            NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
            if (!rankingMap.getRanking(key, ranking)) {
                throw new IllegalArgumentException(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Ranking map doesn't contain key: ", key));
            }
            notifCollection.postNotification(ranking, statusBarNotification);
            notifCollection.applyRanking(rankingMap);
            notifCollection.dispatchEventsAndRebuildList("onNotificationPosted");
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationRankingUpdate(NotificationListenerService.RankingMap rankingMap) {
            NotifCollection notifCollection = this.this$0;
            Assert.isMainThread();
            Queue queue = notifCollection.mEventQueue;
            RankingUpdatedEvent rankingUpdatedEvent = new RankingUpdatedEvent("onRankingUpdate");
            rankingUpdatedEvent.rankingMap = rankingMap;
            VarHandle.storeStoreFence();
            queue.add(rankingUpdatedEvent);
            notifCollection.applyRanking(rankingMap);
            notifCollection.dispatchEventsAndRebuildList("onNotificationRankingUpdate");
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationRemoved(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap, int i) {
            NotifCollection notifCollection = this.this$0;
            Assert.isMainThread();
            NotifCollectionLogger notifCollectionLogger = notifCollection.mLogger;
            LogBuffer logBuffer = notifCollectionLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda0(7), null);
            String key = statusBarNotification.getKey();
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = key != null ? key.replace("\n", "") : null;
            logMessageImpl.int1 = i;
            logBuffer.commit(logMessageObtain);
            NotificationEntry notificationEntry = (NotificationEntry) ((ArrayMap) notifCollection.mNotificationSet).get(statusBarNotification.getKey());
            if (notificationEntry != null) {
                notificationEntry.mCancellationReason = i;
                notifCollection.tryRemoveNotification(notificationEntry);
                notifCollection.applyRanking(rankingMap);
                notifCollection.dispatchEventsAndRebuildList("onNotificationRemoved");
                return;
            }
            LogBuffer logBuffer2 = notifCollectionLogger.buffer;
            LogMessage logMessageObtain2 = logBuffer2.obtain("NotifCollection", LogLevel.ERROR, new NotifCollectionLogger$$ExternalSyntheticLambda0(4), null);
            String key2 = statusBarNotification.getKey();
            String strReplace = key2 != null ? key2.replace("\n", "") : null;
            LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
            logMessageImpl2.str1 = strReplace;
            logMessageImpl2.int1 = i;
            logBuffer2.commit(logMessageObtain2);
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationsInitialized() {
            ((SystemClockImpl) this.this$0.mClock).getClass();
            android.os.SystemClock.elapsedRealtime();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BundleDismissalRunnable extends DismissalRunnable {
        public final BundleEntry mBundleEntry;
        public final String mLabel;
        public final OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0 mStatsCreator;

        public BundleDismissalRunnable(BundleEntry bundleEntry, OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0 onUserInteractionCallbackImpl$$ExternalSyntheticLambda0) {
            super();
            this.mBundleEntry = bundleEntry;
            this.mStatsCreator = onUserInteractionCallbackImpl$$ExternalSyntheticLambda0;
            this.mLabel = "<FutureBundleDismissal@" + Integer.toHexString(hashCode()) + " key=" + bundleEntry.key + " reason=" + NotifCollectionLoggerKt.cancellationReasonDebugString(24) + ">";
        }

        @Override // com.android.systemui.statusbar.notification.collection.NotifCollection.DismissalRunnable
        public final String getLabel() {
            return this.mLabel;
        }

        @Override // com.android.systemui.statusbar.notification.collection.NotifCollection.DismissalRunnable
        public final void onUiCancel() {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.mBundleEntry.children.iterator();
            while (it.hasNext()) {
                NotificationEntry representativeEntry = ((ListEntry) it.next()).getRepresentativeEntry();
                if (representativeEntry != null) {
                    NotificationEntry notificationEntryFetchSummaryToDismiss = NotifCollection.this.fetchSummaryToDismiss(representativeEntry);
                    if (notificationEntryFetchSummaryToDismiss != null) {
                        NotifCollection.this.mLogger.logBundleDismissal(this, notificationEntryFetchSummaryToDismiss, "summary");
                        arrayList.add(new EntryWithDismissStats(OnUserInteractionCallbackImpl.$r8$lambda$uLuCy0mTzW1z4nEMCho8OT7yHl0(this.mStatsCreator.f$0, notificationEntryFetchSummaryToDismiss), notificationEntryFetchSummaryToDismiss.key, notificationEntryFetchSummaryToDismiss.hashCode()));
                    }
                    NotifCollection.this.mLogger.logBundleDismissal(this, representativeEntry, "entry");
                    arrayList.add(new EntryWithDismissStats(OnUserInteractionCallbackImpl.$r8$lambda$uLuCy0mTzW1z4nEMCho8OT7yHl0(this.mStatsCreator.f$0, representativeEntry), representativeEntry.key, representativeEntry.hashCode()));
                }
            }
            NotifCollection.this.dismissNotifications(arrayList, true);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class DismissalRunnable implements Runnable {
        public boolean mDidRun;

        public DismissalRunnable() {
        }

        public abstract String getLabel();

        public abstract void onUiCancel();

        @Override // java.lang.Runnable
        public final void run() {
            Assert.isMainThread();
            if (!this.mDidRun) {
                this.mDidRun = true;
                onUiCancel();
            } else {
                LogBuffer logBuffer = NotifCollection.this.mLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("NotifCollection", LogLevel.WARNING, new NotifCollectionLogger$$ExternalSyntheticLambda0(23), null);
                ((LogMessageImpl) logMessageObtain).str1 = getLabel();
                logBuffer.commit(logMessageObtain);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FutureDismissal extends DismissalRunnable {
        public boolean mDidSystemServerCancel;
        public final NotificationEntry mEntry;
        public final String mLabel;
        public final OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0 mStatsCreator;
        public final NotificationEntry mSummaryToDismiss;

        public FutureDismissal(NotificationEntry notificationEntry, int i, OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0 onUserInteractionCallbackImpl$$ExternalSyntheticLambda0) {
            super();
            this.mEntry = notificationEntry;
            this.mStatsCreator = onUserInteractionCallbackImpl$$ExternalSyntheticLambda0;
            NotificationEntry notificationEntryFetchSummaryToDismiss = NotifCollection.this.fetchSummaryToDismiss(notificationEntry);
            this.mSummaryToDismiss = notificationEntryFetchSummaryToDismiss;
            this.mLabel = "<FutureDismissal@" + Integer.toHexString(hashCode()) + " entry=" + NotificationUtils.logKey(notificationEntry) + " reason=" + NotifCollectionLoggerKt.cancellationReasonDebugString(i) + " summary=" + NotificationUtils.logKey(notificationEntryFetchSummaryToDismiss) + ">";
        }

        @Override // com.android.systemui.statusbar.notification.collection.NotifCollection.DismissalRunnable
        public final String getLabel() {
            return this.mLabel;
        }

        @Override // com.android.systemui.statusbar.notification.collection.NotifCollection.DismissalRunnable
        public final void onUiCancel() {
            NotifCollection.this.mFutureDismissals.remove(this.mEntry.key);
            NotificationEntry entry = NotifCollection.this.getEntry(this.mEntry.key);
            OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0 onUserInteractionCallbackImpl$$ExternalSyntheticLambda0 = this.mStatsCreator;
            DismissedByUserStats dismissedByUserStats$r8$lambda$uLuCy0mTzW1z4nEMCho8OT7yHl0 = OnUserInteractionCallbackImpl.$r8$lambda$uLuCy0mTzW1z4nEMCho8OT7yHl0(onUserInteractionCallbackImpl$$ExternalSyntheticLambda0.f$0, this.mEntry);
            NotificationEntry notificationEntry = this.mSummaryToDismiss;
            if (notificationEntry != null) {
                NotificationEntry entry2 = NotifCollection.this.getEntry(notificationEntry.key);
                if (entry2 == this.mSummaryToDismiss) {
                    NotifCollection.this.mLogger.logFutureDismissalDismissing(this, "summary");
                    NotifCollection notifCollection = NotifCollection.this;
                    NotificationEntry notificationEntry2 = this.mSummaryToDismiss;
                    notifCollection.dismissNotification(notificationEntry2, OnUserInteractionCallbackImpl.$r8$lambda$uLuCy0mTzW1z4nEMCho8OT7yHl0(this.mStatsCreator.f$0, notificationEntry2));
                } else {
                    NotifCollection.this.mLogger.logFutureDismissalMismatchedEntry(this, "summary", entry2);
                }
            }
            if (this.mDidSystemServerCancel) {
                LogBuffer logBuffer = NotifCollection.this.mLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("NotifCollection", LogLevel.DEBUG, new NotifCollectionLogger$$ExternalSyntheticLambda3(7), null);
                ((LogMessageImpl) logMessageObtain).str1 = this.mLabel;
                logBuffer.commit(logMessageObtain);
                return;
            }
            if (entry != this.mEntry) {
                NotifCollection.this.mLogger.logFutureDismissalMismatchedEntry(this, "entry", entry);
            } else {
                NotifCollection.this.mLogger.logFutureDismissalDismissing(this, "entry");
                NotifCollection.this.dismissNotification(this.mEntry, dismissedByUserStats$r8$lambda$uLuCy0mTzW1z4nEMCho8OT7yHl0);
            }
        }
    }

    static {
        TimeUnit.SECONDS.toMillis(5L);
    }

    public NotifCollection(IStatusBarService iStatusBarService, SystemClock systemClock, NotifCollectionLogger notifCollectionLogger, Handler handler, Executor executor, LogBufferEulogizer logBufferEulogizer, DumpManager dumpManager, NotificationDismissibilityProviderImpl notificationDismissibilityProviderImpl, BundleInteractionLogger bundleInteractionLogger) {
        ArrayMap arrayMap = new ArrayMap();
        this.mNotificationSet = arrayMap;
        this.mReadOnlyNotificationSet = Collections.unmodifiableCollection(arrayMap.values());
        this.mFutureDismissals = new HashMap();
        this.mNotifCollectionListeners = new NamedListenerSet();
        this.mLifetimeExtenders = new ArrayList();
        this.mDismissInterceptors = new ArrayList();
        this.mEventQueue = new ArrayDeque();
        NotifCollection$$ExternalSyntheticLambda0 notifCollection$$ExternalSyntheticLambda0 = new NotifCollection$$ExternalSyntheticLambda0();
        notifCollection$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mRebuildListRunnable = notifCollection$$ExternalSyntheticLambda0;
        this.mAttached = false;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNotifHandler = anonymousClass1;
        this.mStatusBarService = iStatusBarService;
        this.mClock = systemClock;
        this.mLogger = notifCollectionLogger;
        this.mMainHandler = handler;
        this.mBgExecutor = executor;
        this.mEulogizer = logBufferEulogizer;
        this.mDumpManager = dumpManager;
        NotifCollectionInconsistencyTracker notifCollectionInconsistencyTracker = new NotifCollectionInconsistencyTracker();
        notifCollectionInconsistencyTracker.logger = notifCollectionLogger;
        EmptySet emptySet = EmptySet.INSTANCE;
        notifCollectionInconsistencyTracker.notificationsWithoutRankings = emptySet;
        notifCollectionInconsistencyTracker.missingNotifications = emptySet;
        VarHandle.storeStoreFence();
        this.mInconsistencyTracker = notifCollectionInconsistencyTracker;
        this.mDismissibilityProvider = notificationDismissibilityProviderImpl;
        this.mBundleLogger = bundleInteractionLogger;
    }

    public static boolean hasFlag(NotificationEntry notificationEntry, int i) {
        return (notificationEntry.mSbn.getNotification().flags & i) != 0;
    }

    public static boolean shouldAutoDismissChildren(NotificationEntry notificationEntry, String str) {
        if (!notificationEntry.mSbn.getGroupKey().equals(str) || notificationEntry.mSbn.getNotification().isGroupSummary() || hasFlag(notificationEntry, 2) || hasFlag(notificationEntry, LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT) || hasFlag(notificationEntry, LineageHardwareManager.FEATURE_AUTO_CONTRAST) || hasFlag(notificationEntry, 32)) {
            return false;
        }
        return (notificationEntry.mRanking.getChannel() == null || !notificationEntry.mRanking.getChannel().isImportantConversation()) && notificationEntry.mDismissState != NotificationEntry.DismissState.DISMISSED;
    }

    public final void applyRanking(NotificationListenerService.RankingMap rankingMap) {
        Set setKeySet;
        ArrayMap arrayMap = null;
        for (NotificationEntry notificationEntry : ((ArrayMap) this.mNotificationSet).values()) {
            boolean zIsCanceled = notificationEntry.isCanceled();
            String str = notificationEntry.key;
            if (!zIsCanceled) {
                NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
                if (rankingMap.getRanking(str, ranking)) {
                    notificationEntry.setRanking(ranking);
                    String overrideGroupKey = ranking.getOverrideGroupKey();
                    if (!Objects.equals(notificationEntry.mSbn.getOverrideGroupKey(), overrideGroupKey)) {
                        notificationEntry.mSbn.setOverrideGroupKey(overrideGroupKey);
                    }
                } else {
                    if (arrayMap == null) {
                        arrayMap = new ArrayMap();
                    }
                    arrayMap.put(str, notificationEntry);
                }
            }
        }
        NotifCollectionInconsistencyTracker notifCollectionInconsistencyTracker = this.mInconsistencyTracker;
        NotifCollection$$ExternalSyntheticLambda3 notifCollection$$ExternalSyntheticLambda3 = notifCollectionInconsistencyTracker.collectedKeySetAccessor;
        if (notifCollection$$ExternalSyntheticLambda3 == null) {
            notifCollection$$ExternalSyntheticLambda3 = null;
        }
        Set setKeySet2 = ((ArrayMap) ((Map) notifCollection$$ExternalSyntheticLambda3.f$0)).keySet();
        NotifCollection$$ExternalSyntheticLambda3 notifCollection$$ExternalSyntheticLambda32 = notifCollectionInconsistencyTracker.coalescedKeySetAccessor;
        Set set = (Set) (notifCollection$$ExternalSyntheticLambda32 != null ? notifCollection$$ExternalSyntheticLambda32 : null).invoke();
        Sequence sequenceAsSequence = ArraysKt.asSequence(rankingMap.getOrderedKeys());
        NotifCollectionInconsistencyTracker$$ExternalSyntheticLambda0 notifCollectionInconsistencyTracker$$ExternalSyntheticLambda0 = new NotifCollectionInconsistencyTracker$$ExternalSyntheticLambda0(0);
        notifCollectionInconsistencyTracker$$ExternalSyntheticLambda0.f$0 = setKeySet2;
        VarHandle.storeStoreFence();
        FilteringSequence filteringSequenceFilter = SequencesKt.filter(sequenceAsSequence, notifCollectionInconsistencyTracker$$ExternalSyntheticLambda0);
        NotifCollectionInconsistencyTracker$$ExternalSyntheticLambda0 notifCollectionInconsistencyTracker$$ExternalSyntheticLambda02 = new NotifCollectionInconsistencyTracker$$ExternalSyntheticLambda0(1);
        notifCollectionInconsistencyTracker$$ExternalSyntheticLambda02.f$0 = set;
        VarHandle.storeStoreFence();
        Set set2 = SequencesKt.toSet(SequencesKt.filter(filteringSequenceFilter, notifCollectionInconsistencyTracker$$ExternalSyntheticLambda02));
        notifCollectionInconsistencyTracker.maybeLogMissingNotifications(notifCollectionInconsistencyTracker.missingNotifications, set2);
        notifCollectionInconsistencyTracker.missingNotifications = set2;
        notifCollectionInconsistencyTracker.maybeLogInconsistentRankings(notifCollectionInconsistencyTracker.notificationsWithoutRankings, arrayMap != null ? arrayMap : MapsKt.emptyMap(), rankingMap);
        if (arrayMap == null || (setKeySet = arrayMap.keySet()) == null) {
            setKeySet = EmptySet.INSTANCE;
        }
        notifCollectionInconsistencyTracker.notificationsWithoutRankings = setKeySet;
        if (arrayMap != null) {
            for (NotificationEntry notificationEntry2 : arrayMap.values()) {
                notificationEntry2.mCancellationReason = 0;
                tryRemoveNotification(notificationEntry2);
            }
        }
        this.mEventQueue.add(new RankingAppliedEvent("onRankingApplied"));
    }

    public final void cancelDismissInterception(NotificationEntry notificationEntry) {
        this.mAmDispatchingToOtherCode = true;
        Iterator it = notificationEntry.mDismissInterceptors.iterator();
        while (it.hasNext()) {
            ((BubbleCoordinator.AnonymousClass2) it.next()).this$0.mInterceptedDismissalEntries.remove(notificationEntry.key);
        }
        this.mAmDispatchingToOtherCode = false;
        notificationEntry.mDismissInterceptors.clear();
    }

    public final void cancelLifetimeExtension(NotificationEntry notificationEntry) {
        this.mAmDispatchingToOtherCode = true;
        Iterator it = notificationEntry.mLifetimeExtenders.iterator();
        while (it.hasNext()) {
            ((NotifLifetimeExtender) it.next()).cancelLifetimeExtension$1(notificationEntry);
        }
        this.mAmDispatchingToOtherCode = false;
        notificationEntry.mLifetimeExtenders.clear();
    }

    public final void checkForReentrantCall() {
        if (this.mAmDispatchingToOtherCode) {
            IllegalStateException illegalStateException = new IllegalStateException("Reentrant call detected");
            this.mEulogizer.record(illegalStateException);
            throw illegalStateException;
        }
    }

    public final void dismissNotification(NotificationEntry notificationEntry, DismissedByUserStats dismissedByUserStats) {
        dismissNotifications(List.of(new EntryWithDismissStats(dismissedByUserStats, notificationEntry.key, notificationEntry.hashCode())), false);
    }

    public final void dismissNotifications(List list, boolean z) {
        int i;
        NotificationEntry notificationEntryFetchSummaryToDismiss;
        Assert.isMainThread();
        checkForReentrantCall();
        HashSet hashSet = new HashSet(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NotificationEntry notificationEntry = (NotificationEntry) ((ArrayMap) this.mNotificationSet).get(((EntryWithDismissStats) it.next()).key);
            if (notificationEntry != null) {
                hashSet.add(notificationEntry);
            }
        }
        ArrayList arrayList = new ArrayList(list.size() + 1);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            EntryWithDismissStats entryWithDismissStats = (EntryWithDismissStats) it2.next();
            arrayList.add(entryWithDismissStats);
            NotificationEntry notificationEntry2 = (NotificationEntry) ((ArrayMap) this.mNotificationSet).get(entryWithDismissStats.key);
            if (notificationEntry2 != null && (notificationEntryFetchSummaryToDismiss = fetchSummaryToDismiss(notificationEntry2)) != null) {
                String str = notificationEntryFetchSummaryToDismiss.key;
                if (!hashSet.contains(notificationEntryFetchSummaryToDismiss)) {
                    DismissedByUserStats dismissedByUserStats = entryWithDismissStats.stats;
                    arrayList.add(new EntryWithDismissStats(new DismissedByUserStats(dismissedByUserStats.dismissalSurface, NotificationVisibility.obtain(str, notificationEntryFetchSummaryToDismiss.mRanking.getRank(), dismissedByUserStats.notificationVisibility.count, false)), str, notificationEntryFetchSummaryToDismiss.hashCode()));
                }
            }
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (i = 0; i < arrayList.size(); i++) {
            EntryWithDismissStats entryWithDismissStats2 = (EntryWithDismissStats) arrayList.get(i);
            String str2 = entryWithDismissStats2.key;
            int i2 = entryWithDismissStats2.entryHashCode;
            DismissedByUserStats dismissedByUserStats2 = entryWithDismissStats2.stats;
            Objects.requireNonNull(dismissedByUserStats2);
            NotificationEntry notificationEntry3 = (NotificationEntry) ((ArrayMap) this.mNotificationSet).get(str2);
            NotifCollectionLogger notifCollectionLogger = this.mLogger;
            if (notificationEntry3 == null) {
                LogBuffer logBuffer = notifCollectionLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda0(15), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = NotificationUtils.logKey(str2);
                logMessageImpl.int1 = i;
                logMessageImpl.int2 = size;
                logBuffer.commit(logMessageObtain);
            } else {
                if (i2 != notificationEntry3.hashCode()) {
                    IllegalStateException illegalStateException = new IllegalStateException("Invalid entry: different stored and dismissed entries for " + NotificationUtils.logKey(str2) + " (" + i + "/" + size + ") dismissed=@" + Integer.toHexString(i2) + " stored=@" + Integer.toHexString(notificationEntry3.hashCode()));
                    this.mEulogizer.record(illegalStateException);
                    throw illegalStateException;
                }
                NotificationEntry.DismissState dismissState = notificationEntry3.mDismissState;
                if (dismissState == NotificationEntry.DismissState.DISMISSED) {
                    LogBuffer logBuffer2 = notifCollectionLogger.buffer;
                    LogMessage logMessageObtain2 = logBuffer2.obtain("NotifCollection", LogLevel.DEBUG, new NotifCollectionLogger$$ExternalSyntheticLambda0(29), null);
                    String strLogKey = NotificationUtils.logKey(notificationEntry3);
                    LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                    logMessageImpl2.str1 = strLogKey;
                    logMessageImpl2.int1 = i;
                    logMessageImpl2.int2 = size;
                    logBuffer2.commit(logMessageObtain2);
                } else {
                    if (dismissState == NotificationEntry.DismissState.PARENT_DISMISSED) {
                        LogBuffer logBuffer3 = notifCollectionLogger.buffer;
                        LogMessage logMessageObtain3 = logBuffer3.obtain("NotifCollection", LogLevel.DEBUG, new NotifCollectionLogger$$ExternalSyntheticLambda0(13), null);
                        LogMessageImpl logMessageImpl3 = (LogMessageImpl) logMessageObtain3;
                        logMessageImpl3.str1 = NotificationUtils.logKey(notificationEntry3);
                        logMessageImpl3.int1 = i;
                        logMessageImpl3.int2 = size;
                        PipelineEntry pipelineEntry = notificationEntry3.attachState.parent;
                        String strLogKey2 = "(null)";
                        if (pipelineEntry instanceof GroupEntry) {
                            NotificationEntry notificationEntry4 = ((GroupEntry) pipelineEntry).mSummary;
                            if (notificationEntry4 == null || (strLogKey = NotificationUtils.logKey(notificationEntry4)) == null) {
                            }
                            logMessageImpl3.str2 = strLogKey;
                            logBuffer3.commit(logMessageObtain3);
                        } else if (pipelineEntry instanceof BundleEntry) {
                            strLogKey2 = NotificationUtils.logKey(pipelineEntry);
                        }
                        String strLogKey3 = strLogKey2;
                        logMessageImpl3.str2 = strLogKey3;
                        logBuffer3.commit(logMessageObtain3);
                    }
                    updateDismissInterceptors(notificationEntry3);
                    if (((ArrayList) notificationEntry3.mDismissInterceptors).size() > 0) {
                        LogBuffer logBuffer4 = notifCollectionLogger.buffer;
                        LogMessage logMessageObtain4 = logBuffer4.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda0(20), null);
                        String strLogKey4 = NotificationUtils.logKey(notificationEntry3);
                        LogMessageImpl logMessageImpl4 = (LogMessageImpl) logMessageObtain4;
                        logMessageImpl4.str1 = strLogKey4;
                        logMessageImpl4.int1 = i;
                        logMessageImpl4.int2 = size;
                        logBuffer4.commit(logMessageObtain4);
                    } else {
                        arrayList2.add(notificationEntry3);
                        if (!notificationEntry3.isCanceled()) {
                            Executor executor = this.mBgExecutor;
                            NotifCollection$$ExternalSyntheticLambda5 notifCollection$$ExternalSyntheticLambda5 = new NotifCollection$$ExternalSyntheticLambda5();
                            notifCollection$$ExternalSyntheticLambda5.f$0 = this;
                            notifCollection$$ExternalSyntheticLambda5.f$1 = notificationEntry3;
                            notifCollection$$ExternalSyntheticLambda5.f$2 = dismissedByUserStats2;
                            notifCollection$$ExternalSyntheticLambda5.f$3 = z;
                            notifCollection$$ExternalSyntheticLambda5.f$4 = i;
                            notifCollection$$ExternalSyntheticLambda5.f$5 = size;
                            VarHandle.storeStoreFence();
                            executor.execute(notifCollection$$ExternalSyntheticLambda5);
                        }
                    }
                }
            }
        }
        locallyDismissNotifications(arrayList2, z);
        dispatchEventsAndRebuildList("dismissNotifications");
    }

    public final void dispatchEvents() {
        Trace.beginSection("NotifCollection.dispatchEvents");
        this.mAmDispatchingToOtherCode = true;
        while (!this.mEventQueue.isEmpty()) {
            NotifEvent notifEvent = (NotifEvent) ((ArrayDeque) this.mEventQueue).remove();
            NamedListenerSet namedListenerSet = this.mNotifCollectionListeners;
            String str = notifEvent.traceName;
            boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
            if (zIsTagEnabled) {
                Trace.traceBegin(4096L, str);
            }
            try {
                for (NamedListenerSet.NamedListener namedListener : namedListenerSet.listeners) {
                    String str2 = namedListener.name;
                    Object obj = namedListener.listener;
                    zIsTagEnabled = Trace.isTagEnabled(4096L);
                    if (zIsTagEnabled) {
                        Trace.traceBegin(4096L, str2);
                    }
                    try {
                        notifEvent.dispatchToListener((NotifCollectionListener) obj);
                        if (zIsTagEnabled) {
                            Trace.traceEnd(4096L);
                        }
                    } finally {
                        if (zIsTagEnabled) {
                            Trace.traceEnd(4096L);
                        }
                    }
                }
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mAmDispatchingToOtherCode = false;
        Trace.endSection();
    }

    public final void dispatchEventsAndRebuildList(String str) {
        Trace.beginSection("NotifCollection.dispatchEventsAndRebuildList");
        Handler handler = this.mMainHandler;
        NotifCollection$$ExternalSyntheticLambda0 notifCollection$$ExternalSyntheticLambda0 = this.mRebuildListRunnable;
        if (handler.hasCallbacks(notifCollection$$ExternalSyntheticLambda0)) {
            handler.removeCallbacks(notifCollection$$ExternalSyntheticLambda0);
        }
        dispatchEvents();
        ShadeListBuilder.AnonymousClass1 anonymousClass1 = this.mBuildListener;
        if (anonymousClass1 != null) {
            anonymousClass1.onBuildList(this.mReadOnlyNotificationSet, str);
        }
        Trace.endSection();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        Assert.isMainThread();
        ArrayList arrayList = new ArrayList(this.mReadOnlyNotificationSet);
        arrayList.sort(Comparator.comparing(new NotifCollection$$ExternalSyntheticLambda1()));
        printWriter.println("\tNotifCollection unsorted/unfiltered notifications: " + arrayList.size());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            ListDumper.dumpEntry((PipelineEntry) arrayList.get(i), Integer.toString(i), "\t\t", sb, false, false);
        }
        printWriter.println(sb.toString());
        NotifCollectionInconsistencyTracker notifCollectionInconsistencyTracker = this.mInconsistencyTracker;
        notifCollectionInconsistencyTracker.getClass();
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        Set set = notifCollectionInconsistencyTracker.notificationsWithoutRankings;
        indentingPrintWriterAsIndenting.append("notificationsWithoutRankings").append((CharSequence) ": ").println(set.size());
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                indentingPrintWriterAsIndenting.println(it.next());
            }
            indentingPrintWriterAsIndenting.decreaseIndent();
            Set set2 = notifCollectionInconsistencyTracker.missingNotifications;
            indentingPrintWriterAsIndenting.append("missingNotifications").append((CharSequence) ": ").println(set2.size());
            indentingPrintWriterAsIndenting.increaseIndent();
            try {
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    indentingPrintWriterAsIndenting.println(it2.next());
                }
            } finally {
                indentingPrintWriterAsIndenting.decreaseIndent();
            }
        } finally {
            indentingPrintWriterAsIndenting.decreaseIndent();
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
    public final void dumpPipeline(PipelineDumper pipelineDumper) {
        pipelineDumper.dump(this.mNotifCollectionListeners, "notifCollectionListeners");
        pipelineDumper.dump(this.mLifetimeExtenders, "lifetimeExtenders");
        pipelineDumper.dump(this.mDismissInterceptors, "dismissInterceptors");
        pipelineDumper.dump(this.mBuildListener, "buildListener");
    }

    public final NotificationEntry fetchSummaryToDismiss(NotificationEntry notificationEntry) {
        if (isOnlyChildInGroup(notificationEntry)) {
            String groupKey = notificationEntry.mSbn.getGroupKey();
            Stream stream = ((ArrayMap) this.mNotificationSet).values().stream();
            NotifCollection$$ExternalSyntheticLambda7 notifCollection$$ExternalSyntheticLambda7 = new NotifCollection$$ExternalSyntheticLambda7(1);
            notifCollection$$ExternalSyntheticLambda7.f$0 = groupKey;
            VarHandle.storeStoreFence();
            NotificationEntry notificationEntry2 = (NotificationEntry) stream.filter(notifCollection$$ExternalSyntheticLambda7).filter(new NotifCollection$$ExternalSyntheticLambda8(1)).findFirst().orElse(null);
            if (notificationEntry2 != null) {
                NotificationDismissibilityProviderImpl notificationDismissibilityProviderImpl = this.mDismissibilityProvider;
                if (!notificationDismissibilityProviderImpl.nonDismissableEntryKeys.contains(notificationEntry2.key)) {
                    return notificationEntry2;
                }
            }
        }
        return null;
    }

    public final NotificationEntry getEntry(String str) {
        return (NotificationEntry) ((ArrayMap) this.mNotificationSet).get(str);
    }

    public final boolean isOnlyChildInGroup(NotificationEntry notificationEntry) {
        String groupKey = notificationEntry.mSbn.getGroupKey();
        int i = 0;
        if (((ArrayMap) this.mNotificationSet).get(notificationEntry.key) == notificationEntry) {
            Stream stream = ((ArrayMap) this.mNotificationSet).values().stream();
            NotifCollection$$ExternalSyntheticLambda7 notifCollection$$ExternalSyntheticLambda7 = new NotifCollection$$ExternalSyntheticLambda7(i);
            notifCollection$$ExternalSyntheticLambda7.f$0 = groupKey;
            VarHandle.storeStoreFence();
            if (stream.filter(notifCollection$$ExternalSyntheticLambda7).filter(new NotifCollection$$ExternalSyntheticLambda8(0)).count() == 1) {
                return true;
            }
        }
        return false;
    }

    public final void locallyDismissNotifications(List list, boolean z) {
        NotifCollectionLogger notifCollectionLogger;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) list;
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            int size2 = arrayList2.size();
            notifCollectionLogger = this.mLogger;
            if (i >= size2) {
                break;
            }
            NotificationEntry notificationEntry = (NotificationEntry) arrayList2.get(i);
            NotificationEntry notificationEntry2 = (NotificationEntry) ((ArrayMap) this.mNotificationSet).get(notificationEntry.key);
            if (notificationEntry2 == null) {
                LogBuffer logBuffer = notifCollectionLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda0(19), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
                logMessageImpl.int1 = i;
                logMessageImpl.int2 = size;
                logBuffer.commit(logMessageObtain);
            } else if (notificationEntry2 != notificationEntry) {
                LogBuffer logBuffer2 = notifCollectionLogger.buffer;
                LogMessage logMessageObtain2 = logBuffer2.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda0(24), null);
                LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                logMessageImpl2.str1 = NotificationUtils.logKey(notificationEntry);
                logMessageImpl2.int1 = i;
                logMessageImpl2.int2 = size;
                logMessageImpl2.str2 = Integer.toHexString(notificationEntry.hashCode());
                logMessageImpl2.str3 = Integer.toHexString(notificationEntry2.hashCode());
                logBuffer2.commit(logMessageObtain2);
            }
            NotificationEntry.DismissState dismissState = notificationEntry.mDismissState;
            NotificationEntry.DismissState dismissState2 = NotificationEntry.DismissState.DISMISSED;
            NotificationEntry.DismissState dismissState3 = NotificationEntry.DismissState.PARENT_DISMISSED;
            if (dismissState == dismissState2) {
                LogBuffer logBuffer3 = notifCollectionLogger.buffer;
                LogMessage logMessageObtain3 = logBuffer3.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda0(16), null);
                LogMessageImpl logMessageImpl3 = (LogMessageImpl) logMessageObtain3;
                logMessageImpl3.str1 = NotificationUtils.logKey(notificationEntry);
                logMessageImpl3.int1 = i;
                logMessageImpl3.int2 = size;
                logBuffer3.commit(logMessageObtain3);
            } else if (dismissState == dismissState3) {
                LogBuffer logBuffer4 = notifCollectionLogger.buffer;
                LogMessage logMessageObtain4 = logBuffer4.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda3(3), null);
                LogMessageImpl logMessageImpl4 = (LogMessageImpl) logMessageObtain4;
                logMessageImpl4.str1 = NotificationUtils.logKey(notificationEntry);
                logMessageImpl4.int1 = i;
                logMessageImpl4.int2 = size;
                logBuffer4.commit(logMessageObtain4);
            }
            notificationEntry.setDismissState(z ? dismissState3 : dismissState2);
            LogBuffer logBuffer5 = notifCollectionLogger.buffer;
            LogBuffer logBuffer6 = notifCollectionLogger.buffer;
            LogMessage logMessageObtain5 = logBuffer5.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda3(2), null);
            LogMessageImpl logMessageImpl5 = (LogMessageImpl) logMessageObtain5;
            logMessageImpl5.str1 = NotificationUtils.logKey(notificationEntry);
            logMessageImpl5.int1 = i;
            logMessageImpl5.int2 = size;
            logBuffer5.commit(logMessageObtain5);
            if (notificationEntry.isCanceled()) {
                arrayList.add(notificationEntry);
            } else if (notificationEntry.mSbn.getNotification().isGroupSummary()) {
                for (NotificationEntry notificationEntry3 : ((ArrayMap) this.mNotificationSet).values()) {
                    if (shouldAutoDismissChildren(notificationEntry3, notificationEntry.mSbn.getGroupKey())) {
                        NotificationEntry.DismissState dismissState4 = notificationEntry3.mDismissState;
                        if (dismissState4 == dismissState2) {
                            LogMessage logMessageObtain6 = logBuffer6.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda0(18), null);
                            LogMessageImpl logMessageImpl6 = (LogMessageImpl) logMessageObtain6;
                            logMessageImpl6.str1 = NotificationUtils.logKey(notificationEntry3);
                            logMessageImpl6.str2 = NotificationUtils.logKey(notificationEntry);
                            logMessageImpl6.int1 = i;
                            logMessageImpl6.int2 = size;
                            logBuffer6.commit(logMessageObtain6);
                        } else if (dismissState4 == dismissState3) {
                            LogMessage logMessageObtain7 = logBuffer6.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda0(12), null);
                            LogMessageImpl logMessageImpl7 = (LogMessageImpl) logMessageObtain7;
                            logMessageImpl7.str1 = NotificationUtils.logKey(notificationEntry3);
                            logMessageImpl7.str2 = NotificationUtils.logKey(notificationEntry);
                            logMessageImpl7.int1 = i;
                            logMessageImpl7.int2 = size;
                            logBuffer6.commit(logMessageObtain7);
                        }
                        notificationEntry3.setDismissState(dismissState3);
                        LogMessage logMessageObtain8 = logBuffer6.obtain("NotifCollection", LogLevel.DEBUG, new NotifCollectionLogger$$ExternalSyntheticLambda0(27), null);
                        LogMessageImpl logMessageImpl8 = (LogMessageImpl) logMessageObtain8;
                        logMessageImpl8.str1 = NotificationUtils.logKey(notificationEntry3);
                        logMessageImpl8.str2 = NotificationUtils.logKey(notificationEntry);
                        logMessageImpl8.int1 = i;
                        logMessageImpl8.int2 = size;
                        logBuffer6.commit(logMessageObtain8);
                        if (notificationEntry3.isCanceled()) {
                            arrayList.add(notificationEntry3);
                        }
                    }
                }
            }
            i++;
        }
        int size3 = arrayList.size();
        int i2 = 0;
        while (i2 < size3) {
            Object obj = arrayList.get(i2);
            i2++;
            NotificationEntry notificationEntry4 = (NotificationEntry) obj;
            LogBuffer logBuffer7 = notifCollectionLogger.buffer;
            LogMessage logMessageObtain9 = logBuffer7.obtain("NotifCollection", LogLevel.DEBUG, new NotifCollectionLogger$$ExternalSyntheticLambda0(21), null);
            ((LogMessageImpl) logMessageObtain9).str1 = NotificationUtils.logKey(notificationEntry4);
            logBuffer7.commit(logMessageObtain9);
            tryRemoveNotification(notificationEntry4);
        }
    }

    public final void postNotification(NotificationListenerService.Ranking ranking, StatusBarNotification statusBarNotification) {
        NotificationEntry notificationEntry = (NotificationEntry) ((ArrayMap) this.mNotificationSet).get(statusBarNotification.getKey());
        NotificationEntry.DismissState dismissState = NotificationEntry.DismissState.NOT_DISMISSED;
        NotifCollectionLogger notifCollectionLogger = this.mLogger;
        if (notificationEntry != null) {
            UpdateSource updateSource = statusBarNotification.getPostTime() == notificationEntry.mSbn.getPostTime() ? UpdateSource.SystemServer : UpdateSource.App;
            if (notificationEntry.mDismissState == dismissState) {
                LogBuffer logBuffer = notifCollectionLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda0(10), null);
                ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(notificationEntry);
                logBuffer.commit(logMessageObtain);
            } else {
                notificationEntry.setDismissState(dismissState);
                if (notificationEntry.mSbn.getNotification().isGroupSummary()) {
                    for (NotificationEntry notificationEntry2 : ((ArrayMap) this.mNotificationSet).values()) {
                        if (notificationEntry2.mSbn.getGroupKey().equals(notificationEntry.mSbn.getGroupKey()) && notificationEntry2.mDismissState == NotificationEntry.DismissState.PARENT_DISMISSED) {
                            notificationEntry2.setDismissState(dismissState);
                        }
                    }
                }
            }
            cancelLifetimeExtension(notificationEntry);
            cancelDismissInterception(notificationEntry);
            notificationEntry.mCancellationReason = -1;
            notificationEntry.setSbn(statusBarNotification);
            this.mEventQueue.add(new BindEntryEvent(notificationEntry, statusBarNotification));
            LogBuffer logBuffer2 = notifCollectionLogger.buffer;
            LogMessage logMessageObtain2 = logBuffer2.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda0(5), null);
            ((LogMessageImpl) logMessageObtain2).str1 = NotificationUtils.logKey(notificationEntry);
            logBuffer2.commit(logMessageObtain2);
            this.mEventQueue.add(new EntryUpdatedEvent(notificationEntry, updateSource));
            return;
        }
        ((SystemClockImpl) this.mClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        String key = statusBarNotification.getKey();
        Objects.requireNonNull(key);
        NotificationEntry notificationEntry3 = new NotificationEntry(key, jElapsedRealtime);
        notificationEntry3.mLifetimeExtenders = new ArrayList();
        notificationEntry3.mDismissInterceptors = new ArrayList();
        notificationEntry3.mCancellationReason = -1;
        notificationEntry3.mDismissState = dismissState;
        notificationEntry3.mIcons = new IconPack(false, null, null, null, null, null);
        notificationEntry3.lastFullScreenIntentLaunchTime = -2000L;
        notificationEntry3.remoteInputs = null;
        notificationEntry3.mCachedContrastColor = 1;
        notificationEntry3.mCachedContrastColorIsFor = 1;
        notificationEntry3.mRunningTask = null;
        notificationEntry3.lastRemoteInputSent = -2000L;
        notificationEntry3.mHeadsUpStatusBarText = StateFlowKt.MutableStateFlow(null);
        notificationEntry3.mHeadsUpStatusBarTextPublic = StateFlowKt.MutableStateFlow(null);
        notificationEntry3.mSensitive = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        notificationEntry3.mIsDemoted = false;
        notificationEntry3.timeAddedToBundle = new Pair(null, 0L);
        notificationEntry3.setSbn(statusBarNotification);
        notificationEntry3.setRanking(ranking);
        RemoteInputEntryAdapter remoteInputEntryAdapter = new RemoteInputEntryAdapter();
        remoteInputEntryAdapter.entry = notificationEntry3;
        VarHandle.storeStoreFence();
        notificationEntry3.mRemoteInputEntryAdapter = remoteInputEntryAdapter;
        VarHandle.storeStoreFence();
        Queue queue = this.mEventQueue;
        InitEntryEvent initEntryEvent = new InitEntryEvent("onEntryInit");
        initEntryEvent.entry = notificationEntry3;
        VarHandle.storeStoreFence();
        queue.add(initEntryEvent);
        this.mEventQueue.add(new BindEntryEvent(notificationEntry3, statusBarNotification));
        ((ArrayMap) this.mNotificationSet).put(statusBarNotification.getKey(), notificationEntry3);
        LogBuffer logBuffer3 = notifCollectionLogger.buffer;
        LogMessage logMessageObtain3 = logBuffer3.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda0(2), null);
        ((LogMessageImpl) logMessageObtain3).str1 = NotificationUtils.logKey(notificationEntry3);
        logBuffer3.commit(logMessageObtain3);
        Queue queue2 = this.mEventQueue;
        EntryAddedEvent entryAddedEvent = new EntryAddedEvent("onEntryAdded");
        entryAddedEvent.entry = notificationEntry3;
        VarHandle.storeStoreFence();
        queue2.add(entryAddedEvent);
    }

    public final boolean tryRemoveNotification(NotificationEntry notificationEntry) {
        Map map = this.mNotificationSet;
        String str = notificationEntry.key;
        NotificationEntry notificationEntry2 = (NotificationEntry) ((ArrayMap) map).get(str);
        if (notificationEntry2 == null) {
            Log.wtf("NotifCollection", "TRY REMOVE non-existent notification " + NotificationUtils.logKey(notificationEntry));
            return false;
        }
        LogBufferEulogizer logBufferEulogizer = this.mEulogizer;
        if (notificationEntry2 != notificationEntry) {
            IllegalStateException illegalStateException = new IllegalStateException("Mismatched stored and tryRemoved entries for key " + NotificationUtils.logKey(notificationEntry) + ": stored=@" + Integer.toHexString(notificationEntry2.hashCode()) + " tryRemoved=@" + Integer.toHexString(notificationEntry.hashCode()));
            logBufferEulogizer.record(illegalStateException);
            throw illegalStateException;
        }
        if (!notificationEntry.isCanceled()) {
            IllegalStateException illegalStateException2 = new IllegalStateException("Cannot remove notification " + NotificationUtils.logKey(notificationEntry) + ": has not been marked for removal");
            logBufferEulogizer.record(illegalStateException2);
            throw illegalStateException2;
        }
        int i = 1;
        boolean z = notificationEntry.mDismissState != NotificationEntry.DismissState.NOT_DISMISSED;
        int i2 = notificationEntry.mCancellationReason;
        boolean z2 = i2 == 1 || i2 == 2;
        NotifCollectionLogger notifCollectionLogger = this.mLogger;
        if (z || z2) {
            cancelLifetimeExtension(notificationEntry);
        } else {
            notificationEntry.mLifetimeExtenders.clear();
            this.mAmDispatchingToOtherCode = true;
            for (NotifLifetimeExtender notifLifetimeExtender : this.mLifetimeExtenders) {
                if (notifLifetimeExtender.maybeExtendLifetime(notificationEntry, notificationEntry.mCancellationReason)) {
                    LogBuffer logBuffer = notifCollectionLogger.buffer;
                    LogMessage logMessageObtain = logBuffer.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda0(8), null);
                    LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                    logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
                    logMessageImpl.str2 = notifLifetimeExtender.getName();
                    logBuffer.commit(logMessageObtain);
                    notificationEntry.mLifetimeExtenders.add(notifLifetimeExtender);
                }
            }
            this.mAmDispatchingToOtherCode = false;
        }
        if (((ArrayList) notificationEntry.mLifetimeExtenders).size() > 0) {
            return false;
        }
        LogBuffer logBuffer2 = notifCollectionLogger.buffer;
        LogMessage logMessageObtain2 = logBuffer2.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda0(3), null);
        ((LogMessageImpl) logMessageObtain2).str1 = NotificationUtils.logKey(notificationEntry);
        logBuffer2.commit(logMessageObtain2);
        ((ArrayMap) this.mNotificationSet).remove(str);
        cancelDismissInterception(notificationEntry);
        Queue queue = this.mEventQueue;
        int i3 = notificationEntry.mCancellationReason;
        EntryRemovedEvent entryRemovedEvent = new EntryRemovedEvent("onEntryRemoved ".concat(NotifCollectionLoggerKt.cancellationReasonDebugString(i3)));
        entryRemovedEvent.entry = notificationEntry;
        entryRemovedEvent.reason = i3;
        VarHandle.storeStoreFence();
        queue.add(entryRemovedEvent);
        Queue queue2 = this.mEventQueue;
        CleanUpEntryEvent cleanUpEntryEvent = new CleanUpEntryEvent("onEntryCleanUp");
        cleanUpEntryEvent.entry = notificationEntry;
        VarHandle.storeStoreFence();
        queue2.add(cleanUpEntryEvent);
        FutureDismissal futureDismissal = (FutureDismissal) this.mFutureDismissals.remove(str);
        if (futureDismissal != null) {
            int i4 = notificationEntry.mCancellationReason;
            Assert.isMainThread();
            if (futureDismissal.mDidSystemServerCancel) {
                LogBuffer logBuffer3 = NotifCollection.this.mLogger.buffer;
                LogMessage logMessageObtain3 = logBuffer3.obtain("NotifCollection", LogLevel.WARNING, new NotifCollectionLogger$$ExternalSyntheticLambda0(26), null);
                ((LogMessageImpl) logMessageObtain3).str1 = futureDismissal.mLabel;
                logBuffer3.commit(logMessageObtain3);
                return true;
            }
            LogBuffer logBuffer4 = NotifCollection.this.mLogger.buffer;
            LogMessage logMessageObtain4 = logBuffer4.obtain("NotifCollection", LogLevel.DEBUG, new NotifCollectionLogger$$ExternalSyntheticLambda3(i), null);
            LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain4;
            logMessageImpl2.str1 = futureDismissal.mLabel;
            logMessageImpl2.int1 = i4;
            logBuffer4.commit(logMessageObtain4);
            futureDismissal.mDidSystemServerCancel = true;
        }
        return true;
    }

    public final void updateDismissInterceptors(NotificationEntry notificationEntry) {
        ArrayList arrayList;
        List list = notificationEntry.mDismissInterceptors;
        String str = notificationEntry.key;
        list.clear();
        this.mAmDispatchingToOtherCode = true;
        for (BubbleCoordinator.AnonymousClass2 anonymousClass2 : this.mDismissInterceptors) {
            BubbleCoordinator bubbleCoordinator = anonymousClass2.this$0;
            if (bubbleCoordinator.mBubblesManagerOptional.isPresent()) {
                BubblesManager bubblesManager = (BubblesManager) bubbleCoordinator.mBubblesManagerOptional.get();
                bubblesManager.getClass();
                List attachedNotifChildren = notificationEntry.getAttachedNotifChildren();
                Object obj = null;
                if (attachedNotifChildren != null) {
                    arrayList = new ArrayList();
                    int i = 0;
                    while (true) {
                        ArrayList arrayList2 = (ArrayList) attachedNotifChildren;
                        if (i >= arrayList2.size()) {
                            break;
                        }
                        arrayList.add(bubblesManager.notifToBubbleEntry((NotificationEntry) arrayList2.get(i)));
                        i++;
                    }
                } else {
                    arrayList = null;
                }
                Bubbles bubbles = bubblesManager.mBubbles;
                BubbleEntry bubbleEntryNotifToBubbleEntry = bubblesManager.notifToBubbleEntry(notificationEntry);
                BubblesManager$$ExternalSyntheticLambda2 bubblesManager$$ExternalSyntheticLambda2 = new BubblesManager$$ExternalSyntheticLambda2();
                bubblesManager$$ExternalSyntheticLambda2.f$0 = bubblesManager;
                bubblesManager$$ExternalSyntheticLambda2.f$1 = attachedNotifChildren;
                bubblesManager$$ExternalSyntheticLambda2.f$2 = notificationEntry;
                VarHandle.storeStoreFence();
                Executor executor = bubblesManager.mSysuiMainExecutor;
                BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) bubbles;
                bubblesImpl.getClass();
                BubbleController$BubblesImpl$$ExternalSyntheticLambda19 bubbleController$BubblesImpl$$ExternalSyntheticLambda19 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda19();
                bubbleController$BubblesImpl$$ExternalSyntheticLambda19.f$0 = executor;
                bubbleController$BubblesImpl$$ExternalSyntheticLambda19.f$1 = bubblesManager$$ExternalSyntheticLambda2;
                VarHandle.storeStoreFence();
                ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
                BubbleController$BubblesImpl$$ExternalSyntheticLambda20 bubbleController$BubblesImpl$$ExternalSyntheticLambda20 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda20();
                bubbleController$BubblesImpl$$ExternalSyntheticLambda20.f$0 = bubblesImpl;
                bubbleController$BubblesImpl$$ExternalSyntheticLambda20.f$1 = bubbleEntryNotifToBubbleEntry;
                bubbleController$BubblesImpl$$ExternalSyntheticLambda20.f$2 = arrayList;
                bubbleController$BubblesImpl$$ExternalSyntheticLambda20.f$3 = bubbleController$BubblesImpl$$ExternalSyntheticLambda19;
                VarHandle.storeStoreFence();
                shellExecutor.getClass();
                Object[] objArr = (Object[]) Array.newInstance((Class<?>) Boolean.class, 1);
                CountDownLatch countDownLatch = new CountDownLatch(1);
                ShellExecutor$$ExternalSyntheticLambda1 shellExecutor$$ExternalSyntheticLambda1 = new ShellExecutor$$ExternalSyntheticLambda1();
                shellExecutor$$ExternalSyntheticLambda1.f$0 = objArr;
                shellExecutor$$ExternalSyntheticLambda1.f$1 = bubbleController$BubblesImpl$$ExternalSyntheticLambda20;
                shellExecutor$$ExternalSyntheticLambda1.f$2 = countDownLatch;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(shellExecutor$$ExternalSyntheticLambda1);
                try {
                    countDownLatch.await();
                    obj = objArr[0];
                } catch (InterruptedException unused) {
                }
                if (((Boolean) obj).booleanValue()) {
                    bubbleCoordinator.mInterceptedDismissalEntries.add(str);
                    notificationEntry.mDismissInterceptors.add(anonymousClass2);
                }
            }
            bubbleCoordinator.mInterceptedDismissalEntries.remove(str);
        }
        this.mAmDispatchingToOtherCode = false;
    }
}
