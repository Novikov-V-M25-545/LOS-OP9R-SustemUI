package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeTransformGroupsListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PreparationCoordinator$$ExternalSyntheticLambda1 implements OnBeforeTransformGroupsListener {
    public /* synthetic */ PreparationCoordinator f$0;

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeTransformGroupsListener
    public final void onBeforeTransformGroups(List list) {
        PreparationCoordinator preparationCoordinator = this.f$0;
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
            if (listEntryAsListEntry != null) {
                String str = PreparationCoordinator.getPackage(listEntryAsListEntry);
                if (str != null) {
                    hashSet.add(str);
                }
            } else if (pipelineEntry instanceof BundleEntry) {
                Iterator it2 = ((BundleEntry) pipelineEntry).children.iterator();
                while (it2.hasNext()) {
                    String str2 = PreparationCoordinator.getPackage((ListEntry) it2.next());
                    if (str2 != null) {
                        hashSet.add(str2);
                    }
                }
            }
        }
        preparationCoordinator.mAppIconProvider.purgeCache(hashSet);
        preparationCoordinator.mNotificationIconStyleProvider.purgeCache(hashSet);
    }
}
