package com.android.systemui.statusbar.notification.collection.listbuilder.pluggable;

import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotifStabilityManager extends Pluggable {
    public abstract boolean isEntryReorderingAllowed(PipelineEntry pipelineEntry);

    public abstract boolean isEveryChangeAllowed();

    public abstract boolean isGroupPruneAllowed(GroupEntry groupEntry);

    public abstract boolean isParentChangeAllowed(GroupEntry groupEntry);

    public abstract boolean isParentChangeAllowed(NotificationEntry notificationEntry);

    public abstract boolean isSectionChangeAllowed(NotificationEntry notificationEntry);

    public abstract void onBeginRun$1();

    public abstract void onEntryReorderSuppressed();
}
