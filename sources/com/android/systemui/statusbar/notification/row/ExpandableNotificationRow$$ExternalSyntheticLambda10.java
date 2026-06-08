package com.android.systemui.statusbar.notification.row;

import com.android.systemui.statusbar.notification.SourceType$Companion$from$1;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ExpandableNotificationRow$$ExternalSyntheticLambda10 implements NotifBindPipeline.BindCallback {
    public /* synthetic */ NotificationRebindingTracker$trackRebinding$1 f$0;

    @Override // com.android.systemui.statusbar.notification.row.NotifBindPipeline.BindCallback
    public final void onBindFinished(NotificationEntry notificationEntry) {
        NotificationRebindingTracker$trackRebinding$1 notificationRebindingTracker$trackRebinding$1 = this.f$0;
        SourceType$Companion$from$1 sourceType$Companion$from$1 = ExpandableNotificationRow.BASE_VALUE;
        notificationRebindingTracker$trackRebinding$1.$endTrace.invoke();
        StateFlowImpl stateFlowImpl = notificationRebindingTracker$trackRebinding$1.this$0.rebindingKeys;
        stateFlowImpl.updateState(null, SetsKt.minus((Set) stateFlowImpl.getValue(), notificationRebindingTracker$trackRebinding$1.$key));
    }
}
