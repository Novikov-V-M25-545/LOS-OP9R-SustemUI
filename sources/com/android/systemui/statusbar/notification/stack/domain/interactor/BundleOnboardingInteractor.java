package com.android.systemui.statusbar.notification.stack.domain.interactor;

import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationListRepository;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleOnboardingInteractor {
    public final Flow onboardingNeeded;
    public final NotificationsSharedPreferencesInteractor sharedPreferencesInteractor;

    public BundleOnboardingInteractor(ActiveNotificationListRepository activeNotificationListRepository, NotificationsSharedPreferencesInteractor notificationsSharedPreferencesInteractor, CoroutineDispatcher coroutineDispatcher) {
        this.sharedPreferencesInteractor = notificationsSharedPreferencesInteractor;
        StateFlowImpl stateFlowImpl = activeNotificationListRepository.activeNotifications;
        BundleOnboardingInteractor$special$$inlined$map$1 bundleOnboardingInteractor$special$$inlined$map$1 = new BundleOnboardingInteractor$special$$inlined$map$1();
        bundleOnboardingInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowImpl;
        VarHandle.storeStoreFence();
        this.onboardingNeeded = FlowKt.flowOn(FlowKt.distinctUntilChanged(BooleanFlowOperators.allOf(FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(notificationsSharedPreferencesInteractor.sharedPreferences, new BundleOnboardingInteractor$onboardingUnseen$1(2, null))), FlowKt.distinctUntilChanged(bundleOnboardingInteractor$special$$inlined$map$1))), coroutineDispatcher);
    }
}
