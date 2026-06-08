package com.android.systemui.statusbar.notification.stack.data.repository;

import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationViewHeightRepository {
    public final StateFlowImpl isCurrentGestureExpandingNotification;
    public final StateFlowImpl isCurrentGestureInGuts;
    public final StateFlowImpl syntheticScroll = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));

    public NotificationViewHeightRepository() {
        Boolean bool = Boolean.FALSE;
        this.isCurrentGestureExpandingNotification = StateFlowKt.MutableStateFlow(bool);
        this.isCurrentGestureInGuts = StateFlowKt.MutableStateFlow(bool);
    }
}
