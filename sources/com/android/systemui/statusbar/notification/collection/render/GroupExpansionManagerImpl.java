package com.android.systemui.statusbar.notification.collection.render;

import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$$ExternalSyntheticLambda3;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$$ExternalSyntheticLambda2;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GroupExpansionManagerImpl implements Dumpable {
    public final DumpManager mDumpManager;
    public final GroupExpansionManagerImpl$$ExternalSyntheticLambda0 mNotifTracker;
    public final Set mOnGroupChangeListeners = new HashSet();
    public final Set mExpandedGroups = ConcurrentHashMap.newKeySet();
    public final Set mExpandedCollections = ConcurrentHashMap.newKeySet();

    public GroupExpansionManagerImpl(DumpManager dumpManager, GroupMembershipManagerImpl groupMembershipManagerImpl) {
        GroupExpansionManagerImpl$$ExternalSyntheticLambda0 groupExpansionManagerImpl$$ExternalSyntheticLambda0 = new GroupExpansionManagerImpl$$ExternalSyntheticLambda0();
        groupExpansionManagerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mNotifTracker = groupExpansionManagerImpl$$ExternalSyntheticLambda0;
        this.mDumpManager = dumpManager;
    }

    public static void findRenderingSummariesRecursive(List list, Set set) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            if (pipelineEntry instanceof BundleEntry) {
                set.add(pipelineEntry);
                final int i = 0;
                findRenderingSummariesRecursive((List) ((BundleEntry) pipelineEntry).children.stream().map(new Function() { // from class: com.android.systemui.statusbar.notification.collection.render.GroupExpansionManagerImpl$$ExternalSyntheticLambda1
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        switch (i) {
                            case 0:
                                return (ListEntry) obj;
                            default:
                                return (NotificationEntry) obj;
                        }
                    }
                }).collect(Collectors.toList()), set);
            } else if (pipelineEntry instanceof GroupEntry) {
                GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                set.add(groupEntry.mSummary);
                final int i2 = 1;
                findRenderingSummariesRecursive((List) groupEntry.mUnmodifiableChildren.stream().map(new Function() { // from class: com.android.systemui.statusbar.notification.collection.render.GroupExpansionManagerImpl$$ExternalSyntheticLambda1
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        switch (i2) {
                            case 0:
                                return (ListEntry) obj;
                            default:
                                return (NotificationEntry) obj;
                        }
                    }
                }).collect(Collectors.toList()), set);
            }
        }
    }

    public final void collapseGroups() {
        for (EntryAdapter entryAdapter : (ConcurrentHashMap.KeySetView) this.mExpandedCollections) {
            if (entryAdapter.getRow() != null && entryAdapter.getRow().mUserExpanded) {
                setGroupExpanded(entryAdapter, false);
            }
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "NotificationEntryExpansion state:", "  mExpandedGroups: ");
        sbM.append(((ConcurrentHashMap.KeySetView) this.mExpandedGroups).size());
        printWriter.println(sbM.toString());
        Iterator it = ((ConcurrentHashMap.KeySetView) this.mExpandedGroups).iterator();
        while (it.hasNext()) {
            printWriter.println("  * " + ((NotificationEntry) it.next()).key);
        }
        printWriter.println("  mExpandedCollection: " + ((ConcurrentHashMap.KeySetView) this.mExpandedCollections).size());
        Iterator it2 = ((ConcurrentHashMap.KeySetView) this.mExpandedCollections).iterator();
        while (it2.hasNext()) {
            printWriter.println("  * " + ((EntryAdapter) it2.next()).getKey());
        }
    }

    public final boolean isGroupExpanded(EntryAdapter entryAdapter) {
        ExpandableNotificationRow expandableNotificationRow = entryAdapter.getRow().mNotificationParent;
        if (((ConcurrentHashMap.KeySetView) this.mExpandedCollections).contains(entryAdapter)) {
            return true;
        }
        if (expandableNotificationRow == null || entryAdapter.getRow().mIsSummaryWithChildren) {
            return false;
        }
        return ((ConcurrentHashMap.KeySetView) this.mExpandedCollections).contains(expandableNotificationRow.mEntryAdapter);
    }

    public final void setGroupExpanded(EntryAdapter entryAdapter, boolean z) {
        if (entryAdapter.getParent() == null && z) {
            Log.wtf("GroupExpansionaManagerImpl", "Cannot expand group that is not attached");
        }
        if (z ? ((ConcurrentHashMap.KeySetView) this.mExpandedCollections).add(entryAdapter) : ((ConcurrentHashMap.KeySetView) this.mExpandedCollections).remove(entryAdapter)) {
            for (NotificationStackScrollLayoutController$$ExternalSyntheticLambda2 notificationStackScrollLayoutController$$ExternalSyntheticLambda2 : (HashSet) this.mOnGroupChangeListeners) {
                ExpandableNotificationRow row = entryAdapter.getRow();
                NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController$$ExternalSyntheticLambda2.f$0.mView;
                if (notificationStackScrollLayout.mAnimationsEnabled && (notificationStackScrollLayout.mIsExpanded || row.mPinnedStatus.isPinned())) {
                    notificationStackScrollLayout.mExpandedGroupView = row;
                    notificationStackScrollLayout.mNeedsAnimation = true;
                }
                row.mChildrenExpanded = z;
                NotificationChildrenContainer notificationChildrenContainer = row.mChildrenContainer;
                if (notificationChildrenContainer != null) {
                    notificationChildrenContainer.setChildrenExpanded(z);
                }
                row.updateBackgroundForGroupState();
                row.updateClickAndFocus();
                notificationStackScrollLayout.onChildHeightChanged(row, false);
                NotificationStackScrollLayout$$ExternalSyntheticLambda3 notificationStackScrollLayout$$ExternalSyntheticLambda3 = new NotificationStackScrollLayout$$ExternalSyntheticLambda3(2);
                notificationStackScrollLayout$$ExternalSyntheticLambda3.f$0 = row;
                VarHandle.storeStoreFence();
                notificationStackScrollLayout.mAnimationFinishedRunnables.add(notificationStackScrollLayout$$ExternalSyntheticLambda3);
            }
        }
    }
}
