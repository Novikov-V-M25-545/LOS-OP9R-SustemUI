package com.android.systemui.statusbar.notification.collection.render;

import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifViewBarn {
    public final Map rowMap = new LinkedHashMap();

    public final ExpandableNotificationRowController requireNodeController(PipelineEntry pipelineEntry) {
        ExpandableNotificationRowController expandableNotificationRowController = (ExpandableNotificationRowController) this.rowMap.get(pipelineEntry.key);
        if (expandableNotificationRowController != null) {
            return expandableNotificationRowController;
        }
        throw new IllegalStateException(("No view has been registered for entry: " + pipelineEntry.key).toString());
    }
}
