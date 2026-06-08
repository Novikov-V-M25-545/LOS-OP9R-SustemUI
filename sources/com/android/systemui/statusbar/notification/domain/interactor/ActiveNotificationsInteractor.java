package com.android.systemui.statusbar.notification.domain.interactor;

import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationListRepository;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActiveNotificationsInteractor {
    public final ActiveNotificationsInteractor$special$$inlined$map$2 activeNotificationRanks;
    public final ActiveNotificationsInteractor$special$$inlined$map$2 allRepresentativeNotifications;
    public final Flow areAnyNotificationsPresent;
    public final Flow hasClearableAlertingNotifications;
    public final Flow hasClearableNotifications;
    public final Flow hasNonClearableSilentNotifications;
    public final Flow ongoingCallNotification;
    public final Flow promotedOngoingNotifications;
    public final ActiveNotificationListRepository repository;
    public final Flow topLevelRepresentativeNotifications;

    public ActiveNotificationsInteractor(ActiveNotificationListRepository activeNotificationListRepository, CoroutineDispatcher coroutineDispatcher) {
        this.repository = activeNotificationListRepository;
        StateFlowImpl stateFlowImpl = activeNotificationListRepository.activeNotifications;
        ActiveNotificationsInteractor$special$$inlined$map$1 activeNotificationsInteractor$special$$inlined$map$1 = new ActiveNotificationsInteractor$special$$inlined$map$1();
        activeNotificationsInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowImpl;
        activeNotificationsInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowFlowOn = FlowKt.flowOn(activeNotificationsInteractor$special$$inlined$map$1, coroutineDispatcher);
        this.topLevelRepresentativeNotifications = flowFlowOn;
        StateFlowImpl stateFlowImpl2 = activeNotificationListRepository.activeNotifications;
        int i = 0;
        ActiveNotificationsInteractor$special$$inlined$map$2 activeNotificationsInteractor$special$$inlined$map$2 = new ActiveNotificationsInteractor$special$$inlined$map$2(i);
        activeNotificationsInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = stateFlowImpl2;
        VarHandle.storeStoreFence();
        this.allRepresentativeNotifications = activeNotificationsInteractor$special$$inlined$map$2;
        ActiveNotificationsInteractor$special$$inlined$map$4 activeNotificationsInteractor$special$$inlined$map$4 = new ActiveNotificationsInteractor$special$$inlined$map$4(i);
        activeNotificationsInteractor$special$$inlined$map$4.$this_unsafeTransform$inlined = flowFlowOn;
        VarHandle.storeStoreFence();
        this.promotedOngoingNotifications = FlowKt.flowOn(FlowKt.distinctUntilChanged(activeNotificationsInteractor$special$$inlined$map$4), coroutineDispatcher);
        int i2 = 1;
        ActiveNotificationsInteractor$special$$inlined$map$4 activeNotificationsInteractor$special$$inlined$map$42 = new ActiveNotificationsInteractor$special$$inlined$map$4(i2);
        activeNotificationsInteractor$special$$inlined$map$42.$this_unsafeTransform$inlined = activeNotificationsInteractor$special$$inlined$map$2;
        VarHandle.storeStoreFence();
        this.ongoingCallNotification = FlowKt.flowOn(FlowKt.distinctUntilChanged(activeNotificationsInteractor$special$$inlined$map$42), coroutineDispatcher);
        ActiveNotificationsInteractor$special$$inlined$map$2 activeNotificationsInteractor$special$$inlined$map$22 = new ActiveNotificationsInteractor$special$$inlined$map$2(2);
        activeNotificationsInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = stateFlowImpl2;
        VarHandle.storeStoreFence();
        this.areAnyNotificationsPresent = FlowKt.flowOn(FlowKt.distinctUntilChanged(activeNotificationsInteractor$special$$inlined$map$22), coroutineDispatcher);
        ActiveNotificationsInteractor$special$$inlined$map$2 activeNotificationsInteractor$special$$inlined$map$23 = new ActiveNotificationsInteractor$special$$inlined$map$2(3);
        activeNotificationsInteractor$special$$inlined$map$23.$this_unsafeTransform$inlined = stateFlowImpl2;
        VarHandle.storeStoreFence();
        this.activeNotificationRanks = activeNotificationsInteractor$special$$inlined$map$23;
        StateFlowImpl stateFlowImpl3 = activeNotificationListRepository.notifStats;
        ActiveNotificationsInteractor$special$$inlined$map$2 activeNotificationsInteractor$special$$inlined$map$24 = new ActiveNotificationsInteractor$special$$inlined$map$2(4);
        activeNotificationsInteractor$special$$inlined$map$24.$this_unsafeTransform$inlined = stateFlowImpl3;
        VarHandle.storeStoreFence();
        this.hasClearableNotifications = FlowKt.flowOn(FlowKt.distinctUntilChanged(activeNotificationsInteractor$special$$inlined$map$24), coroutineDispatcher);
        ActiveNotificationsInteractor$special$$inlined$map$2 activeNotificationsInteractor$special$$inlined$map$25 = new ActiveNotificationsInteractor$special$$inlined$map$2(5);
        activeNotificationsInteractor$special$$inlined$map$25.$this_unsafeTransform$inlined = stateFlowImpl3;
        VarHandle.storeStoreFence();
        this.hasClearableAlertingNotifications = FlowKt.flowOn(FlowKt.distinctUntilChanged(activeNotificationsInteractor$special$$inlined$map$25), coroutineDispatcher);
        ActiveNotificationsInteractor$special$$inlined$map$2 activeNotificationsInteractor$special$$inlined$map$26 = new ActiveNotificationsInteractor$special$$inlined$map$2(i2);
        activeNotificationsInteractor$special$$inlined$map$26.$this_unsafeTransform$inlined = stateFlowImpl3;
        VarHandle.storeStoreFence();
        this.hasNonClearableSilentNotifications = FlowKt.flowOn(FlowKt.distinctUntilChanged(activeNotificationsInteractor$special$$inlined$map$26), coroutineDispatcher);
    }

    public final int getAllNotificationsCountValue() {
        return ((ActiveNotificationsStore) this.repository.activeNotifications.getValue()).individuals.size();
    }

    public final boolean getAreAnyNotificationsPresentValue() {
        return !((ActiveNotificationsStore) this.repository.activeNotifications.getValue()).renderList.isEmpty();
    }
}
