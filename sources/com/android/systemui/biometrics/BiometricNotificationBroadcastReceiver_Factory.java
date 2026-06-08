package com.android.systemui.biometrics;

import android.content.Context;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BiometricNotificationBroadcastReceiver_Factory implements Provider {
    public static BiometricNotificationBroadcastReceiver newInstance(Context context, BiometricNotificationDialogFactory biometricNotificationDialogFactory) {
        BiometricNotificationBroadcastReceiver biometricNotificationBroadcastReceiver = new BiometricNotificationBroadcastReceiver();
        biometricNotificationBroadcastReceiver.mContext = context;
        biometricNotificationBroadcastReceiver.mNotificationDialogFactory = biometricNotificationDialogFactory;
        VarHandle.storeStoreFence();
        return biometricNotificationBroadcastReceiver;
    }
}
