package com.android.systemui.statusbar;

import android.os.RemoteException;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationRemoteInputManager$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ NotificationRemoteInputManager f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationRemoteInputManager notificationRemoteInputManager = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue && notificationRemoteInputManager.mStatusBarStateController.getState() != 1) {
            try {
                notificationRemoteInputManager.mBarService.clearNotificationEffects();
            } catch (RemoteException unused) {
            }
        }
        if (zBooleanValue) {
            notificationRemoteInputManager.getClass();
        } else {
            notificationRemoteInputManager.onPanelCollapsed();
        }
    }
}
