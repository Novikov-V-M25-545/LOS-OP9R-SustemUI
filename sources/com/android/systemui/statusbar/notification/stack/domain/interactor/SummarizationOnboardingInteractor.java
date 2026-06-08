package com.android.systemui.statusbar.notification.stack.domain.interactor;

import android.app.INotificationManager;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationListRepository;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SummarizationOnboardingInteractor {
    public final CoroutineDispatcher bgDispatcher;
    public final INotificationManager notificationManager;
    public final Flow notifsPresent;
    public final Flow onboardingNeeded;
    public final NotificationsSharedPreferencesInteractor sharedPreferencesInteractor;

    public SummarizationOnboardingInteractor(ActiveNotificationListRepository activeNotificationListRepository, NotificationsSharedPreferencesInteractor notificationsSharedPreferencesInteractor, INotificationManager iNotificationManager, SelectedUserInteractor selectedUserInteractor, CoroutineDispatcher coroutineDispatcher) {
        this.sharedPreferencesInteractor = notificationsSharedPreferencesInteractor;
        this.notificationManager = iNotificationManager;
        this.bgDispatcher = coroutineDispatcher;
        StateFlowImpl stateFlowImpl = activeNotificationListRepository.activeNotifications;
        SummarizationOnboardingInteractor$special$$inlined$map$1 summarizationOnboardingInteractor$special$$inlined$map$1 = new SummarizationOnboardingInteractor$special$$inlined$map$1();
        summarizationOnboardingInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowImpl;
        VarHandle.storeStoreFence();
        this.notifsPresent = FlowKt.distinctUntilChanged(summarizationOnboardingInteractor$special$$inlined$map$1);
        this.onboardingNeeded = FlowKt.flowOn(FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(FlowKt.distinctUntilChanged(BooleanFlowOperators.allOf(FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(notificationsSharedPreferencesInteractor.sharedPreferences, new SummarizationOnboardingInteractor$onboardingUnseen$1(2, null))), LatestConflatedKt.mapLatestConflated(selectedUserInteractor.selectedUser, new SummarizationOnboardingInteractor$summarizationAvailableAndDisabled$1(this, null)))), new SummarizationOnboardingInteractor$onboardingNeeded$1(this, null))), coroutineDispatcher);
    }
}
