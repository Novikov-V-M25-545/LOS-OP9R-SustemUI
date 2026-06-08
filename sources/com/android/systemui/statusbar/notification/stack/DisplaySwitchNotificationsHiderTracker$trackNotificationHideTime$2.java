package com.android.systemui.statusbar.notification.stack;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplaySwitchNotificationsHiderTracker$trackNotificationHideTime$2 implements FlowCollector {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DisplaySwitchNotificationsHiderTracker this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                DisplaySwitchNotificationsHiderTracker displaySwitchNotificationsHiderTracker = this.this$0;
                if (zBooleanValue) {
                    displaySwitchNotificationsHiderTracker.latencyTracker.onActionStart(26);
                } else {
                    displaySwitchNotificationsHiderTracker.latencyTracker.onActionEnd(26);
                }
                break;
            default:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                DisplaySwitchNotificationsHiderTracker displaySwitchNotificationsHiderTracker2 = this.this$0;
                if (zBooleanValue2) {
                    displaySwitchNotificationsHiderTracker2.latencyTracker.onActionStart(27);
                } else {
                    displaySwitchNotificationsHiderTracker2.latencyTracker.onActionEnd(27);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
