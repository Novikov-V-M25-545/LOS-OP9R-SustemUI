package com.android.systemui.statusbar.notification.data;

import com.android.systemui.shared.notifications.data.repository.NotificationSettingsRepository;
import com.android.systemui.shared.notifications.data.repository.NotificationSettingsRepository$special$$inlined$map$1;
import com.android.systemui.util.settings.repository.UserAwareSecureSettingsRepository;
import com.android.systemui.util.settings.repository.UserAwareSystemSettingsRepository;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationSettingsRepositoryModule_ProvideNotificationSettingsRepositoryFactory implements Provider {
    public static NotificationSettingsRepository provideNotificationSettingsRepository(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, UserAwareSecureSettingsRepository userAwareSecureSettingsRepository, UserAwareSystemSettingsRepository userAwareSystemSettingsRepository) {
        NotificationSettingsRepository notificationSettingsRepository = new NotificationSettingsRepository();
        Flow flowIntSetting = userAwareSecureSettingsRepository.intSetting(0, "notification_history_enabled");
        NotificationSettingsRepository$special$$inlined$map$1 notificationSettingsRepository$special$$inlined$map$1 = new NotificationSettingsRepository$special$$inlined$map$1(0);
        notificationSettingsRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowIntSetting;
        VarHandle.storeStoreFence();
        notificationSettingsRepository.isNotificationHistoryEnabled = FlowKt.distinctUntilChanged(notificationSettingsRepository$special$$inlined$map$1);
        Flow flowIntSetting2 = userAwareSecureSettingsRepository.intSetting(0, "notification_bundles_always_expand");
        NotificationSettingsRepository$special$$inlined$map$1 notificationSettingsRepository$special$$inlined$map$12 = new NotificationSettingsRepository$special$$inlined$map$1(1);
        notificationSettingsRepository$special$$inlined$map$12.$this_unsafeTransform$inlined = flowIntSetting2;
        VarHandle.storeStoreFence();
        Flow flowFlowOn = FlowKt.flowOn(notificationSettingsRepository$special$$inlined$map$12, coroutineDispatcher);
        Boolean bool = Boolean.FALSE;
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        notificationSettingsRepository.shouldExpandBundles = FlowKt.stateIn(flowFlowOn, coroutineScope, startedEagerly, bool);
        Flow flowIntSetting3 = userAwareSystemSettingsRepository.intSetting(0, "notification_cooldown_enabled");
        NotificationSettingsRepository$special$$inlined$map$1 notificationSettingsRepository$special$$inlined$map$13 = new NotificationSettingsRepository$special$$inlined$map$1(2);
        notificationSettingsRepository$special$$inlined$map$13.$this_unsafeTransform$inlined = flowIntSetting3;
        VarHandle.storeStoreFence();
        notificationSettingsRepository.isCooldownEnabled = FlowKt.stateIn(FlowKt.flowOn(notificationSettingsRepository$special$$inlined$map$13, coroutineDispatcher), coroutineScope, startedEagerly, Boolean.TRUE);
        notificationSettingsRepository.zenDuration = FlowKt.stateIn(FlowKt.flowOn(FlowKt.distinctUntilChanged(userAwareSecureSettingsRepository.intSetting(0, "zen_duration")), coroutineDispatcher), coroutineScope, startedEagerly, -1);
        VarHandle.storeStoreFence();
        return notificationSettingsRepository;
    }
}
