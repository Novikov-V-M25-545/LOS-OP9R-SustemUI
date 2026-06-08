package com.android.systemui.statusbar.notification.collection.render;

import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class GroupExpansionManagerImpl$$ExternalSyntheticLambda0 implements OnBeforeRenderListListener {
    public /* synthetic */ GroupExpansionManagerImpl f$0;

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
    public final void onBeforeRenderList$1(List list) {
        GroupExpansionManagerImpl groupExpansionManagerImpl = this.f$0;
        if (((ConcurrentHashMap.KeySetView) groupExpansionManagerImpl.mExpandedCollections).isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        GroupExpansionManagerImpl.findRenderingSummariesRecursive(list, hashSet);
        for (EntryAdapter entryAdapter : (ConcurrentHashMap.KeySetView) groupExpansionManagerImpl.mExpandedCollections) {
            Iterator it = hashSet.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((PipelineEntry) it.next()).key.equals(entryAdapter.getKey())) {
                        break;
                    }
                } else {
                    groupExpansionManagerImpl.setGroupExpanded(entryAdapter, false);
                    break;
                }
            }
        }
    }
}
