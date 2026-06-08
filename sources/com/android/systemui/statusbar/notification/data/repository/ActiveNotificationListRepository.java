package com.android.systemui.statusbar.notification.data.repository;

import com.android.systemui.statusbar.notification.data.model.NotifStats;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActiveNotificationListRepository {
    public final StateFlowImpl activeNotifications = StateFlowKt.MutableStateFlow(new ActiveNotificationsStore(MapsKt.emptyMap(), MapsKt.emptyMap(), MapsKt.emptyMap(), EmptyList.INSTANCE, MapsKt.emptyMap()));
    public final StateFlowImpl hasFilteredOutSeenNotifications = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    public final StateFlowImpl notifStats = StateFlowKt.MutableStateFlow(NotifStats.empty);
    public final StateFlowImpl topOngoingNotificationKey = StateFlowKt.MutableStateFlow(null);
    public final StateFlowImpl topUnseenNotificationKey = StateFlowKt.MutableStateFlow(null);
}
