package com.android.systemui.statusbar.notification.collection.coordinator;

import android.app.NotificationChannel;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifBundler;
import java.util.List;
import kotlin.collections.builders.ListBuilder;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleCoordinator$bundler$1 extends NotifBundler {
    public List bundleIds;
    public ListBuilder bundleSpecs;

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifBundler
    public final String getBundleIdOrNull(ListEntry listEntry) {
        String id;
        NotificationEntry notificationEntry;
        NotificationChannel channel;
        String id2;
        String str = BundleCoordinator.debugBundleAppName;
        if (str != null && str.length() != 0 && StringsKt.contains(listEntry.key, str, false)) {
            return "android.app.recs";
        }
        if (!(listEntry instanceof GroupEntry)) {
            NotificationChannel channel2 = ((NotificationEntry) listEntry).mRanking.getChannel();
            if (channel2 == null || (id = channel2.getId()) == null || !this.bundleIds.contains(id)) {
                return null;
            }
            return id;
        }
        GroupEntry groupEntry = (GroupEntry) listEntry;
        if (groupEntry.mUnmodifiableChildren.isEmpty() || (notificationEntry = groupEntry.mSummary) == null || (channel = notificationEntry.mRanking.getChannel()) == null || (id2 = channel.getId()) == null || !this.bundleIds.contains(id2)) {
            return null;
        }
        return id2;
    }
}
