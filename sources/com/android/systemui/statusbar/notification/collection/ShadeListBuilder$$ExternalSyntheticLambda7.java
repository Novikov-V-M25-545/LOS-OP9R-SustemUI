package com.android.systemui.statusbar.notification.collection;

import android.os.SystemClock;
import android.os.Trace;
import android.service.notification.StatusBarNotification;
import android.util.ArrayMap;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator;
import com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderListListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.PipelineState;
import com.android.systemui.statusbar.notification.collection.listbuilder.SemiStableSort;
import com.android.systemui.statusbar.notification.collection.listbuilder.SemiStableSort$sortTo$$inlined$sortBy$1;
import com.android.systemui.statusbar.notification.collection.listbuilder.ShadeListBuilderLogger;
import com.android.systemui.statusbar.notification.collection.listbuilder.ShadeListBuilderLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.DefaultNotifBundler;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifBundler;
import com.android.systemui.statusbar.notification.collection.render.RenderStageManager;
import com.android.systemui.statusbar.notification.collection.render.RenderStageManager$attach$1;
import com.android.systemui.statusbar.notification.collection.render.ShadeViewManager;
import com.android.systemui.statusbar.notification.collection.render.ShadeViewManager$viewRenderer$1;
import com.android.systemui.util.NamedListenerSet;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeListBuilder$$ExternalSyntheticLambda7 implements Runnable {
    public /* synthetic */ ShadeListBuilder f$0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v52 */
    /* JADX WARN: Type inference failed for: r12v53 */
    /* JADX WARN: Type inference failed for: r12v55 */
    /* JADX WARN: Type inference failed for: r12v77 */
    /* JADX WARN: Type inference failed for: r12v78 */
    /* JADX WARN: Type inference failed for: r8v54 */
    /* JADX WARN: Type inference failed for: r8v55 */
    /* JADX WARN: Type inference failed for: r8v89 */
    @Override // java.lang.Runnable
    public final void run() {
        List list;
        int i;
        ArrayList arrayList;
        int i2;
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0;
        SemiStableSort semiStableSort;
        ?? Sort;
        ?? Sort2;
        ?? Sort3;
        SemiStableSort semiStableSort2;
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda02;
        int i3;
        Iterator it;
        SemiStableSort semiStableSort3;
        ShadeListBuilder shadeListBuilder = this.f$0;
        ShadeListBuilderLogger shadeListBuilderLogger = shadeListBuilder.mLogger;
        ShadeListBuilder$$ExternalSyntheticLambda2 shadeListBuilder$$ExternalSyntheticLambda2 = shadeListBuilder.mBundleChildrenComparator;
        ShadeListBuilder$$ExternalSyntheticLambda2 shadeListBuilder$$ExternalSyntheticLambda22 = shadeListBuilder.mGroupChildrenComparator;
        SemiStableSort semiStableSort4 = shadeListBuilder.mSemiStableSort;
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda03 = shadeListBuilder.mStableOrder;
        Trace.beginSection("ShadeListBuilder.buildList");
        PipelineState pipelineState = shadeListBuilder.mPipelineState;
        int i4 = 1;
        if (pipelineState.mState >= 1) {
            throw new IllegalStateException("Required state is <1 but actual state is " + pipelineState.mState);
        }
        String str = BundleCoordinator.debugBundleAppName;
        Collection collection = shadeListBuilder.mPendingEntries;
        if (collection != null) {
            shadeListBuilder.mAllEntries = collection;
            shadeListBuilder.mPendingEntries = null;
        }
        VisualStabilityCoordinator visualStabilityCoordinator = VisualStabilityCoordinator.this;
        boolean z = visualStabilityCoordinator.mIsSuppressingPipelineRun;
        boolean z2 = visualStabilityCoordinator.mPipelineRunAllowed;
        visualStabilityCoordinator.mIsSuppressingPipelineRun = z | (!z2);
        if (!z2) {
            LogBuffer logBuffer = shadeListBuilderLogger.buffer;
            logBuffer.commit(logBuffer.obtain("ShadeListBuilder", LogLevel.INFO, new ShadeListBuilderLogger$$ExternalSyntheticLambda0(14), null));
            Trace.endSection();
            return;
        }
        pipelineState.mState = 1;
        pipelineState.incrementTo(2);
        for (GroupEntry groupEntry : ((ArrayMap) shadeListBuilder.mGroups).values()) {
            groupEntry.beginNewAttachState();
            groupEntry.mChildren.clear();
            groupEntry.setSummary(null);
        }
        Iterator it2 = shadeListBuilder.mAllEntries.iterator();
        while (it2.hasNext()) {
            ((NotificationEntry) it2.next()).beginNewAttachState();
        }
        for (BundleEntry bundleEntry : shadeListBuilder.mIdToBundleEntry.values()) {
            bundleEntry.beginNewAttachState();
            bundleEntry._children.clear();
        }
        shadeListBuilder.mNotifList.clear();
        shadeListBuilder.getStabilityManager().onBeginRun$1();
        pipelineState.incrementTo(3);
        String str2 = BundleCoordinator.debugBundleAppName;
        shadeListBuilder.filterNotifs(shadeListBuilder.mAllEntries, shadeListBuilder.mNotifList, shadeListBuilder.mNotifPreGroupFilters);
        pipelineState.incrementTo(4);
        List list2 = shadeListBuilder.mNotifList;
        List list3 = shadeListBuilder.mNewNotifList;
        Trace.beginSection("ShadeListBuilder.groupNotifs");
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            NotificationEntry notificationEntry = (NotificationEntry) ((PipelineEntry) it3.next());
            StatusBarNotification statusBarNotification = notificationEntry.mSbn;
            ListAttachState listAttachState = notificationEntry.attachState;
            if (statusBarNotification.isGroup()) {
                String groupKey = notificationEntry.mSbn.getGroupKey();
                i3 = i4;
                GroupEntry groupEntry2 = (GroupEntry) ((ArrayMap) shadeListBuilder.mGroups).get(groupKey);
                if (groupEntry2 == null) {
                    ((SystemClockImpl) shadeListBuilder.mSystemClock).getClass();
                    semiStableSort3 = semiStableSort4;
                    shadeListBuilder$$ExternalSyntheticLambda02 = shadeListBuilder$$ExternalSyntheticLambda03;
                    groupEntry2 = new GroupEntry(groupKey, SystemClock.elapsedRealtime());
                    ((ArrayMap) shadeListBuilder.mGroups).put(groupKey, groupEntry2);
                } else {
                    semiStableSort3 = semiStableSort4;
                    shadeListBuilder$$ExternalSyntheticLambda02 = shadeListBuilder$$ExternalSyntheticLambda03;
                }
                ListAttachState listAttachState2 = groupEntry2.attachState;
                if (listAttachState2.parent == null) {
                    listAttachState2.parent = GroupEntry.ROOT_ENTRY;
                    list3.add(groupEntry2);
                }
                listAttachState.parent = groupEntry2;
                if (notificationEntry.mSbn.getNotification().isGroupSummary()) {
                    NotificationEntry notificationEntry2 = groupEntry2.mSummary;
                    if (notificationEntry2 == null) {
                        groupEntry2.setSummary(notificationEntry);
                        semiStableSort2 = semiStableSort3;
                        it = it3;
                    } else {
                        int i5 = shadeListBuilder.mIterationCount;
                        LogBuffer logBuffer2 = shadeListBuilderLogger.buffer;
                        semiStableSort2 = semiStableSort3;
                        LogMessage logMessageObtain = logBuffer2.obtain("ShadeListBuilder", LogLevel.WARNING, new ShadeListBuilderLogger$$ExternalSyntheticLambda0(7), null);
                        it = it3;
                        long j = i5;
                        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                        logMessageImpl.long1 = j;
                        logMessageImpl.str1 = NotificationUtils.logKey(groupEntry2);
                        logMessageImpl.str2 = NotificationUtils.logKey(notificationEntry2);
                        logMessageImpl.str3 = NotificationUtils.logKey(notificationEntry);
                        logBuffer2.commit(logMessageObtain);
                        NotificationEntry notificationEntry3 = (notificationEntry.mSbn.getNotification().flags & LineageHardwareManager.FEATURE_VIBRATOR) != 0 ? notificationEntry : (notificationEntry2.mSbn.getNotification().flags & LineageHardwareManager.FEATURE_VIBRATOR) != 0 ? notificationEntry2 : null;
                        if (notificationEntry3 != null) {
                            groupEntry2.setSummary(notificationEntry3);
                            if (notificationEntry3.equals(notificationEntry)) {
                                notificationEntry = notificationEntry2;
                            }
                            ShadeListBuilder.annulAddition(notificationEntry, list3);
                        } else if (notificationEntry.mSbn.getPostTime() > notificationEntry2.mSbn.getPostTime()) {
                            groupEntry2.setSummary(notificationEntry);
                            ShadeListBuilder.annulAddition(notificationEntry2, list3);
                        } else {
                            ShadeListBuilder.annulAddition(notificationEntry, list3);
                        }
                    }
                } else {
                    semiStableSort2 = semiStableSort3;
                    it = it3;
                    groupEntry2.mChildren.add(notificationEntry);
                }
            } else {
                semiStableSort2 = semiStableSort4;
                shadeListBuilder$$ExternalSyntheticLambda02 = shadeListBuilder$$ExternalSyntheticLambda03;
                i3 = i4;
                it = it3;
                String str3 = notificationEntry.key;
                if (((ArrayMap) shadeListBuilder.mGroups).containsKey(str3)) {
                    int i6 = shadeListBuilder.mIterationCount;
                    LogBuffer logBuffer3 = shadeListBuilderLogger.buffer;
                    LogMessage logMessageObtain2 = logBuffer3.obtain("ShadeListBuilder", LogLevel.WARNING, new ShadeListBuilderLogger$$ExternalSyntheticLambda0(11), null);
                    long j2 = i6;
                    LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                    logMessageImpl2.long1 = j2;
                    logMessageImpl2.str1 = NotificationUtils.logKey(str3);
                    logBuffer3.commit(logMessageObtain2);
                } else {
                    listAttachState.parent = GroupEntry.ROOT_ENTRY;
                    list3.add(notificationEntry);
                }
            }
            i4 = i3;
            shadeListBuilder$$ExternalSyntheticLambda03 = shadeListBuilder$$ExternalSyntheticLambda02;
            semiStableSort4 = semiStableSort2;
            it3 = it;
        }
        SemiStableSort semiStableSort5 = semiStableSort4;
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda04 = shadeListBuilder$$ExternalSyntheticLambda03;
        int i7 = i4;
        Trace.endSection();
        shadeListBuilder.applyNewNotifList();
        shadeListBuilder.pruneIncompleteGroups(shadeListBuilder.mNotifList);
        List<PipelineEntry> list4 = shadeListBuilder.mNotifList;
        List list5 = shadeListBuilder.mNewNotifList;
        Trace.beginSection("ShadeListBuilder.bundleNotifs");
        for (PipelineEntry pipelineEntry : list4) {
            if (pipelineEntry instanceof ListEntry) {
                ListEntry listEntry = (ListEntry) pipelineEntry;
                NotifBundler notifBundler = shadeListBuilder.mNotifBundler;
                if (notifBundler == null) {
                    notifBundler = DefaultNotifBundler.INSTANCE;
                }
                String bundleIdOrNull = notifBundler.getBundleIdOrNull(listEntry);
                if (bundleIdOrNull == null) {
                    String str4 = BundleCoordinator.debugBundleAppName;
                    list5.add(listEntry);
                } else {
                    BundleEntry bundleEntry2 = (BundleEntry) shadeListBuilder.mIdToBundleEntry.get(bundleIdOrNull);
                    if (bundleEntry2 == null) {
                        String str5 = BundleCoordinator.debugBundleAppName;
                    }
                    if (bundleEntry2 == null) {
                        String str6 = BundleCoordinator.debugBundleAppName;
                        list5.add(listEntry);
                    } else {
                        String str7 = BundleCoordinator.debugBundleAppName;
                        bundleEntry2._children.add(listEntry);
                        listEntry.attachState.parent = bundleEntry2;
                    }
                }
            }
        }
        Collection collectionValues = shadeListBuilder.mIdToBundleEntry.values();
        Iterator it4 = collectionValues.iterator();
        while (it4.hasNext()) {
            ((BundleEntry) it4.next()).attachState.parent = GroupEntry.ROOT_ENTRY;
        }
        list5.addAll(collectionValues);
        Trace.endSection();
        shadeListBuilder.applyNewNotifList();
        String str8 = BundleCoordinator.debugBundleAppName;
        List list6 = shadeListBuilder.mReadOnlyNotifList;
        Trace.beginSection("ShadeListBuilder.dispatchOnBeforeTransformGroups");
        NamedListenerSet namedListenerSet = shadeListBuilder.mOnBeforeTransformGroupsListeners;
        ShadeListBuilder$$ExternalSyntheticLambda12 shadeListBuilder$$ExternalSyntheticLambda12 = new ShadeListBuilder$$ExternalSyntheticLambda12(0);
        shadeListBuilder$$ExternalSyntheticLambda12.f$0 = list6;
        VarHandle.storeStoreFence();
        namedListenerSet.forEachTraced(shadeListBuilder$$ExternalSyntheticLambda12);
        Trace.endSection();
        pipelineState.incrementTo(5);
        List list7 = shadeListBuilder.mNotifList;
        Trace.beginSection("ShadeListBuilder.promoteNotifs");
        int i8 = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list7;
            if (i8 >= arrayList2.size()) {
                break;
            }
            PipelineEntry pipelineEntry2 = (PipelineEntry) arrayList2.get(i8);
            if (pipelineEntry2 instanceof GroupEntry) {
                List rawChildren = ((GroupEntry) pipelineEntry2).getRawChildren();
                ShadeListBuilder$$ExternalSyntheticLambda16 shadeListBuilder$$ExternalSyntheticLambda16 = new ShadeListBuilder$$ExternalSyntheticLambda16();
                shadeListBuilder$$ExternalSyntheticLambda16.f$0 = shadeListBuilder;
                shadeListBuilder$$ExternalSyntheticLambda16.f$1 = arrayList2;
                VarHandle.storeStoreFence();
                rawChildren.removeIf(shadeListBuilder$$ExternalSyntheticLambda16);
            }
            i8++;
        }
        Trace.endSection();
        shadeListBuilder.pruneIncompleteGroups(shadeListBuilder.mNotifList);
        pipelineState.incrementTo(6);
        List list8 = shadeListBuilder.mNotifList;
        if (!shadeListBuilder.getStabilityManager().isEveryChangeAllowed()) {
            Trace.beginSection("ShadeListBuilder.stabilizeGroupingNotifs");
            int i9 = 0;
            while (true) {
                ArrayList arrayList3 = (ArrayList) list8;
                if (i9 >= arrayList3.size()) {
                    break;
                }
                PipelineEntry pipelineEntry3 = (PipelineEntry) arrayList3.get(i9);
                if (pipelineEntry3 instanceof BundleEntry) {
                    List list9 = ((BundleEntry) pipelineEntry3).rawChildren;
                    int i10 = 0;
                    while (true) {
                        ArrayList arrayList4 = (ArrayList) list9;
                        if (i10 < arrayList4.size()) {
                            ListEntry listEntry2 = (ListEntry) arrayList4.get(i10);
                            if (shadeListBuilder.maybeSuppressParentChange(listEntry2, arrayList3)) {
                                arrayList4.remove(i10);
                                i10--;
                            }
                            if (listEntry2 instanceof GroupEntry) {
                                List rawChildren2 = ((GroupEntry) listEntry2).getRawChildren();
                                int i11 = 0;
                                while (i11 < rawChildren2.size()) {
                                    if (shadeListBuilder.maybeSuppressParentChange((ListEntry) rawChildren2.get(i11), arrayList3)) {
                                        rawChildren2.remove(i11);
                                        i11--;
                                    }
                                    i11++;
                                }
                            }
                            i10++;
                        }
                    }
                } else if (pipelineEntry3 instanceof GroupEntry) {
                    GroupEntry groupEntry3 = (GroupEntry) pipelineEntry3;
                    List rawChildren3 = groupEntry3.getRawChildren();
                    int i12 = 0;
                    while (i12 < groupEntry3.mUnmodifiableChildren.size()) {
                        if (shadeListBuilder.maybeSuppressParentChange((ListEntry) rawChildren3.get(i12), arrayList3)) {
                            rawChildren3.remove(i12);
                            i12--;
                        }
                        i12++;
                    }
                } else if ((pipelineEntry3 instanceof NotificationEntry) && shadeListBuilder.maybeSuppressParentChange((NotificationEntry) pipelineEntry3, arrayList3)) {
                    arrayList3.remove(i9);
                    i9--;
                }
                i9++;
            }
            Trace.endSection();
        }
        String str9 = BundleCoordinator.debugBundleAppName;
        Trace.beginSection("ShadeListBuilder.dispatchOnBeforeSort");
        NamedListenerSet namedListenerSet2 = shadeListBuilder.mOnBeforeSortListeners;
        ShadeListBuilder$$ExternalSyntheticLambda14 shadeListBuilder$$ExternalSyntheticLambda14 = new ShadeListBuilder$$ExternalSyntheticLambda14();
        VarHandle.storeStoreFence();
        namedListenerSet2.forEachTraced(shadeListBuilder$$ExternalSyntheticLambda14);
        Trace.endSection();
        pipelineState.incrementTo(7);
        Trace.beginSection("ShadeListBuilder.assignSections");
        for (PipelineEntry pipelineEntry4 : shadeListBuilder.mNotifList) {
            for (int i13 = 0; i13 < ((ArrayList) shadeListBuilder.mNotifSections).size(); i13++) {
                NotifSection notifSection = (NotifSection) ((ArrayList) shadeListBuilder.mNotifSections).get(i13);
                if (notifSection.sectioner.isInSection(pipelineEntry4)) {
                    ListAttachState listAttachState3 = pipelineEntry4.previousAttachState;
                    ListEntry listEntryAsListEntry = pipelineEntry4.asListEntry();
                    if (listEntryAsListEntry != null && listEntryAsListEntry.previousAttachState.parent != null && notifSection != listAttachState3.section && !shadeListBuilder.getStabilityManager().isSectionChangeAllowed(listEntryAsListEntry.getRepresentativeEntry())) {
                        pipelineEntry4.attachState.suppressedChanges.section = notifSection;
                        notifSection = listAttachState3.section;
                    }
                    ShadeListBuilder.setEntrySection(pipelineEntry4, notifSection);
                    if (pipelineEntry4 instanceof GroupEntry) {
                        Iterator it5 = ((GroupEntry) pipelineEntry4).mUnmodifiableChildren.iterator();
                        while (it5.hasNext()) {
                            ShadeListBuilder.setEntrySection((NotificationEntry) it5.next(), notifSection);
                        }
                    } else if (pipelineEntry4 instanceof BundleEntry) {
                        for (ListEntry listEntry3 : ((BundleEntry) pipelineEntry4).children) {
                            ShadeListBuilder.setEntrySection(listEntry3, notifSection);
                            if (listEntry3 instanceof GroupEntry) {
                                Iterator it6 = ((GroupEntry) listEntry3).mUnmodifiableChildren.iterator();
                                while (it6.hasNext()) {
                                    ShadeListBuilder.setEntrySection((NotificationEntry) it6.next(), notifSection);
                                }
                            }
                        }
                    }
                }
            }
            throw new RuntimeException("Missing default sectioner!");
        }
        Trace.endSection();
        Trace.beginSection("ShadeListBuilder.notifySectionEntriesUpdated");
        shadeListBuilder.mTempSectionMembers.clear();
        for (NotifSection notifSection2 : shadeListBuilder.mNotifSections) {
            for (PipelineEntry pipelineEntry5 : shadeListBuilder.mNotifList) {
                if (notifSection2 == pipelineEntry5.attachState.section) {
                    shadeListBuilder.mTempSectionMembers.add(pipelineEntry5);
                }
            }
            Trace.beginSection(notifSection2.label);
            notifSection2.sectioner.onEntriesUpdated(shadeListBuilder.mTempSectionMembers);
            Trace.endSection();
            shadeListBuilder.mTempSectionMembers.clear();
        }
        Trace.endSection();
        Trace.beginSection("ShadeListBuilder.sortListAndGroups");
        int i14 = i7;
        for (PipelineEntry pipelineEntry6 : shadeListBuilder.mNotifList) {
            if (pipelineEntry6 instanceof GroupEntry) {
                List rawChildren4 = ((GroupEntry) pipelineEntry6).getRawChildren();
                if (shadeListBuilder.getStabilityManager().isEveryChangeAllowed()) {
                    rawChildren4.sort(shadeListBuilder$$ExternalSyntheticLambda22);
                    Sort3 = i7;
                    shadeListBuilder$$ExternalSyntheticLambda0 = shadeListBuilder$$ExternalSyntheticLambda04;
                    semiStableSort = semiStableSort5;
                } else {
                    shadeListBuilder$$ExternalSyntheticLambda0 = shadeListBuilder$$ExternalSyntheticLambda04;
                    semiStableSort = semiStableSort5;
                    Sort3 = semiStableSort.sort(rawChildren4, shadeListBuilder$$ExternalSyntheticLambda0, shadeListBuilder$$ExternalSyntheticLambda22);
                }
                i14 &= Sort3;
            } else {
                shadeListBuilder$$ExternalSyntheticLambda0 = shadeListBuilder$$ExternalSyntheticLambda04;
                semiStableSort = semiStableSort5;
                if (pipelineEntry6 instanceof BundleEntry) {
                    BundleEntry bundleEntry3 = (BundleEntry) pipelineEntry6;
                    List list10 = bundleEntry3.rawChildren;
                    if (shadeListBuilder.getStabilityManager().isEveryChangeAllowed()) {
                        ((ArrayList) list10).sort(shadeListBuilder$$ExternalSyntheticLambda2);
                        Sort = i7;
                    } else {
                        Sort = semiStableSort.sort(list10, shadeListBuilder$$ExternalSyntheticLambda0, shadeListBuilder$$ExternalSyntheticLambda2);
                    }
                    i14 &= Sort;
                    for (ListEntry listEntry4 : bundleEntry3.children) {
                        if (listEntry4 instanceof GroupEntry) {
                            List rawChildren5 = ((GroupEntry) listEntry4).getRawChildren();
                            if (shadeListBuilder.getStabilityManager().isEveryChangeAllowed()) {
                                rawChildren5.sort(shadeListBuilder$$ExternalSyntheticLambda22);
                                Sort2 = i7;
                            } else {
                                Sort2 = semiStableSort.sort(rawChildren5, shadeListBuilder$$ExternalSyntheticLambda0, shadeListBuilder$$ExternalSyntheticLambda22);
                            }
                            i14 &= Sort2;
                        }
                    }
                }
            }
            semiStableSort5 = semiStableSort;
            shadeListBuilder$$ExternalSyntheticLambda04 = shadeListBuilder$$ExternalSyntheticLambda0;
        }
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda05 = shadeListBuilder$$ExternalSyntheticLambda04;
        SemiStableSort semiStableSort6 = semiStableSort5;
        ((ArrayList) shadeListBuilder.mNotifList).sort(shadeListBuilder.mTopLevelComparator);
        if (!shadeListBuilder.getStabilityManager().isEveryChangeAllowed()) {
            List list11 = shadeListBuilder.mNotifList;
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = (ArrayList) list11;
            int size = arrayList6.size();
            int i15 = 0;
            int i16 = 0;
            Integer num = null;
            while (i15 < size) {
                NotifSection notifSection3 = ((PipelineEntry) arrayList6.get(i15)).attachState.section;
                Integer numValueOf = Integer.valueOf(notifSection3 != null ? notifSection3.index : -1);
                if (num == null) {
                    num = numValueOf;
                } else {
                    if (!num.equals(numValueOf)) {
                        i2 = i7;
                        if (i15 - i16 >= i2) {
                            arrayList5.add(arrayList6.subList(i16, i15));
                        }
                        i16 = i15;
                        num = numValueOf;
                    }
                    i15++;
                    i7 = i2;
                }
                i2 = i7;
                i15++;
                i7 = i2;
            }
            if (size - i16 >= i7) {
                arrayList5.add(arrayList6.subList(i16, size));
            }
            int size2 = arrayList5.size();
            int i17 = 0;
            while (i17 < size2) {
                Object obj = arrayList5.get(i17);
                i17++;
                List list12 = (List) obj;
                List list13 = shadeListBuilder.mNewNotifList;
                semiStableSort6.getClass();
                Lazy lazy = semiStableSort6.preallocatedMapToIndex$delegate;
                List listSubList = list13.isEmpty() ? list13 : null;
                if (listSubList == null) {
                    ArrayList arrayList7 = (ArrayList) list13;
                    listSubList = list13.subList(arrayList7.size(), arrayList7.size());
                }
                for (Object obj2 : list12) {
                    if (shadeListBuilder$$ExternalSyntheticLambda05.getRank(obj2) != null) {
                        listSubList.add(obj2);
                    }
                }
                SemiStableSort$sortTo$$inlined$sortBy$1 semiStableSort$sortTo$$inlined$sortBy$1 = new SemiStableSort$sortTo$$inlined$sortBy$1(1);
                semiStableSort$sortTo$$inlined$sortBy$1.$stableOrder$inlined = shadeListBuilder$$ExternalSyntheticLambda05;
                VarHandle.storeStoreFence();
                boolean zIsSorted = SemiStableSort.Companion.isSorted(listSubList, semiStableSort$sortTo$$inlined$sortBy$1);
                if (!zIsSorted) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(listSubList, semiStableSort$sortTo$$inlined$sortBy$1);
                }
                if (listSubList.isEmpty()) {
                    for (Object obj3 : list12) {
                        if (shadeListBuilder$$ExternalSyntheticLambda05.getRank(obj3) == null) {
                            listSubList.add(obj3);
                        }
                    }
                    i = size2;
                    arrayList = arrayList5;
                } else {
                    semiStableSort6.getPreallocatedAdditions().clear();
                    ArrayList preallocatedAdditions = semiStableSort6.getPreallocatedAdditions();
                    for (Object obj4 : list12) {
                        if (shadeListBuilder$$ExternalSyntheticLambda05.getRank(obj4) == null) {
                            preallocatedAdditions.add(obj4);
                        }
                    }
                    if (preallocatedAdditions.isEmpty()) {
                        i = size2;
                        arrayList = arrayList5;
                    } else {
                        ((HashMap) lazy.getValue()).clear();
                        int i18 = 0;
                        for (Object obj5 : list12) {
                            int i19 = size2;
                            int i20 = i18 + 1;
                            if (i18 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                throw null;
                            }
                            ((HashMap) lazy.getValue()).put(obj5, Integer.valueOf(i18));
                            size2 = i19;
                            i18 = i20;
                            arrayList5 = arrayList5;
                        }
                        i = size2;
                        arrayList = arrayList5;
                        SemiStableSort.Companion.access$insertPreSortedElementsWithFewestMisOrderings(listSubList, preallocatedAdditions, (Comparator) semiStableSort6.preallocatedMapToIndexComparator$delegate.getValue());
                        ((HashMap) lazy.getValue()).clear();
                    }
                    semiStableSort6.getPreallocatedAdditions().clear();
                }
                i14 &= zIsSorted ? 1 : 0;
                size2 = i;
                arrayList5 = arrayList;
            }
            shadeListBuilder.applyNewNotifList();
        }
        ArrayList arrayList8 = (ArrayList) shadeListBuilder.mNotifList;
        if (arrayList8.size() != 0) {
            NotifSection notifSection4 = ((PipelineEntry) arrayList8.get(0)).attachState.section;
            Objects.requireNonNull(notifSection4);
            NotifSection notifSection5 = notifSection4;
            int i21 = 0;
            for (int i22 = 0; i22 < arrayList8.size(); i22++) {
                PipelineEntry pipelineEntry7 = (PipelineEntry) arrayList8.get(i22);
                NotifSection notifSection6 = pipelineEntry7.attachState.section;
                Objects.requireNonNull(notifSection6);
                if (notifSection6.index != notifSection5.index) {
                    notifSection5 = notifSection6;
                    i21 = 0;
                }
                int i23 = i21 + 1;
                pipelineEntry7.attachState.stableIndex = i21;
                if (pipelineEntry7 instanceof GroupEntry) {
                    GroupEntry groupEntry4 = (GroupEntry) pipelineEntry7;
                    NotificationEntry notificationEntry4 = groupEntry4.mSummary;
                    if (notificationEntry4 != null) {
                        notificationEntry4.attachState.stableIndex = i23;
                        i23 = i21 + 2;
                    }
                    Iterator it7 = groupEntry4.mUnmodifiableChildren.iterator();
                    while (it7.hasNext()) {
                        ((NotificationEntry) it7.next()).attachState.stableIndex = i23;
                        i23++;
                    }
                } else if (pipelineEntry7 instanceof BundleEntry) {
                    for (ListEntry listEntry5 : ((BundleEntry) pipelineEntry7).children) {
                        int i24 = i23 + 1;
                        listEntry5.attachState.stableIndex = i23;
                        if (listEntry5 instanceof GroupEntry) {
                            GroupEntry groupEntry5 = (GroupEntry) listEntry5;
                            NotificationEntry notificationEntry5 = groupEntry5.mSummary;
                            if (notificationEntry5 != null) {
                                notificationEntry5.attachState.stableIndex = i24;
                                i24 = i23 + 2;
                            }
                            Iterator it8 = groupEntry5.mUnmodifiableChildren.iterator();
                            while (it8.hasNext()) {
                                ((NotificationEntry) it8.next()).attachState.stableIndex = i24;
                                i24++;
                            }
                        }
                        i23 = i24;
                    }
                }
                i21 = i23;
            }
        }
        if (i14 == 0) {
            shadeListBuilder.getStabilityManager().onEntryReorderSuppressed();
        }
        Trace.endSection();
        String str10 = BundleCoordinator.debugBundleAppName;
        List list14 = shadeListBuilder.mReadOnlyNotifList;
        Trace.beginSection("ShadeListBuilder.dispatchOnBeforeFinalizeFilter");
        NamedListenerSet namedListenerSet3 = shadeListBuilder.mOnBeforeFinalizeFilterListeners;
        ShadeListBuilder$$ExternalSyntheticLambda12 shadeListBuilder$$ExternalSyntheticLambda122 = new ShadeListBuilder$$ExternalSyntheticLambda12(2);
        shadeListBuilder$$ExternalSyntheticLambda122.f$0 = list14;
        VarHandle.storeStoreFence();
        namedListenerSet3.forEachTraced(shadeListBuilder$$ExternalSyntheticLambda122);
        Trace.endSection();
        pipelineState.incrementTo(8);
        shadeListBuilder.filterNotifs(shadeListBuilder.mNotifList, shadeListBuilder.mNewNotifList, shadeListBuilder.mNotifFinalizeFilters);
        shadeListBuilder.applyNewNotifList();
        shadeListBuilder.pruneIncompleteGroups(shadeListBuilder.mNotifList);
        pipelineState.incrementTo(9);
        Trace.beginSection("ShadeListBuilder.logChanges");
        Iterator it9 = shadeListBuilder.mAllEntries.iterator();
        while (it9.hasNext()) {
            shadeListBuilder.logAttachStateChanges((NotificationEntry) it9.next());
        }
        Iterator it10 = ((ArrayMap) shadeListBuilder.mGroups).values().iterator();
        while (it10.hasNext()) {
            shadeListBuilder.logAttachStateChanges((GroupEntry) it10.next());
        }
        Trace.endSection();
        Trace.beginSection("ShadeListBuilder.freeEmptyGroups");
        ((ArrayMap) shadeListBuilder.mGroups).values().removeIf(new ShadeListBuilder$$ExternalSyntheticLambda13());
        Trace.endSection();
        String str11 = BundleCoordinator.debugBundleAppName;
        Trace.beginSection("ShadeListBuilder.cleanupPluggables");
        ShadeListBuilder.callOnCleanup(shadeListBuilder.mNotifPreGroupFilters);
        ShadeListBuilder.callOnCleanup(shadeListBuilder.mNotifPromoters);
        ShadeListBuilder.callOnCleanup(shadeListBuilder.mNotifFinalizeFilters);
        ShadeListBuilder.callOnCleanup(shadeListBuilder.mNotifComparators);
        for (int i25 = 0; i25 < ((ArrayList) shadeListBuilder.mNotifSections).size(); i25++) {
            ((NotifSection) ((ArrayList) shadeListBuilder.mNotifSections).get(i25)).sectioner.getClass();
        }
        ShadeListBuilder.callOnCleanup(List.of(shadeListBuilder.getStabilityManager()));
        Trace.endSection();
        String str12 = BundleCoordinator.debugBundleAppName;
        List list15 = shadeListBuilder.mReadOnlyNotifList;
        Trace.beginSection("ShadeListBuilder.dispatchOnBeforeRenderList");
        NamedListenerSet namedListenerSet4 = shadeListBuilder.mOnBeforeRenderListListeners;
        ShadeListBuilder$$ExternalSyntheticLambda12 shadeListBuilder$$ExternalSyntheticLambda123 = new ShadeListBuilder$$ExternalSyntheticLambda12(1);
        shadeListBuilder$$ExternalSyntheticLambda123.f$0 = list15;
        VarHandle.storeStoreFence();
        namedListenerSet4.forEachTraced(shadeListBuilder$$ExternalSyntheticLambda123);
        Trace.endSection();
        Trace.beginSection("ShadeListBuilder.onRenderList");
        RenderStageManager$attach$1 renderStageManager$attach$1 = shadeListBuilder.mOnRenderListListener;
        if (renderStageManager$attach$1 != null) {
            List list16 = shadeListBuilder.mReadOnlyNotifList;
            RenderStageManager renderStageManager = renderStageManager$attach$1.$tmp0;
            renderStageManager.getClass();
            boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
            if (zIsTagEnabled) {
                Trace.traceBegin(4096L, "RenderStageManager.onRenderList");
            }
            try {
                ShadeViewManager$viewRenderer$1 shadeViewManager$viewRenderer$1 = renderStageManager.viewRenderer;
                if (shadeViewManager$viewRenderer$1 != null) {
                    ShadeViewManager shadeViewManager = shadeViewManager$viewRenderer$1.this$0;
                    boolean zIsTagEnabled2 = Trace.isTagEnabled(4096L);
                    if (zIsTagEnabled2) {
                        Trace.traceBegin(4096L, "ShadeViewManager.onRenderList");
                    }
                    try {
                        shadeViewManager.viewDiffer.applySpec(shadeViewManager.specBuilder.buildNodeSpec(shadeViewManager.rootController, list16));
                        if (zIsTagEnabled2) {
                            Trace.traceEnd(4096L);
                        }
                        boolean zIsTagEnabled3 = Trace.isTagEnabled(4096L);
                        if (zIsTagEnabled3) {
                            Trace.traceBegin(4096L, "RenderStageManager.dispatchOnAfterRenderList");
                        }
                        try {
                            Iterator it11 = renderStageManager.onAfterRenderListListeners.iterator();
                            while (it11.hasNext()) {
                                ((OnAfterRenderListListener) it11.next()).onAfterRenderList(list16);
                            }
                            if (zIsTagEnabled3) {
                                Trace.traceEnd(4096L);
                            }
                            renderStageManager.dispatchOnAfterBundleRenderEntries(shadeViewManager$viewRenderer$1, list16);
                            renderStageManager.dispatchOnAfterRenderGroups(shadeViewManager$viewRenderer$1, list16);
                            renderStageManager.dispatchOnAfterRenderEntries(shadeViewManager$viewRenderer$1, list16);
                            if (zIsTagEnabled) {
                                Trace.traceEnd(4096L);
                            }
                        } finally {
                        }
                    } finally {
                    }
                } else if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
            } catch (Throwable th) {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
                throw th;
            }
        }
        Trace.endSection();
        Trace.beginSection("ShadeListBuilder.logEndBuildList");
        int i26 = shadeListBuilder.mIterationCount;
        List list17 = shadeListBuilder.mReadOnlyNotifList;
        boolean z3 = !shadeListBuilder.mNotifStabilityManager.isEveryChangeAllowed();
        Trace.beginSection("ShadeListBuilder.logEndBuildList");
        int size3 = list17.size();
        int i27 = 0;
        int size4 = 0;
        int i28 = 0;
        int i29 = 0;
        while (i27 < size3) {
            PipelineEntry pipelineEntry8 = (PipelineEntry) list17.get(i27);
            if (pipelineEntry8 instanceof GroupEntry) {
                list = list17;
                size4 = ((GroupEntry) pipelineEntry8).mUnmodifiableChildren.size() + size4;
            } else if (pipelineEntry8 instanceof BundleEntry) {
                BundleEntry bundleEntry4 = (BundleEntry) pipelineEntry8;
                int size5 = bundleEntry4.children.size();
                i28 += size5;
                int size6 = i29;
                int i30 = 0;
                while (i30 < size5) {
                    ListEntry listEntry6 = (ListEntry) bundleEntry4.children.get(i30);
                    List list18 = list17;
                    if (listEntry6 instanceof GroupEntry) {
                        size6 = ((GroupEntry) listEntry6).mUnmodifiableChildren.size() + size6;
                    }
                    i30++;
                    list17 = list18;
                }
                list = list17;
                i29 = size6;
            } else {
                list = list17;
            }
            i27++;
            list17 = list;
        }
        LogBuffer logBuffer4 = shadeListBuilderLogger.buffer;
        LogMessage logMessageObtain3 = logBuffer4.obtain("ShadeListBuilder", LogLevel.INFO, new ShadeListBuilderLogger$$ExternalSyntheticLambda0(3), null);
        long j3 = i26;
        LogMessageImpl logMessageImpl3 = (LogMessageImpl) logMessageObtain3;
        logMessageImpl3.long1 = j3;
        logMessageImpl3.int1 = size3;
        logMessageImpl3.int2 = size4;
        logMessageImpl3.long2 = i28;
        logMessageImpl3.double1 = i29;
        logMessageImpl3.bool1 = z3;
        logBuffer4.commit(logMessageObtain3);
        Trace.endSection();
        if (shadeListBuilder.mAlwaysLogList || shadeListBuilder.mIterationCount % 10 == 0) {
            Trace.beginSection("ShadeListBuilder.logFinalList");
            List list19 = shadeListBuilder.mNotifList;
            if (list19.isEmpty()) {
                LogBuffer logBuffer5 = shadeListBuilderLogger.buffer;
                logBuffer5.commit(logBuffer5.obtain("ShadeListBuilder", LogLevel.DEBUG, new ShadeListBuilderLogger$$ExternalSyntheticLambda0(12), null));
            }
            ArrayList arrayList9 = (ArrayList) list19;
            int size7 = arrayList9.size();
            for (int i31 = 0; i31 < size7; i31++) {
                PipelineEntry pipelineEntry9 = (PipelineEntry) arrayList9.get(i31);
                shadeListBuilderLogger.logPipelineEntry(pipelineEntry9, i31, "");
                if (pipelineEntry9 instanceof BundleEntry) {
                    int i32 = 0;
                    for (ListEntry listEntry7 : ((BundleEntry) pipelineEntry9).children) {
                        int i33 = i32 + 1;
                        shadeListBuilderLogger.logPipelineEntry(listEntry7, i32, "  ");
                        if (listEntry7 instanceof GroupEntry) {
                            shadeListBuilderLogger.logGroupEntry((GroupEntry) listEntry7, "  ");
                        }
                        i32 = i33;
                    }
                }
                if (pipelineEntry9 instanceof GroupEntry) {
                    shadeListBuilderLogger.logGroupEntry((GroupEntry) pipelineEntry9, "");
                }
            }
            Trace.endSection();
        }
        Trace.endSection();
        pipelineState.mState = 0;
        shadeListBuilder.mIterationCount++;
        Trace.endSection();
    }
}
