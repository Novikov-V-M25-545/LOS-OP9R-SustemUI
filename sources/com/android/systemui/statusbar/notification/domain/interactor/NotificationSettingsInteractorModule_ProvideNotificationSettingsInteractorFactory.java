package com.android.systemui.statusbar.notification.domain.interactor;

import com.android.systemui.shared.notifications.data.repository.NotificationSettingsRepository;
import com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationSettingsInteractorModule_ProvideNotificationSettingsInteractorFactory implements Provider {
    public static NotificationSettingsInteractor provideNotificationSettingsInteractor(NotificationSettingsRepository notificationSettingsRepository) {
        NotificationSettingsInteractor notificationSettingsInteractor = new NotificationSettingsInteractor();
        notificationSettingsInteractor.isNotificationHistoryEnabled = notificationSettingsRepository.isNotificationHistoryEnabled;
        notificationSettingsInteractor.isCooldownEnabled = notificationSettingsRepository.isCooldownEnabled;
        notificationSettingsInteractor.shouldExpandBundles = notificationSettingsRepository.shouldExpandBundles;
        VarHandle.storeStoreFence();
        return notificationSettingsInteractor;
    }
}
