package com.android.systemui.statusbar.notification.collection;

import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.icon.IconPack;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.data.repository.BundleRepository;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleEntry extends PipelineEntry {
    public ArrayList _children;
    public int bucket;
    public BundleRepository bundleRepository;
    public List children;
    public IconPack icons;
    public StateFlowImpl isSensitive;
    public List rawChildren;
    public ExpandableNotificationRow row;

    @Override // com.android.systemui.statusbar.notification.collection.PipelineEntry
    public final ListEntry asListEntry() {
        return null;
    }

    public final boolean isClearable() {
        StatusBarNotification statusBarNotification;
        ArrayList arrayList = this._children;
        if (arrayList != null && arrayList.isEmpty()) {
            return true;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            NotificationEntry representativeEntry = ((ListEntry) obj).getRepresentativeEntry();
            if (representativeEntry != null && (statusBarNotification = representativeEntry.mSbn) != null && !statusBarNotification.isClearable()) {
                return false;
            }
        }
        return true;
    }
}
