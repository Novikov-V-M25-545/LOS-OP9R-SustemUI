package com.android.systemui.statusbar.notification.collection.coordinator;

import android.app.Notification;
import android.app.NotificationChannel;
import android.os.Trace;
import android.service.notification.NotificationListenerService;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.InflationTask;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListAttachState;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifInflaterImpl;
import com.android.systemui.statusbar.notification.collection.NotifInflaterLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.inflation.BindEventManagerImpl;
import com.android.systemui.statusbar.notification.collection.inflation.NotifInflater;
import com.android.systemui.statusbar.notification.collection.inflation.NotifUiAdjustment;
import com.android.systemui.statusbar.notification.collection.inflation.NotifUiAdjustmentProvider;
import com.android.systemui.statusbar.notification.collection.inflation.NotificationRowBinderImpl;
import com.android.systemui.statusbar.notification.collection.inflation.NotificationRowBinderLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.render.NotifViewBarn;
import com.android.systemui.statusbar.notification.row.BigPictureIconManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotifInflationErrorManager;
import com.android.systemui.statusbar.notification.row.RowContentBindParams;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import com.android.systemui.statusbar.notification.row.icon.AppIconProvider;
import com.android.systemui.statusbar.notification.row.icon.NotificationIconStyleProvider;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionController;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;
import com.android.systemui.util.ListenerSet;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class PreparationCoordinator implements Coordinator {
    public final NotifUiAdjustmentProvider mAdjustmentProvider;
    public final AppIconProvider mAppIconProvider;
    public final BindEventManagerImpl mBindEventManager;
    public final int mChildBindCutoff;
    public final AnonymousClass4 mInflationErrorListener;
    public final PreparationCoordinatorLogger mLogger;
    public final long mMaxGroupInflationDelay;
    public final AnonymousClass1 mNotifCollectionListener;
    public final NotifInflationErrorManager mNotifErrorManager;
    public final NotifInflater mNotifInflater;
    public final AnonymousClass3 mNotifInflatingFilter;
    public final AnonymousClass2 mNotifInflationErrorFilter;
    public final NotificationIconStyleProvider mNotificationIconStyleProvider;
    public final IStatusBarService mStatusBarService;
    public final NotifViewBarn mViewBarn;
    public final ArrayMap mInflationStates = new ArrayMap();
    public final ArrayMap mInflationAdjustments = new ArrayMap();
    public final ArraySet mInflatingNotifs = new ArraySet();

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements NotifCollectionListener {
        public /* synthetic */ PreparationCoordinator this$0;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryCleanUp(NotificationEntry notificationEntry) {
            PreparationCoordinator preparationCoordinator = this.this$0;
            preparationCoordinator.mInflationStates.remove(notificationEntry);
            preparationCoordinator.mViewBarn.rowMap.remove(notificationEntry.key);
            preparationCoordinator.mInflationAdjustments.remove(notificationEntry);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryInit(NotificationEntry notificationEntry) {
            this.this$0.mInflationStates.put(notificationEntry, 0);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
            this.this$0.abortInflation(notificationEntry, "entryRemoved reason=" + i);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryUpdated(NotificationEntry notificationEntry) {
            PreparationCoordinator preparationCoordinator = this.this$0;
            preparationCoordinator.abortInflation(notificationEntry, "entryUpdated");
            int inflationState = preparationCoordinator.getInflationState(notificationEntry);
            if (inflationState == 1) {
                preparationCoordinator.mInflationStates.put(notificationEntry, 2);
            } else if (inflationState == -1) {
                preparationCoordinator.mInflationStates.put(notificationEntry, 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinator$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 {
        public /* synthetic */ PreparationCoordinator this$0;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinator$2] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinator$3] */
    public PreparationCoordinator(PreparationCoordinatorLogger preparationCoordinatorLogger, NotifInflater notifInflater, NotifInflationErrorManager notifInflationErrorManager, NotifViewBarn notifViewBarn, NotifUiAdjustmentProvider notifUiAdjustmentProvider, IStatusBarService iStatusBarService, BindEventManagerImpl bindEventManagerImpl, AppIconProvider appIconProvider, NotificationIconStyleProvider notificationIconStyleProvider, int i, long j) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNotifCollectionListener = anonymousClass1;
        this.mNotifInflationErrorFilter = new NotifFilter() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinator.2
            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
            public final boolean shouldFilterOut(NotificationEntry notificationEntry, long j2) {
                return PreparationCoordinator.this.getInflationState(notificationEntry) == -1;
            }
        };
        this.mNotifInflatingFilter = new NotifFilter() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinator.3
            public final Map mIsDelayedGroupCache = new ArrayMap();

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.Pluggable
            public final void onCleanup() {
                ((ArrayMap) this.mIsDelayedGroupCache).clear();
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
            public final boolean shouldFilterOut(NotificationEntry notificationEntry, long j2) {
                boolean z;
                int inflationState;
                PipelineEntry pipelineEntry = notificationEntry.attachState.parent;
                Objects.requireNonNull(pipelineEntry);
                Boolean boolValueOf = (Boolean) ((ArrayMap) this.mIsDelayedGroupCache).get(pipelineEntry);
                PreparationCoordinator preparationCoordinator = PreparationCoordinator.this;
                if (boolValueOf == null && (pipelineEntry instanceof GroupEntry)) {
                    GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                    PreparationCoordinatorLogger preparationCoordinatorLogger2 = preparationCoordinator.mLogger;
                    if (groupEntry == GroupEntry.ROOT_ENTRY || groupEntry.previousAttachState.parent != null) {
                        z = false;
                        boolValueOf = Boolean.valueOf(z);
                        ((ArrayMap) this.mIsDelayedGroupCache).put(groupEntry, boolValueOf);
                    } else {
                        if (j2 - groupEntry.creationTime > preparationCoordinator.mMaxGroupInflationDelay) {
                            LogBuffer logBuffer = preparationCoordinatorLogger2.buffer;
                            LogMessage logMessageObtain = logBuffer.obtain("PreparationCoordinator", LogLevel.WARNING, new PreparationCoordinatorLogger$$ExternalSyntheticLambda0(1), null);
                            ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(groupEntry);
                            logBuffer.commit(logMessageObtain);
                        } else {
                            NotificationEntry notificationEntry2 = groupEntry.mSummary;
                            if (notificationEntry2 == null || (inflationState = preparationCoordinator.getInflationState(notificationEntry2)) == 1 || inflationState == 2) {
                                for (NotificationEntry notificationEntry3 : groupEntry.mUnmodifiableChildren) {
                                    if (preparationCoordinator.mInflatingNotifs.contains(notificationEntry3) && notificationEntry3.previousAttachState.parent == null) {
                                        preparationCoordinatorLogger2.logDelayingGroupRelease(groupEntry, notificationEntry3);
                                    }
                                }
                                LogBuffer logBuffer2 = preparationCoordinatorLogger2.buffer;
                                LogMessage logMessageObtain2 = logBuffer2.obtain("PreparationCoordinator", LogLevel.DEBUG, new PreparationCoordinatorLogger$$ExternalSyntheticLambda0(3), null);
                                ((LogMessageImpl) logMessageObtain2).str1 = NotificationUtils.logKey(groupEntry);
                                logBuffer2.commit(logMessageObtain2);
                            } else {
                                preparationCoordinatorLogger2.logDelayingGroupRelease(groupEntry, groupEntry.mSummary);
                            }
                            z = true;
                            boolValueOf = Boolean.valueOf(z);
                            ((ArrayMap) this.mIsDelayedGroupCache).put(groupEntry, boolValueOf);
                        }
                        z = false;
                        boolValueOf = Boolean.valueOf(z);
                        ((ArrayMap) this.mIsDelayedGroupCache).put(groupEntry, boolValueOf);
                    }
                }
                int inflationState2 = preparationCoordinator.getInflationState(notificationEntry);
                if (inflationState2 == 1 || inflationState2 == 2) {
                    return boolValueOf != null && boolValueOf.booleanValue();
                }
                return true;
            }
        };
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mInflationErrorListener = anonymousClass4;
        this.mLogger = preparationCoordinatorLogger;
        this.mNotifInflater = notifInflater;
        this.mNotifErrorManager = notifInflationErrorManager;
        this.mViewBarn = notifViewBarn;
        this.mAdjustmentProvider = notifUiAdjustmentProvider;
        this.mStatusBarService = iStatusBarService;
        this.mChildBindCutoff = i;
        this.mMaxGroupInflationDelay = j;
        this.mBindEventManager = bindEventManagerImpl;
        this.mAppIconProvider = appIconProvider;
        this.mNotificationIconStyleProvider = notificationIconStyleProvider;
    }

    public static NotifInflater.Params getInflaterParams(NotifUiAdjustment notifUiAdjustment, String str) {
        boolean z = notifUiAdjustment.isMinimized;
        boolean z2 = notifUiAdjustment.isSnoozeEnabled;
        boolean z3 = notifUiAdjustment.isChildInGroup;
        boolean z4 = notifUiAdjustment.isGroupSummary;
        int i = notifUiAdjustment.redactionType;
        NotifInflater.Params params = new NotifInflater.Params();
        params.isMinimized = z;
        params.reason = str;
        params.showSnooze = z2;
        params.isChildInGroup = z3;
        params.isGroupSummary = z4;
        params.redactionType = i;
        VarHandle.storeStoreFence();
        return params;
    }

    public static String getPackage(ListEntry listEntry) {
        NotificationEntry representativeEntry = listEntry.getRepresentativeEntry();
        if (representativeEntry != null) {
            return representativeEntry.mSbn.getPackageName();
        }
        Log.wtf("PreparationCoordinator", "notification entry " + listEntry.key + " has no representative entry");
        return null;
    }

    public final void abortInflation(NotificationEntry notificationEntry, String str) {
        boolean z;
        NotifInflaterImpl notifInflaterImpl = (NotifInflaterImpl) this.mNotifInflater;
        notifInflaterImpl.getClass();
        InflationTask inflationTask = notificationEntry.mRunningTask;
        if (inflationTask != null) {
            inflationTask.abort();
            notificationEntry.mRunningTask = null;
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LogBuffer logBuffer = notifInflaterImpl.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("NotifInflater", LogLevel.DEBUG, new NotifInflaterLogger$$ExternalSyntheticLambda0(0), null);
            ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(notificationEntry);
            logBuffer.commit(logMessageObtain);
        }
        boolean zRemove = this.mInflatingNotifs.remove(notificationEntry);
        if (z || zRemove) {
            LogBuffer logBuffer2 = this.mLogger.buffer;
            LogMessage logMessageObtain2 = logBuffer2.obtain("PreparationCoordinator", LogLevel.DEBUG, new PreparationCoordinatorLogger$$ExternalSyntheticLambda0(0), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain2;
            logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
            logMessageImpl.str2 = str;
            logBuffer2.commit(logMessageObtain2);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        this.mNotifErrorManager.mListeners.add(this.mInflationErrorListener);
        PreparationCoordinator$$ExternalSyntheticLambda0 preparationCoordinator$$ExternalSyntheticLambda0 = new PreparationCoordinator$$ExternalSyntheticLambda0();
        preparationCoordinator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        NotifUiAdjustmentProvider notifUiAdjustmentProvider = this.mAdjustmentProvider;
        ListenerSet listenerSet = notifUiAdjustmentProvider.dirtyListeners;
        if (listenerSet.listeners.isEmpty()) {
            NotificationLockscreenUserManager notificationLockscreenUserManager = notifUiAdjustmentProvider.lockscreenUserManager;
            ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager).mNotifStateChangedListeners.addIfAbsent(notifUiAdjustmentProvider.notifStateChangedListener);
            SensitiveNotificationProtectionController sensitiveNotificationProtectionController = notifUiAdjustmentProvider.sensitiveNotifProtectionController;
            ((SensitiveNotificationProtectionControllerImpl) sensitiveNotificationProtectionController).mListeners.addIfAbsent(notifUiAdjustmentProvider.onSensitiveStateChangedListener);
            notifUiAdjustmentProvider.updateSnoozeEnabled();
            notifUiAdjustmentProvider.secureSettings.registerContentObserverForUserSync("show_notification_snooze", notifUiAdjustmentProvider.settingsObserver, -1);
        }
        listenerSet.addIfAbsent(preparationCoordinator$$ExternalSyntheticLambda0);
        notifPipeline.addCollectionListener(this.mNotifCollectionListener);
        PreparationCoordinator$$ExternalSyntheticLambda1 preparationCoordinator$$ExternalSyntheticLambda1 = new PreparationCoordinator$$ExternalSyntheticLambda1();
        preparationCoordinator$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeTransformGroupsListener(preparationCoordinator$$ExternalSyntheticLambda1);
        PreparationCoordinator$$ExternalSyntheticLambda2 preparationCoordinator$$ExternalSyntheticLambda2 = new PreparationCoordinator$$ExternalSyntheticLambda2();
        preparationCoordinator$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeFinalizeFilterListener(preparationCoordinator$$ExternalSyntheticLambda2);
        notifPipeline.addFinalizeFilter(this.mNotifInflationErrorFilter);
        notifPipeline.addFinalizeFilter(this.mNotifInflatingFilter);
    }

    public final int getInflationState(NotificationEntry notificationEntry) {
        Integer num = (Integer) this.mInflationStates.get(notificationEntry);
        Objects.requireNonNull(num, "Asking state of a notification preparation coordinator doesn't know about");
        return num.intValue();
    }

    public final void inflateEntry(NotificationEntry notificationEntry, NotifUiAdjustment notifUiAdjustment, String str) {
        Trace.beginSection("PrepCoord.inflateEntry");
        abortInflation(notificationEntry, str);
        this.mInflationAdjustments.put(notificationEntry, notifUiAdjustment);
        this.mInflatingNotifs.add(notificationEntry);
        NotifInflater.Params inflaterParams = getInflaterParams(notifUiAdjustment, str);
        PreparationCoordinator$$ExternalSyntheticLambda3 preparationCoordinator$$ExternalSyntheticLambda3 = new PreparationCoordinator$$ExternalSyntheticLambda3();
        preparationCoordinator$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        NotifInflaterImpl notifInflaterImpl = (NotifInflaterImpl) this.mNotifInflater;
        LogBuffer logBuffer = notifInflaterImpl.mLogger.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        LogMessage logMessageObtain = logBuffer.obtain("NotifInflater", logLevel, new NotifInflaterLogger$$ExternalSyntheticLambda0(3), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
        logMessageImpl.str2 = inflaterParams.reason;
        logBuffer.commit(logMessageObtain);
        notifInflaterImpl.inflateViewsImpl(notificationEntry, inflaterParams, preparationCoordinator$$ExternalSyntheticLambda3);
        LogMessage logMessageObtain2 = logBuffer.obtain("NotifInflater", logLevel, new NotifInflaterLogger$$ExternalSyntheticLambda0(6), null);
        ((LogMessageImpl) logMessageObtain2).str1 = NotificationUtils.logKey(notificationEntry);
        logBuffer.commit(logMessageObtain2);
        Trace.endSection();
    }

    public final void inflateRequiredGroupViews(GroupEntry groupEntry) {
        BigPictureIconManager bigPictureIconManager;
        Job job;
        NotificationEntry notificationEntry = groupEntry.mSummary;
        if (notificationEntry != null) {
            notificationEntry.mHasEverBeenGroupSummary = true;
        }
        List list = groupEntry.mUnmodifiableChildren;
        inflateRequiredNotifViews(notificationEntry);
        for (int i = 0; i < list.size(); i++) {
            NotificationEntry notificationEntry2 = (NotificationEntry) list.get(i);
            notificationEntry2.mHasEverBeenGroupChild = true;
            if (i < this.mChildBindCutoff) {
                inflateRequiredNotifViews(notificationEntry2);
            } else {
                if (this.mInflatingNotifs.contains(notificationEntry2)) {
                    abortInflation(notificationEntry2, "Past last visible group child");
                }
                int inflationState = getInflationState(notificationEntry2);
                if (inflationState == 1 || inflationState == 2) {
                    LogBuffer logBuffer = this.mLogger.buffer;
                    LogLevel logLevel = LogLevel.DEBUG;
                    LogMessage logMessageObtain = logBuffer.obtain("PreparationCoordinator", logLevel, new PreparationCoordinatorLogger$$ExternalSyntheticLambda0(4), null);
                    LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                    logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry2);
                    logMessageImpl.str2 = "Past last visible group child";
                    logBuffer.commit(logMessageObtain);
                    this.mViewBarn.rowMap.remove(notificationEntry2.key);
                    NotifInflaterImpl notifInflaterImpl = (NotifInflaterImpl) this.mNotifInflater;
                    LogBuffer logBuffer2 = notifInflaterImpl.mLogger.buffer;
                    LogMessage logMessageObtain2 = logBuffer2.obtain("NotifInflater", logLevel, new NotifInflaterLogger$$ExternalSyntheticLambda0(1), null);
                    ((LogMessageImpl) logMessageObtain2).str1 = NotificationUtils.logKey(notificationEntry2);
                    logBuffer2.commit(logMessageObtain2);
                    NotificationRowBinderImpl notificationRowBinderImpl = notifInflaterImpl.mNotificationRowBinder;
                    if (notificationRowBinderImpl == null) {
                        throw new RuntimeException("NotificationRowBinder must be attached before using NotifInflaterImpl.");
                    }
                    RowContentBindStage rowContentBindStage = notificationRowBinderImpl.mRowContentBindStage;
                    LogBuffer logBuffer3 = notificationRowBinderImpl.mLogger.buffer;
                    if (notificationEntry2.rowExists()) {
                        LogMessage logMessageObtain3 = logBuffer3.obtain("NotificationRowBinder", logLevel, new NotificationRowBinderLogger$$ExternalSyntheticLambda0(3), null);
                        ((LogMessageImpl) logMessageObtain3).str1 = NotificationUtils.logKey(notificationEntry2);
                        logBuffer3.commit(logMessageObtain3);
                        ExpandableNotificationRow expandableNotificationRow = notificationEntry2.row;
                        if (expandableNotificationRow != null && (bigPictureIconManager = expandableNotificationRow.mBigPictureIconManager) != null && (job = bigPictureIconManager.lastLoadingJob) != null) {
                            job.cancel(null);
                        }
                        RowContentBindParams rowContentBindParams = (RowContentBindParams) rowContentBindStage.getStageParams(notificationEntry2);
                        rowContentBindParams.markContentViewsFreeable(1);
                        rowContentBindParams.markContentViewsFreeable(2);
                        rowContentBindParams.markContentViewsFreeable(8);
                        rowContentBindParams.markContentViewsFreeable(16);
                        rowContentBindParams.markContentViewsFreeable(128);
                        rowContentBindStage.requestRebind(notificationEntry2, null);
                    } else {
                        LogMessage logMessageObtain4 = logBuffer3.obtain("NotificationRowBinder", logLevel, new NotificationRowBinderLogger$$ExternalSyntheticLambda0(2), null);
                        ((LogMessageImpl) logMessageObtain4).str1 = NotificationUtils.logKey(notificationEntry2);
                        logBuffer3.commit(logMessageObtain4);
                    }
                    this.mInflationStates.put(notificationEntry2, 0);
                }
            }
        }
    }

    public final void inflateRequiredNotifViews(NotificationEntry notificationEntry) {
        NotificationChannel channel;
        NotifUiAdjustmentProvider notifUiAdjustmentProvider = this.mAdjustmentProvider;
        notifUiAdjustmentProvider.getClass();
        String str = notificationEntry.key;
        List<Notification.Action> smartActions = notificationEntry.mRanking.getSmartActions();
        List<CharSequence> smartReplies = notificationEntry.mRanking.getSmartReplies();
        boolean zIsConversation = notificationEntry.mRanking.isConversation();
        boolean z = false;
        boolean z2 = notifUiAdjustmentProvider.isSnoozeSettingsEnabled && !notificationEntry.isCanceled();
        ListAttachState listAttachState = notificationEntry.attachState;
        NotifSection notifSection = listAttachState.section;
        if (notifSection == null) {
            throw new IllegalStateException("Entry must have a section to determine if minimized");
        }
        PipelineEntry pipelineEntry = listAttachState.parent;
        if (pipelineEntry == null) {
            throw new IllegalStateException("Entry must have a parent to determine if minimized");
        }
        Set set = notifUiAdjustmentProvider.sectionStyleProvider.lowPrioritySections;
        if (set == null) {
            set = null;
        }
        boolean zContains = set.contains(notifSection.sectioner);
        boolean zEquals = pipelineEntry.equals(GroupEntry.ROOT_ENTRY);
        GroupEntry groupEntry = pipelineEntry instanceof GroupEntry ? (GroupEntry) pipelineEntry : null;
        boolean zAreEqual = Intrinsics.areEqual(groupEntry != null ? groupEntry.mSummary : null, notificationEntry);
        if (zContains && (zEquals || zAreEqual)) {
            z = true;
        }
        int redactionType = ((SensitiveNotificationProtectionControllerImpl) notifUiAdjustmentProvider.sensitiveNotifProtectionController).shouldProtectNotification(notificationEntry) ? 1 : ((NotificationLockscreenUserManagerImpl) notifUiAdjustmentProvider.lockscreenUserManager).getRedactionType(notificationEntry);
        boolean z3 = notificationEntry.mHasEverBeenGroupChild;
        boolean z4 = notificationEntry.mHasEverBeenGroupSummary;
        String summarization = notificationEntry.mRanking.getSummarization();
        ArrayList arrayList = NotificationChannel.SYSTEM_RESERVED_IDS;
        NotificationListenerService.Ranking ranking = notificationEntry.mRanking;
        boolean zContains2 = arrayList.contains((ranking == null || (channel = ranking.getChannel()) == null) ? null : channel.getId());
        NotifUiAdjustment notifUiAdjustment = new NotifUiAdjustment();
        notifUiAdjustment.smartActions = smartActions;
        notifUiAdjustment.smartReplies = smartReplies;
        notifUiAdjustment.isConversation = zIsConversation;
        notifUiAdjustment.isSnoozeEnabled = z2;
        notifUiAdjustment.isMinimized = z;
        notifUiAdjustment.redactionType = redactionType;
        notifUiAdjustment.isChildInGroup = z3;
        notifUiAdjustment.isGroupSummary = z4;
        notifUiAdjustment.summarization = summarization;
        notifUiAdjustment.isBundled = zContains2;
        VarHandle.storeStoreFence();
        if (this.mInflatingNotifs.contains(notificationEntry)) {
            if (needToReinflate(notificationEntry, notifUiAdjustment, "Inflating notification has no adjustments")) {
                inflateEntry(notificationEntry, notifUiAdjustment, "adjustment changed while inflating");
                return;
            }
            return;
        }
        int iIntValue = ((Integer) this.mInflationStates.get(notificationEntry)).intValue();
        if (iIntValue == -1) {
            if (needToReinflate(notificationEntry, notifUiAdjustment, null)) {
                inflateEntry(notificationEntry, notifUiAdjustment, "adjustment changed after error");
            }
        } else {
            if (iIntValue == 0) {
                inflateEntry(notificationEntry, notifUiAdjustment, "entryAdded");
                return;
            }
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    return;
                }
                rebind(notificationEntry, notifUiAdjustment, "entryUpdated");
            } else if (needToReinflate(notificationEntry, notifUiAdjustment, "Fully inflated notification has no adjustments")) {
                rebind(notificationEntry, notifUiAdjustment, "adjustment changed after inflated");
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x005c, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x00ef, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean needToReinflate(com.android.systemui.statusbar.notification.collection.NotificationEntry r5, com.android.systemui.statusbar.notification.collection.inflation.NotifUiAdjustment r6, java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinator.needToReinflate(com.android.systemui.statusbar.notification.collection.NotificationEntry, com.android.systemui.statusbar.notification.collection.inflation.NotifUiAdjustment, java.lang.String):boolean");
    }

    public final void rebind(NotificationEntry notificationEntry, NotifUiAdjustment notifUiAdjustment, String str) {
        this.mInflationAdjustments.put(notificationEntry, notifUiAdjustment);
        this.mInflatingNotifs.add(notificationEntry);
        NotifInflater.Params inflaterParams = getInflaterParams(notifUiAdjustment, str);
        PreparationCoordinator$$ExternalSyntheticLambda3 preparationCoordinator$$ExternalSyntheticLambda3 = new PreparationCoordinator$$ExternalSyntheticLambda3();
        preparationCoordinator$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        NotifInflaterImpl notifInflaterImpl = (NotifInflaterImpl) this.mNotifInflater;
        LogBuffer logBuffer = notifInflaterImpl.mLogger.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        LogMessage logMessageObtain = logBuffer.obtain("NotifInflater", logLevel, new NotifInflaterLogger$$ExternalSyntheticLambda0(4), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
        logMessageImpl.str2 = inflaterParams.reason;
        logBuffer.commit(logMessageObtain);
        notifInflaterImpl.inflateViewsImpl(notificationEntry, inflaterParams, preparationCoordinator$$ExternalSyntheticLambda3);
        LogMessage logMessageObtain2 = logBuffer.obtain("NotifInflater", logLevel, new NotifInflaterLogger$$ExternalSyntheticLambda0(5), null);
        ((LogMessageImpl) logMessageObtain2).str1 = NotificationUtils.logKey(notificationEntry);
        logBuffer.commit(logMessageObtain2);
    }
}
