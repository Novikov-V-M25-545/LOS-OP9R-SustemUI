package com.android.systemui.statusbar;

import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import dagger.Lazy;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda3 implements Consumer {
    public /* synthetic */ NotificationLockscreenUserManagerImpl f$0;
    public /* synthetic */ Lazy f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        String str;
        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = this.f$0;
        Lazy lazy = this.f$1;
        boolean z = notificationLockscreenUserManagerImpl.mConnectedToWifi.get();
        WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) ((WifiRepository) lazy.get()).getWifiNetwork().getValue();
        boolean z2 = (!(wifiNetworkModel instanceof WifiNetworkModel.Active) || (str = ((WifiNetworkModel.Active) wifiNetworkModel).ssid) == null || Intrinsics.areEqual(str, "<unknown ssid>")) ? false : true;
        if (z != z2) {
            notificationLockscreenUserManagerImpl.mLastWifiConnectionTime.set(System.currentTimeMillis());
            notificationLockscreenUserManagerImpl.mConnectedToWifi.set(z2);
            notificationLockscreenUserManagerImpl.notifyNotificationStateChanged();
        }
    }
}
