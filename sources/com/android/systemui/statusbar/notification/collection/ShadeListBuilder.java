package com.android.systemui.statusbar.notification.collection;

import android.os.Trace;
import android.service.notification.StatusBarNotification;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.internal.util.Preconditions;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.NotificationInteractionTracker;
import com.android.systemui.statusbar.notification.NotifPipelineFlags;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator;
import com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator$bundler$1;
import com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import com.android.systemui.statusbar.notification.collection.listbuilder.PipelineState;
import com.android.systemui.statusbar.notification.collection.listbuilder.SemiStableSort;
import com.android.systemui.statusbar.notification.collection.listbuilder.SemiStableSort$$ExternalSyntheticLambda3;
import com.android.systemui.statusbar.notification.collection.listbuilder.ShadeListBuilderLogger;
import com.android.systemui.statusbar.notification.collection.listbuilder.ShadeListBuilderLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.DefaultNotifStabilityManager;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.Pluggable;
import com.android.systemui.statusbar.notification.collection.render.RenderStageManager$attach$1;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.util.Assert;
import com.android.systemui.util.NamedListenerSet;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeListBuilder implements Dumpable, PipelineDumpable {
    public static final AnonymousClass2 DEFAULT_SECTIONER = new AnonymousClass2("UnknownSection", 0);
    public static final int MAX_CONSECUTIVE_REENTRANT_REBUILDS = 3;
    public Collection mAllEntries;
    public final boolean mAlwaysLogList;
    public final ShadeListBuilder$$ExternalSyntheticLambda2 mBundleChildrenComparator;
    public final NotifPipelineChoreographerImpl mChoreographer;
    public int mConsecutiveReentrantRebuilds;
    public final DumpManager mDumpManager;
    public final ShadeListBuilder$$ExternalSyntheticLambda2 mGroupChildrenComparator;
    public final Map mGroups;
    public final Map mIdToBundleEntry;
    public final NotificationInteractionTracker mInteractionTracker;
    public int mIterationCount;
    public final ShadeListBuilderLogger mLogger;
    public BundleCoordinator$bundler$1 mNotifBundler;
    public final List mNotifComparators;
    public final List mNotifFinalizeFilters;
    public final List mNotifPreGroupFilters;
    public final List mNotifPromoters;
    public final List mNotifSections;
    public VisualStabilityCoordinator.AnonymousClass2 mNotifStabilityManager;
    public final NamedListenerSet mOnBeforeFinalizeFilterListeners;
    public final NamedListenerSet mOnBeforeRenderListListeners;
    public final NamedListenerSet mOnBeforeSortListeners;
    public final NamedListenerSet mOnBeforeTransformGroupsListeners;
    public RenderStageManager$attach$1 mOnRenderListListener;
    public Collection mPendingEntries;
    public final PipelineState mPipelineState;
    public List mReadOnlyNewNotifList;
    public List mReadOnlyNotifList;
    public final AnonymousClass1 mReadyForBuildListener;
    public final SemiStableSort mSemiStableSort;
    public final ShadeListBuilder$$ExternalSyntheticLambda0 mStableOrder;
    public final SystemClock mSystemClock;
    public final ShadeListBuilder$$ExternalSyntheticLambda1 mTopLevelComparator;
    public final ArrayList mTempSectionMembers = new ArrayList();
    public List mNotifList = new ArrayList();
    public List mNewNotifList = new ArrayList();

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.ShadeListBuilder$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public /* synthetic */ ShadeListBuilder this$0;

        public final void onBuildList(Collection collection, String str) {
            Assert.isMainThread();
            ShadeListBuilder shadeListBuilder = this.this$0;
            shadeListBuilder.mPendingEntries = new ArrayList(collection);
            LogBuffer logBuffer = shadeListBuilder.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", LogLevel.INFO, new ShadeListBuilderLogger$$ExternalSyntheticLambda0(0), null);
            ((LogMessageImpl) logMessageObtain).str1 = str;
            logBuffer.commit(logMessageObtain);
            shadeListBuilder.rebuildListIfBefore(1);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.ShadeListBuilder$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends NotifSectioner {
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
        public final boolean isInSection(PipelineEntry pipelineEntry) {
            return true;
        }
    }

    /* JADX WARN: Type inference failed for: r1v25, types: [com.android.systemui.statusbar.notification.collection.ShadeListBuilder$$ExternalSyntheticLambda2] */
    /* JADX WARN: Type inference failed for: r1v26, types: [com.android.systemui.statusbar.notification.collection.ShadeListBuilder$$ExternalSyntheticLambda2] */
    public ShadeListBuilder(DumpManager dumpManager, NotifPipelineChoreographerImpl notifPipelineChoreographerImpl, NotifPipelineFlags notifPipelineFlags, NotificationInteractionTracker notificationInteractionTracker, ShadeListBuilderLogger shadeListBuilderLogger, SystemClock systemClock) {
        SemiStableSort semiStableSort = new SemiStableSort();
        final int i = 0;
        semiStableSort.preallocatedWorkspace$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.notification.collection.listbuilder.SemiStableSort$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return new ArrayList();
                    case 1:
                        return new ArrayList();
                    default:
                        return new HashMap();
                }
            }
        });
        final int i2 = 1;
        semiStableSort.preallocatedAdditions$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.notification.collection.listbuilder.SemiStableSort$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return new ArrayList();
                    case 1:
                        return new ArrayList();
                    default:
                        return new HashMap();
                }
            }
        });
        final int i3 = 2;
        semiStableSort.preallocatedMapToIndex$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.notification.collection.listbuilder.SemiStableSort$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return new ArrayList();
                    case 1:
                        return new ArrayList();
                    default:
                        return new HashMap();
                }
            }
        });
        SemiStableSort$$ExternalSyntheticLambda3 semiStableSort$$ExternalSyntheticLambda3 = new SemiStableSort$$ExternalSyntheticLambda3();
        semiStableSort$$ExternalSyntheticLambda3.f$0 = semiStableSort;
        VarHandle.storeStoreFence();
        semiStableSort.preallocatedMapToIndexComparator$delegate = LazyKt__LazyJVMKt.lazy(semiStableSort$$ExternalSyntheticLambda3);
        VarHandle.storeStoreFence();
        this.mSemiStableSort = semiStableSort;
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0 = new ShadeListBuilder$$ExternalSyntheticLambda0(0);
        shadeListBuilder$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mStableOrder = shadeListBuilder$$ExternalSyntheticLambda0;
        PipelineState pipelineState = new PipelineState();
        pipelineState.mState = 0;
        this.mPipelineState = pipelineState;
        this.mGroups = new ArrayMap();
        List list = Collections.EMPTY_LIST;
        this.mAllEntries = list;
        this.mPendingEntries = null;
        this.mIterationCount = 0;
        this.mNotifPreGroupFilters = new ArrayList();
        this.mNotifPromoters = new ArrayList();
        this.mNotifFinalizeFilters = new ArrayList();
        this.mNotifComparators = new ArrayList();
        this.mNotifSections = new ArrayList();
        this.mIdToBundleEntry = new HashMap();
        this.mOnBeforeTransformGroupsListeners = new NamedListenerSet();
        this.mOnBeforeSortListeners = new NamedListenerSet();
        this.mOnBeforeFinalizeFilterListeners = new NamedListenerSet();
        this.mOnBeforeRenderListListeners = new NamedListenerSet();
        this.mReadOnlyNotifList = Collections.unmodifiableList(this.mNotifList);
        this.mReadOnlyNewNotifList = Collections.unmodifiableList(this.mNewNotifList);
        this.mConsecutiveReentrantRebuilds = 0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mReadyForBuildListener = anonymousClass1;
        ShadeListBuilder$$ExternalSyntheticLambda1 shadeListBuilder$$ExternalSyntheticLambda1 = new ShadeListBuilder$$ExternalSyntheticLambda1();
        shadeListBuilder$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mTopLevelComparator = shadeListBuilder$$ExternalSyntheticLambda1;
        this.mGroupChildrenComparator = new Comparator() { // from class: com.android.systemui.statusbar.notification.collection.ShadeListBuilder$$ExternalSyntheticLambda2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        NotificationEntry notificationEntry = (NotificationEntry) obj;
                        NotificationEntry notificationEntry2 = (NotificationEntry) obj2;
                        notificationEntry.getClass();
                        int rank = notificationEntry.mRanking.getRank();
                        notificationEntry2.getClass();
                        int iCompare = Integer.compare(rank, notificationEntry2.mRanking.getRank());
                        return iCompare != 0 ? iCompare : Long.compare(notificationEntry.mSbn.getNotification().getWhen(), notificationEntry2.mSbn.getNotification().getWhen()) * (-1);
                    default:
                        ListEntry listEntry = (ListEntry) obj;
                        ListEntry listEntry2 = (ListEntry) obj2;
                        int iCompare2 = Integer.compare(listEntry.getRepresentativeEntry().mRanking.getRank(), listEntry2.getRepresentativeEntry().mRanking.getRank());
                        return iCompare2 != 0 ? iCompare2 : Long.compare(listEntry.getRepresentativeEntry().mSbn.getNotification().getWhen(), listEntry2.getRepresentativeEntry().mSbn.getNotification().getWhen()) * (-1);
                }
            }
        };
        this.mBundleChildrenComparator = new Comparator() { // from class: com.android.systemui.statusbar.notification.collection.ShadeListBuilder$$ExternalSyntheticLambda2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        NotificationEntry notificationEntry = (NotificationEntry) obj;
                        NotificationEntry notificationEntry2 = (NotificationEntry) obj2;
                        notificationEntry.getClass();
                        int rank = notificationEntry.mRanking.getRank();
                        notificationEntry2.getClass();
                        int iCompare = Integer.compare(rank, notificationEntry2.mRanking.getRank());
                        return iCompare != 0 ? iCompare : Long.compare(notificationEntry.mSbn.getNotification().getWhen(), notificationEntry2.mSbn.getNotification().getWhen()) * (-1);
                    default:
                        ListEntry listEntry = (ListEntry) obj;
                        ListEntry listEntry2 = (ListEntry) obj2;
                        int iCompare2 = Integer.compare(listEntry.getRepresentativeEntry().mRanking.getRank(), listEntry2.getRepresentativeEntry().mRanking.getRank());
                        return iCompare2 != 0 ? iCompare2 : Long.compare(listEntry.getRepresentativeEntry().mSbn.getNotification().getWhen(), listEntry2.getRepresentativeEntry().mSbn.getNotification().getWhen()) * (-1);
                }
            }
        };
        this.mSystemClock = systemClock;
        this.mLogger = shadeListBuilderLogger;
        this.mAlwaysLogList = ((FeatureFlagsClassicDebug) notifPipelineFlags.featureFlags).isEnabledInternal(Flags.NOTIFICATION_PIPELINE_DEVELOPER_LOGGING);
        this.mInteractionTracker = notificationInteractionTracker;
        this.mChoreographer = notifPipelineChoreographerImpl;
        this.mDumpManager = dumpManager;
        setSectioners(list);
    }

    public static void annulAddition(PipelineEntry pipelineEntry) {
        ListAttachState listAttachState = pipelineEntry.attachState;
        listAttachState.parent = null;
        listAttachState.section = null;
        listAttachState.promoter = null;
        listAttachState.stableIndex = -1;
    }

    public static void applyFilterToGroup(GroupEntry groupEntry, long j, List list) {
        NotificationEntry notificationEntry = groupEntry.mSummary;
        if (applyFilters(notificationEntry, j, list)) {
            groupEntry.setSummary(null);
            annulAddition(notificationEntry);
        }
        List rawChildren = groupEntry.getRawChildren();
        for (int size = rawChildren.size() - 1; size >= 0; size--) {
            NotificationEntry notificationEntry2 = (NotificationEntry) rawChildren.get(size);
            if (applyFilters(notificationEntry2, j, list)) {
                rawChildren.remove(notificationEntry2);
                annulAddition(notificationEntry2);
            }
        }
    }

    public static boolean applyFilters(NotificationEntry notificationEntry, long j, List list) {
        NotifFilter notifFilter;
        ExpandableNotificationRow expandableNotificationRow;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                notifFilter = null;
                break;
            }
            notifFilter = (NotifFilter) list.get(i);
            if (notifFilter.shouldFilterOut(notificationEntry, j)) {
                String str = notificationEntry.key;
                break;
            }
            String str2 = notificationEntry.key;
            i++;
        }
        notificationEntry.attachState.excludingFilter = notifFilter;
        if (notifFilter != null && (expandableNotificationRow = notificationEntry.row) != null) {
            expandableNotificationRow.initializationTime = -1L;
        }
        return notifFilter != null;
    }

    public static void callOnCleanup(List list) {
        for (int i = 0; i < list.size(); i++) {
            ((Pluggable) list.get(i)).onCleanup();
        }
    }

    public static boolean isSorted(List list, Comparator comparator) {
        if (list.size() <= 1) {
            return true;
        }
        Iterator it = list.iterator();
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public static void setEntrySection(PipelineEntry pipelineEntry, NotifSection notifSection) {
        NotificationEntry representativeEntry;
        pipelineEntry.attachState.section = notifSection;
        ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
        if (listEntryAsListEntry == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null) {
            return;
        }
        representativeEntry.attachState.section = notifSection;
        if (notifSection != null) {
            representativeEntry.bucket = notifSection.bucket;
        }
    }

    public final void applyNewNotifList() {
        this.mNotifList.clear();
        List list = this.mNotifList;
        this.mNotifList = this.mNewNotifList;
        this.mNewNotifList = list;
        List list2 = this.mReadOnlyNotifList;
        this.mReadOnlyNotifList = this.mReadOnlyNewNotifList;
        this.mReadOnlyNewNotifList = list2;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("\tShadeListBuilder shade notifications:");
        Assert.isMainThread();
        PipelineState pipelineState = this.mPipelineState;
        pipelineState.requireState();
        if (this.mReadOnlyNotifList.size() == 0) {
            printWriter.println("\t\t None");
        }
        Assert.isMainThread();
        pipelineState.requireState();
        printWriter.println(ListDumper.dumpTree(this.mReadOnlyNotifList, this.mInteractionTracker, "\t\t", ""));
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
    public final void dumpPipeline(PipelineDumper pipelineDumper) {
        pipelineDumper.dump(this.mChoreographer, "choreographer");
        pipelineDumper.dump(this.mNotifPreGroupFilters, "notifPreGroupFilters");
        pipelineDumper.dump(this.mOnBeforeTransformGroupsListeners, "onBeforeTransformGroupsListeners");
        pipelineDumper.dump(this.mNotifPromoters, "notifPromoters");
        pipelineDumper.dump(this.mOnBeforeSortListeners, "onBeforeSortListeners");
        pipelineDumper.dump(this.mNotifSections, "notifSections");
        pipelineDumper.dump(this.mNotifComparators, "notifComparators");
        pipelineDumper.dump(this.mOnBeforeFinalizeFilterListeners, "onBeforeFinalizeFilterListeners");
        pipelineDumper.dump(this.mNotifFinalizeFilters, "notifFinalizeFilters");
        pipelineDumper.dump(this.mOnBeforeRenderListListeners, "onBeforeRenderListListeners");
        pipelineDumper.dump(this.mOnRenderListListener, "onRenderListListener");
    }

    public final void filterNotifs(Collection collection, List list, List list2) {
        Trace.beginSection("ShadeListBuilder.filterNotifs");
        ((SystemClockImpl) this.mSystemClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            if (pipelineEntry instanceof BundleEntry) {
                BundleEntry bundleEntry = (BundleEntry) pipelineEntry;
                List<ListEntry> list3 = bundleEntry.children;
                ArrayList arrayList = new ArrayList();
                for (ListEntry listEntry : list3) {
                    if (listEntry instanceof GroupEntry) {
                        applyFilterToGroup((GroupEntry) listEntry, jElapsedRealtime, list2);
                    } else if (applyFilters((NotificationEntry) listEntry, jElapsedRealtime, list2)) {
                        arrayList.add(listEntry);
                        String str = BundleCoordinator.debugBundleAppName;
                    }
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ListEntry listEntry2 = (ListEntry) obj;
                    bundleEntry._children.remove(listEntry2);
                    annulAddition(listEntry2);
                }
                list.add(bundleEntry);
            } else if (pipelineEntry instanceof GroupEntry) {
                GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                applyFilterToGroup(groupEntry, jElapsedRealtime, list2);
                list.add(groupEntry);
            } else if (applyFilters((NotificationEntry) pipelineEntry, jElapsedRealtime, list2)) {
                annulAddition(pipelineEntry);
            } else {
                list.add(pipelineEntry);
            }
        }
        Trace.endSection();
    }

    public final NotifStabilityManager getStabilityManager() {
        VisualStabilityCoordinator.AnonymousClass2 anonymousClass2 = this.mNotifStabilityManager;
        return anonymousClass2 == null ? DefaultNotifStabilityManager.INSTANCE : anonymousClass2;
    }

    public final void logAttachStateChanges(ListEntry listEntry) {
        NotifSection notifSection;
        NotifSection notifSection2;
        NotifPromoter notifPromoter;
        NotifPromoter notifPromoter2;
        ListAttachState listAttachState = listEntry.attachState;
        ListAttachState listAttachState2 = listEntry.previousAttachState;
        if (Objects.equals(listAttachState, listAttachState2)) {
            return;
        }
        int i = this.mIterationCount;
        PipelineEntry pipelineEntry = listAttachState2.parent;
        PipelineEntry pipelineEntry2 = listAttachState.parent;
        SuppressedAttachState suppressedAttachState = listAttachState.suppressedChanges;
        ShadeListBuilderLogger shadeListBuilderLogger = this.mLogger;
        LogBuffer logBuffer = shadeListBuilderLogger.buffer;
        LogBuffer logBuffer2 = shadeListBuilderLogger.buffer;
        LogLevel logLevel = LogLevel.INFO;
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, new ShadeListBuilderLogger$$ExternalSyntheticLambda0(4), null);
        long j = i;
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.long1 = j;
        logMessageImpl.str1 = NotificationUtils.logKey(listEntry);
        logMessageImpl.str2 = pipelineEntry != null ? NotificationUtils.logKey(pipelineEntry) : null;
        logMessageImpl.str3 = pipelineEntry2 != null ? NotificationUtils.logKey(pipelineEntry2) : null;
        logBuffer.commit(logMessageObtain);
        PipelineEntry pipelineEntry3 = listAttachState.parent;
        PipelineEntry pipelineEntry4 = listAttachState2.parent;
        if (pipelineEntry3 != pipelineEntry4) {
            int i2 = this.mIterationCount;
            LogMessage logMessageObtain2 = logBuffer2.obtain("ShadeListBuilder", logLevel, new ShadeListBuilderLogger$$ExternalSyntheticLambda0(15), null);
            long j2 = i2;
            LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
            logMessageImpl2.long1 = j2;
            logMessageImpl2.str1 = pipelineEntry4 != null ? NotificationUtils.logKey(pipelineEntry4) : null;
            logMessageImpl2.str2 = pipelineEntry3 != null ? NotificationUtils.logKey(pipelineEntry3) : null;
            logBuffer2.commit(logMessageObtain2);
        }
        PipelineEntry pipelineEntry5 = suppressedAttachState.parent;
        PipelineEntry pipelineEntry6 = listAttachState2.suppressedChanges.parent;
        if (pipelineEntry5 != null && (pipelineEntry6 == null || !pipelineEntry6.key.equals(pipelineEntry5.key))) {
            int i3 = this.mIterationCount;
            PipelineEntry pipelineEntry7 = listAttachState.parent;
            LogMessage logMessageObtain3 = logBuffer2.obtain("ShadeListBuilder", logLevel, new ShadeListBuilderLogger$$ExternalSyntheticLambda0(13), null);
            long j3 = i3;
            LogMessageImpl logMessageImpl3 = (LogMessageImpl) logMessageObtain3;
            logMessageImpl3.long1 = j3;
            logMessageImpl3.str1 = NotificationUtils.logKey(pipelineEntry5);
            logMessageImpl3.str2 = pipelineEntry7 != null ? NotificationUtils.logKey(pipelineEntry7) : null;
            logBuffer2.commit(logMessageObtain3);
        }
        if (pipelineEntry6 != null && pipelineEntry5 == null) {
            int i4 = this.mIterationCount;
            PipelineEntry pipelineEntry8 = listAttachState2.parent;
            LogMessage logMessageObtain4 = logBuffer2.obtain("ShadeListBuilder", logLevel, new ShadeListBuilderLogger$$ExternalSyntheticLambda0(2), null);
            long j4 = i4;
            LogMessageImpl logMessageImpl4 = (LogMessageImpl) logMessageObtain4;
            logMessageImpl4.long1 = j4;
            logMessageImpl4.str1 = NotificationUtils.logKey(pipelineEntry6);
            logMessageImpl4.str2 = pipelineEntry8 != null ? NotificationUtils.logKey(pipelineEntry8) : null;
            logBuffer2.commit(logMessageObtain4);
        }
        NotifSection notifSection3 = suppressedAttachState.section;
        if (notifSection3 != null) {
            int i5 = this.mIterationCount;
            NotifSection notifSection4 = listAttachState.section;
            LogMessage logMessageObtain5 = logBuffer2.obtain("ShadeListBuilder", logLevel, new ShadeListBuilderLogger$$ExternalSyntheticLambda0(9), null);
            long j5 = i5;
            LogMessageImpl logMessageImpl5 = (LogMessageImpl) logMessageObtain5;
            logMessageImpl5.long1 = j5;
            logMessageImpl5.str1 = notifSection3.label;
            logMessageImpl5.str2 = notifSection4 != null ? notifSection4.label : null;
            logBuffer2.commit(logMessageObtain5);
        }
        if (suppressedAttachState.wasPruneSuppressed) {
            int i6 = this.mIterationCount;
            PipelineEntry pipelineEntry9 = listAttachState.parent;
            LogMessage logMessageObtain6 = logBuffer2.obtain("ShadeListBuilder", logLevel, new ShadeListBuilderLogger$$ExternalSyntheticLambda0(1), null);
            long j6 = i6;
            LogMessageImpl logMessageImpl6 = (LogMessageImpl) logMessageObtain6;
            logMessageImpl6.long1 = j6;
            logMessageImpl6.str1 = pipelineEntry9 != null ? NotificationUtils.logKey(pipelineEntry9) : null;
            logBuffer2.commit(logMessageObtain6);
        }
        if (!Objects.equals(listAttachState.groupPruneReason, listAttachState2.groupPruneReason)) {
            int i7 = this.mIterationCount;
            String str = listAttachState2.groupPruneReason;
            String str2 = listAttachState.groupPruneReason;
            LogMessage logMessageObtain7 = logBuffer2.obtain("ShadeListBuilder", logLevel, new ShadeListBuilderLogger$$ExternalSyntheticLambda0(16), null);
            long j7 = i7;
            LogMessageImpl logMessageImpl7 = (LogMessageImpl) logMessageObtain7;
            logMessageImpl7.long1 = j7;
            logMessageImpl7.str1 = str;
            logMessageImpl7.str2 = str2;
            logBuffer2.commit(logMessageObtain7);
        }
        NotifFilter notifFilter = listAttachState.excludingFilter;
        NotifFilter notifFilter2 = listAttachState2.excludingFilter;
        if (notifFilter != notifFilter2) {
            int i8 = this.mIterationCount;
            LogMessage logMessageObtain8 = logBuffer2.obtain("ShadeListBuilder", logLevel, new ShadeListBuilderLogger$$ExternalSyntheticLambda0(10), null);
            long j8 = i8;
            LogMessageImpl logMessageImpl8 = (LogMessageImpl) logMessageObtain8;
            logMessageImpl8.long1 = j8;
            logMessageImpl8.str1 = notifFilter2 != null ? notifFilter2.mName : null;
            logMessageImpl8.str2 = notifFilter != null ? notifFilter.mName : null;
            logBuffer2.commit(logMessageObtain8);
        }
        boolean z = listAttachState.parent == null && listAttachState2.parent != null;
        if (!z && (notifPromoter = listAttachState.promoter) != (notifPromoter2 = listAttachState2.promoter)) {
            int i9 = this.mIterationCount;
            LogMessage logMessageObtain9 = logBuffer2.obtain("ShadeListBuilder", logLevel, new ShadeListBuilderLogger$$ExternalSyntheticLambda0(6), null);
            long j9 = i9;
            LogMessageImpl logMessageImpl9 = (LogMessageImpl) logMessageObtain9;
            logMessageImpl9.long1 = j9;
            logMessageImpl9.str1 = notifPromoter2 != null ? notifPromoter2.mName : null;
            logMessageImpl9.str2 = notifPromoter != null ? notifPromoter.mName : null;
            logBuffer2.commit(logMessageObtain9);
        }
        if (z || (notifSection = listAttachState.section) == (notifSection2 = listAttachState2.section)) {
            return;
        }
        int i10 = this.mIterationCount;
        LogMessage logMessageObtain10 = logBuffer2.obtain("ShadeListBuilder", logLevel, new ShadeListBuilderLogger$$ExternalSyntheticLambda0(5), null);
        long j10 = i10;
        LogMessageImpl logMessageImpl10 = (LogMessageImpl) logMessageObtain10;
        logMessageImpl10.long1 = j10;
        logMessageImpl10.str1 = notifSection2 != null ? notifSection2.label : null;
        logMessageImpl10.str2 = notifSection != null ? notifSection.label : null;
        logBuffer2.commit(logMessageObtain10);
    }

    public final boolean maybeSuppressParentChange(ListEntry listEntry, List list) {
        ListAttachState listAttachState = listEntry.previousAttachState;
        ListAttachState listAttachState2 = listEntry.attachState;
        PipelineEntry pipelineEntry = listAttachState.parent;
        if (pipelineEntry == null) {
            return false;
        }
        PipelineEntry pipelineEntry2 = listAttachState2.parent;
        SuppressedAttachState suppressedAttachState = listAttachState2.suppressedChanges;
        if (pipelineEntry == pipelineEntry2) {
            return false;
        }
        GroupEntry groupEntry = GroupEntry.ROOT_ENTRY;
        if (pipelineEntry != groupEntry && pipelineEntry.attachState.parent == null) {
            return false;
        }
        if (listEntry instanceof NotificationEntry) {
            NotificationEntry notificationEntry = (NotificationEntry) listEntry;
            if (getStabilityManager().isParentChangeAllowed(notificationEntry)) {
                return false;
            }
            suppressedAttachState.parent = pipelineEntry2;
            listAttachState2.parent = pipelineEntry;
            if (pipelineEntry == groupEntry) {
                list.add(listEntry);
                return true;
            }
            if (pipelineEntry instanceof GroupEntry) {
                GroupEntry groupEntry2 = (GroupEntry) pipelineEntry;
                String str = groupEntry2.key;
                groupEntry2.mChildren.add(notificationEntry);
                if (!((ArrayMap) this.mGroups).containsKey(str)) {
                    ((ArrayMap) this.mGroups).put(str, groupEntry2);
                    return true;
                }
            } else if (pipelineEntry instanceof BundleEntry) {
                ((BundleEntry) pipelineEntry)._children.add(listEntry);
            }
            return true;
        }
        if (!(listEntry instanceof GroupEntry)) {
            return false;
        }
        GroupEntry groupEntry3 = (GroupEntry) listEntry;
        if (getStabilityManager().isParentChangeAllowed(groupEntry3)) {
            return false;
        }
        suppressedAttachState.parent = pipelineEntry2;
        listAttachState2.parent = pipelineEntry;
        if (pipelineEntry == groupEntry) {
            list.add(listEntry);
            return true;
        }
        if (pipelineEntry instanceof BundleEntry) {
            ((BundleEntry) pipelineEntry)._children.add(listEntry);
            return true;
        }
        throw new IllegalStateException("GroupEntry " + groupEntry3.key + " was previously attached to illegal parent: " + pipelineEntry.key);
    }

    public final void pruneGroupAtIndexAndPromoteAnyChildren(PipelineEntry pipelineEntry, List list, GroupEntry groupEntry, int i, List list2) {
        PipelineEntry pipelineEntry2 = groupEntry.attachState.parent;
        String str = BundleCoordinator.debugBundleAppName;
        Preconditions.checkState(((PipelineEntry) list.remove(i)) == groupEntry);
        List rawChildren = groupEntry.getRawChildren();
        NotificationEntry notificationEntry = groupEntry.mSummary;
        boolean z = notificationEntry != null;
        PipelineState pipelineState = this.mPipelineState;
        if (z) {
            groupEntry.setSummary(null);
            annulAddition(notificationEntry, list2);
            notificationEntry.attachState.groupPruneReason = "SUMMARY with too few children @ ".concat(PipelineState.getStateName(pipelineState.mState));
        }
        if (!rawChildren.isEmpty()) {
            String strConcat = z ? "CHILD with " + (rawChildren.size() - 1) + " siblings @ " + PipelineState.getStateName(pipelineState.mState) : "CHILD with no summary @ ".concat(PipelineState.getStateName(pipelineState.mState));
            for (int i2 = 0; i2 < rawChildren.size(); i2++) {
                ListAttachState listAttachState = ((NotificationEntry) rawChildren.get(i2)).attachState;
                listAttachState.parent = pipelineEntry;
                listAttachState.groupPruneReason = strConcat;
            }
            list.addAll(i, rawChildren);
            rawChildren.clear();
        }
        annulAddition(groupEntry, list2);
    }

    public final void pruneGroupEntry(GroupEntry groupEntry, int i, PipelineEntry pipelineEntry, List list, ArraySet arraySet, Set set, List list2) {
        List rawChildren = groupEntry.getRawChildren();
        ListAttachState listAttachState = groupEntry.attachState;
        String str = groupEntry.key;
        boolean z = groupEntry.mSummary != null;
        String str2 = BundleCoordinator.debugBundleAppName;
        if (z && rawChildren.isEmpty()) {
            if (arraySet.contains(str)) {
                pruneGroupAtIndexAndPromoteAnyChildren(pipelineEntry, list, groupEntry, i, list2);
                return;
            }
            Preconditions.checkArgument(groupEntry.mUnmodifiableChildren.isEmpty(), "group should have no children");
            NotificationEntry notificationEntry = groupEntry.mSummary;
            notificationEntry.attachState.parent = pipelineEntry;
            Preconditions.checkState(((PipelineEntry) list.set(i, notificationEntry)) == groupEntry);
            groupEntry.setSummary(null);
            annulAddition(groupEntry, list2);
            notificationEntry.attachState.groupPruneReason = "SUMMARY with no children @ ".concat(PipelineState.getStateName(this.mPipelineState.mState));
            return;
        }
        if (!z) {
            pruneGroupAtIndexAndPromoteAnyChildren(pipelineEntry, list, groupEntry, i, list2);
            return;
        }
        if (rawChildren.size() < 2) {
            Preconditions.checkState(z, "group must have summary at this point");
            Preconditions.checkState(!rawChildren.isEmpty(), "empty group should have been promoted");
            if (set.contains(str)) {
                listAttachState.suppressedChanges.wasPruneSuppressed = true;
            } else if (groupEntry.previousAttachState.parent == null || getStabilityManager().isGroupPruneAllowed(groupEntry)) {
                pruneGroupAtIndexAndPromoteAnyChildren(pipelineEntry, list, groupEntry, i, list2);
            } else {
                Preconditions.checkState(!rawChildren.isEmpty(), "empty group should have been pruned");
                listAttachState.suppressedChanges.wasPruneSuppressed = true;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.util.ArraySet] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r3v11, types: [com.android.systemui.statusbar.notification.collection.ShadeListBuilder] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [com.android.systemui.statusbar.notification.collection.ShadeListBuilder] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.Collection, java.util.Set] */
    public final void pruneIncompleteGroups(List list) {
        ?? arraySet;
        PipelineEntry pipelineEntry;
        ArrayList arrayList;
        ?? r3;
        int i;
        Trace.beginSection("ShadeListBuilder.pruneIncompleteGroups");
        int i2 = 0;
        if (!getStabilityManager().isEveryChangeAllowed()) {
            arraySet = new ArraySet();
            int i3 = 0;
            while (true) {
                ArrayList arrayList2 = (ArrayList) list;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                PipelineEntry pipelineEntry2 = (PipelineEntry) arrayList2.get(i3);
                if (pipelineEntry2 instanceof BundleEntry) {
                    List list2 = ((BundleEntry) pipelineEntry2).children;
                    for (int i4 = 0; i4 < list2.size(); i4++) {
                        PipelineEntry pipelineEntry3 = ((ListEntry) list2.get(i4)).attachState.suppressedChanges.parent;
                        if (pipelineEntry3 != null) {
                            arraySet.add(pipelineEntry3.key);
                        }
                    }
                } else if ((pipelineEntry2 instanceof ListEntry) && (pipelineEntry = ((ListEntry) pipelineEntry2).attachState.suppressedChanges.parent) != null) {
                    arraySet.add(pipelineEntry.key);
                }
                i3++;
            }
        } else {
            arraySet = Collections.EMPTY_SET;
        }
        ?? r9 = arraySet;
        ArraySet arraySet2 = new ArraySet((Collection) r9);
        Iterator it = this.mAllEntries.iterator();
        while (it.hasNext()) {
            ListEntry listEntryAsListEntry = ((PipelineEntry) it.next()).asListEntry();
            if (listEntryAsListEntry != null) {
                StatusBarNotification statusBarNotification = listEntryAsListEntry.getRepresentativeEntry().mSbn;
                if (statusBarNotification.isGroup() && !statusBarNotification.getNotification().isGroupSummary() && listEntryAsListEntry.attachState.excludingFilter != null) {
                    arraySet2.add(statusBarNotification.getGroupKey());
                }
            }
        }
        while (true) {
            arrayList = (ArrayList) list;
            if (i2 >= arrayList.size()) {
                break;
            }
            ListEntry listEntryAsListEntry2 = ((PipelineEntry) arrayList.get(i2)).asListEntry();
            if (listEntryAsListEntry2 != null && listEntryAsListEntry2.attachState.promoter != null) {
                arraySet2.add(listEntryAsListEntry2.getRepresentativeEntry().mSbn.getGroupKey());
            }
            i2++;
        }
        String str = BundleCoordinator.debugBundleAppName;
        int size = arrayList.size() - 1;
        ?? r11 = this;
        while (size >= 0) {
            PipelineEntry pipelineEntry4 = (PipelineEntry) arrayList.get(size);
            if (pipelineEntry4 instanceof GroupEntry) {
                r3 = r11;
                r3.pruneGroupEntry((GroupEntry) pipelineEntry4, size, GroupEntry.ROOT_ENTRY, arrayList, arraySet2, r9, arrayList);
                i = size;
            } else {
                r3 = r11;
                i = size;
                if (pipelineEntry4 instanceof BundleEntry) {
                    BundleEntry bundleEntry = (BundleEntry) pipelineEntry4;
                    ArrayList arrayList3 = (ArrayList) bundleEntry.rawChildren;
                    for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                        ListEntry listEntry = (ListEntry) arrayList3.get(size2);
                        if (listEntry instanceof GroupEntry) {
                            ArrayList arrayList4 = arrayList;
                            r3.pruneGroupEntry((GroupEntry) listEntry, size2, bundleEntry, arrayList3, arraySet2, r9, arrayList4);
                            arrayList = arrayList4;
                        }
                    }
                    if (bundleEntry.children.isEmpty()) {
                        annulAddition(bundleEntry, arrayList);
                        String str2 = BundleCoordinator.debugBundleAppName;
                    } else {
                        String str3 = BundleCoordinator.debugBundleAppName;
                    }
                }
            }
            size = i - 1;
            r11 = r3;
        }
        Trace.endSection();
    }

    public final void rebuildListIfBefore(int i) {
        int i2 = this.mPipelineState.mState;
        if (i2 == 0) {
            scheduleRebuild(i, false);
        } else {
            if (i > i2) {
                return;
            }
            scheduleRebuild(i, true);
        }
    }

    public final void scheduleRebuild(int i, boolean z) {
        NotifPipelineChoreographerImpl notifPipelineChoreographerImpl = this.mChoreographer;
        if (!z) {
            this.mConsecutiveReentrantRebuilds = 0;
            notifPipelineChoreographerImpl.schedule();
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException(MotionLayout$$ExternalSyntheticOutline0.m("Reentrant notification pipeline rebuild of state ", PipelineState.getStateName(i), " while pipeline in state ", PipelineState.getStateName(this.mPipelineState.mState), "."));
        int i2 = this.mConsecutiveReentrantRebuilds + 1;
        this.mConsecutiveReentrantRebuilds = i2;
        if (i2 > 3) {
            Log.e("ShadeListBuilder", "Crashing after more than 3 consecutive reentrant notification pipeline rebuilds.", illegalStateException);
            throw illegalStateException;
        }
        Log.wtf("ShadeListBuilder", "Allowing " + this.mConsecutiveReentrantRebuilds + " consecutive reentrant notification pipeline rebuild(s).", illegalStateException);
        notifPipelineChoreographerImpl.schedule();
    }

    public final void setSectioners(List list) {
        Assert.isMainThread();
        this.mPipelineState.requireState();
        this.mNotifSections.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NotifSectioner notifSectioner = (NotifSectioner) it.next();
            NotifSection notifSection = new NotifSection(notifSectioner, ((ArrayList) this.mNotifSections).size());
            this.mNotifSections.add(notifSection);
            ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0 = new ShadeListBuilder$$ExternalSyntheticLambda0(3);
            shadeListBuilder$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            notifSectioner.mListener = shadeListBuilder$$ExternalSyntheticLambda0;
            NotifComparator notifComparator = notifSection.comparator;
            if (notifComparator != null) {
                ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda02 = new ShadeListBuilder$$ExternalSyntheticLambda0(4);
                shadeListBuilder$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                notifComparator.mListener = shadeListBuilder$$ExternalSyntheticLambda02;
            }
        }
        ArrayList arrayList = (ArrayList) this.mNotifSections;
        arrayList.add(new NotifSection(DEFAULT_SECTIONER, arrayList.size()));
        ArraySet arraySet = new ArraySet();
        int i = ((ArrayList) this.mNotifSections).size() > 0 ? ((NotifSection) ((ArrayList) this.mNotifSections).get(0)).bucket : 0;
        for (NotifSection notifSection2 : this.mNotifSections) {
            int i2 = notifSection2.bucket;
            if (i != i2 && arraySet.contains(Integer.valueOf(i2))) {
                throw new IllegalStateException(MediaType$$ExternalSyntheticOutline0.m(new StringBuilder("setSectioners with non contiguous sections "), notifSection2.label, " has an already seen bucket"));
            }
            i = notifSection2.bucket;
            arraySet.add(Integer.valueOf(i));
        }
    }

    public static void annulAddition(PipelineEntry pipelineEntry, List list) {
        ListAttachState listAttachState = pipelineEntry.attachState;
        String str = pipelineEntry.key;
        PipelineEntry pipelineEntry2 = listAttachState.parent;
        if (pipelineEntry2 != null) {
            if (pipelineEntry2 == GroupEntry.ROOT_ENTRY && list.contains(pipelineEntry)) {
                throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Cannot nullify addition of ", str, ": it's still in the shade list."));
            }
            if (pipelineEntry instanceof GroupEntry) {
                GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                String str2 = groupEntry.key;
                if (groupEntry.mSummary == null) {
                    if (!groupEntry.mUnmodifiableChildren.isEmpty()) {
                        throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Cannot nullify group ", str2, ": still has children"));
                    }
                } else {
                    throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Cannot nullify group ", str2, ": summary is not null"));
                }
            } else if (pipelineEntry instanceof BundleEntry) {
                BundleEntry bundleEntry = (BundleEntry) pipelineEntry;
                if (!bundleEntry.children.isEmpty()) {
                    throw new IllegalStateException(MediaType$$ExternalSyntheticOutline0.m(new StringBuilder("Cannot nullify bundle "), bundleEntry.key, ": still has children"));
                }
            }
            if (pipelineEntry2 instanceof GroupEntry) {
                GroupEntry groupEntry2 = (GroupEntry) pipelineEntry2;
                if (pipelineEntry == groupEntry2.mSummary || groupEntry2.mUnmodifiableChildren.contains(pipelineEntry)) {
                    throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Cannot nullify addition of child ", str, ": it's still attached to its parent."));
                }
            } else if ((pipelineEntry2 instanceof BundleEntry) && ((BundleEntry) pipelineEntry2).children.contains(pipelineEntry)) {
                throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Cannot nullify addition of child ", str, ": it's still attached to its parent."));
            }
            annulAddition(pipelineEntry);
            return;
        }
        throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Cannot nullify addition of ", str, ": no parent."));
    }
}
