package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpCoordinator$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ HeadsUpCoordinator f$0;
    public /* synthetic */ List f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HeadsUpCoordinator headsUpCoordinator = this.f$0;
        List<PipelineEntry> list = this.f$1;
        headsUpCoordinator.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (PipelineEntry pipelineEntry : list) {
            if (pipelineEntry instanceof BundleEntry) {
                linkedHashMap.put(pipelineEntry.key, GroupLocation.Bundle);
            } else {
                if (!(pipelineEntry instanceof ListEntry)) {
                    throw new NoWhenBranchMatchedException();
                }
                ListEntry listEntry = (ListEntry) pipelineEntry;
                if (listEntry instanceof GroupEntry) {
                    GroupEntry groupEntry = (GroupEntry) listEntry;
                    NotificationEntry notificationEntry = groupEntry.mSummary;
                    if (notificationEntry != null) {
                        linkedHashMap.put(notificationEntry.key, GroupLocation.Summary);
                    }
                    Iterator it = groupEntry.mUnmodifiableChildren.iterator();
                    while (it.hasNext()) {
                        linkedHashMap.put(((NotificationEntry) it.next()).key, GroupLocation.Child);
                    }
                } else {
                    if (!(listEntry instanceof NotificationEntry)) {
                        throw new IllegalStateException(("unhandled type " + listEntry).toString());
                    }
                    linkedHashMap.put(listEntry.key, GroupLocation.Isolated);
                }
            }
        }
        return linkedHashMap;
    }
}
