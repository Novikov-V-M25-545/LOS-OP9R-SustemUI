package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PreparationCoordinator$$ExternalSyntheticLambda2 implements OnBeforeFinalizeFilterListener {
    public /* synthetic */ PreparationCoordinator f$0;

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener
    public final void onBeforeFinalizeFilter(List list) {
        PreparationCoordinator preparationCoordinator = this.f$0;
        preparationCoordinator.getClass();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            PipelineEntry pipelineEntry = (PipelineEntry) list.get(i);
            if (pipelineEntry instanceof BundleEntry) {
                for (ListEntry listEntry : ((BundleEntry) pipelineEntry).children) {
                    String str = BundleCoordinator.debugBundleAppName;
                    if (listEntry instanceof GroupEntry) {
                        preparationCoordinator.inflateRequiredGroupViews((GroupEntry) listEntry);
                    } else {
                        preparationCoordinator.inflateRequiredNotifViews((NotificationEntry) listEntry);
                    }
                }
            } else if (pipelineEntry instanceof GroupEntry) {
                preparationCoordinator.inflateRequiredGroupViews((GroupEntry) pipelineEntry);
            } else {
                preparationCoordinator.inflateRequiredNotifViews((NotificationEntry) pipelineEntry);
            }
        }
    }
}
