package com.android.systemui.statusbar.notification.collection.coordinator;

import android.os.SystemClock;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleCoordinator$bundleAppDataUpdater$1 implements OnBeforeRenderListListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BundleCoordinator this$0;

    public /* synthetic */ BundleCoordinator$bundleAppDataUpdater$1(int i) {
        this.$r8$classId = i;
    }

    public static final void onBeforeRenderList$lambda$5$collectAppData(List list, BundleEntry bundleEntry, List list2) {
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ListEntry listEntry = (ListEntry) it.next();
            if (listEntry instanceof NotificationEntry) {
                list.add(BundleCoordinatorKt.access$toAppData((NotificationEntry) listEntry));
            } else {
                if (!(listEntry instanceof GroupEntry)) {
                    throw new IllegalStateException(("bundleAppDataUpdater: unexpected ListEntry type: " + Reflection.getOrCreateKotlinClass(listEntry.getClass()).getSimpleName() + " while collecting AppData for BundleEntry (key: " + bundleEntry.key + ")").toString());
                }
                GroupEntry groupEntry = (GroupEntry) listEntry;
                NotificationEntry notificationEntry = groupEntry.mSummary;
                if (notificationEntry != null) {
                    list.add(BundleCoordinatorKt.access$toAppData(notificationEntry));
                }
                onBeforeRenderList$lambda$5$collectAppData(list, bundleEntry, groupEntry.mUnmodifiableChildren);
            }
        }
    }

    public static final void onBeforeRenderList$updateEntryList(Set set, long j, List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            if (pipelineEntry instanceof NotificationEntry) {
                if (set.add(pipelineEntry)) {
                    ((NotificationEntry) pipelineEntry).updateBundle(str, j);
                }
            } else if (pipelineEntry instanceof GroupEntry) {
                GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                NotificationEntry notificationEntry = groupEntry.mSummary;
                if (notificationEntry != null && set.add(notificationEntry)) {
                    notificationEntry.updateBundle(str, j);
                }
                onBeforeRenderList$updateEntryList(set, j, groupEntry.mUnmodifiableChildren, str);
            } else {
                if (!(pipelineEntry instanceof BundleEntry)) {
                    throw new IllegalStateException(("Unexpected PipelineEntry type: " + Reflection.getOrCreateKotlinClass(pipelineEntry.getClass()).getSimpleName() + " with key " + pipelineEntry.key).toString());
                }
                onBeforeRenderList$updateEntryList(set, j, ((BundleEntry) pipelineEntry).children, pipelineEntry.key);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
    public final void onBeforeRenderList$1(List list) {
        switch (this.$r8$classId) {
            case 0:
                list.getClass();
                BundleCoordinator.forEachBundleEntry(list, new BundleCoordinator$bundleCountUpdater$1$$ExternalSyntheticLambda0(1));
                break;
            default:
                ((SystemClockImpl) this.this$0.systemClock).getClass();
                long jUptimeMillis = SystemClock.uptimeMillis();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                list.getClass();
                onBeforeRenderList$updateEntryList(linkedHashSet, jUptimeMillis, list, null);
                break;
        }
    }
}
