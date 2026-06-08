package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$2;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationLoggerViewModel {
    public ActiveNotificationsInteractor$special$$inlined$map$2 activeNotificationRanks;
    public NotificationLoggerViewModel$special$$inlined$map$1 activeNotifications;
    public ReadonlyStateFlow isLockscreenOrShadeInteractive;
    public StateFlowImpl isOnLockScreen;
}
