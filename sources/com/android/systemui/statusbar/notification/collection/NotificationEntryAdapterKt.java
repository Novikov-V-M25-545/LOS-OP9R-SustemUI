package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationEntryAdapterKt {
    public static final boolean access$isDebugBundled(NotificationEntry notificationEntry) {
        String str = BundleCoordinator.debugBundleAppName;
        if (str == null || str.length() == 0) {
            return false;
        }
        for (PipelineEntry pipelineEntry = notificationEntry.attachState.parent; pipelineEntry != null; pipelineEntry = pipelineEntry.attachState.parent) {
            if (pipelineEntry instanceof BundleEntry) {
                return true;
            }
        }
        return false;
    }
}
