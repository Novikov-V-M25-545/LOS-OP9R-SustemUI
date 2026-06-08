package com.android.systemui.shared.notifications.data.repository;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationSettingsRepository {
    public ReadonlyStateFlow isCooldownEnabled;
    public Flow isNotificationHistoryEnabled;
    public ReadonlyStateFlow shouldExpandBundles;
    public ReadonlyStateFlow zenDuration;
}
