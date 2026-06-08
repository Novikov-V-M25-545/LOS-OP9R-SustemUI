package com.android.systemui.biometrics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.biometrics.BiometricSourceType;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricNotificationBroadcastReceiver extends BroadcastReceiver {
    public Context mContext;
    public BiometricNotificationDialogFactory mNotificationDialogFactory;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        action.hashCode();
        if (action.equals("fingerprint_action_show_reenroll_dialog")) {
            BiometricNotificationDialogFactory biometricNotificationDialogFactory = this.mNotificationDialogFactory;
            int userId = this.mContext.getUserId();
            Context context2 = this.mContext;
            Objects.requireNonNull(context2);
            BiometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0 biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0 = new BiometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0();
            biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0.f$0 = context2;
            VarHandle.storeStoreFence();
            biometricNotificationDialogFactory.createReenrollDialog(userId, biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0, BiometricSourceType.FINGERPRINT, intent.getBooleanExtra("is_reenroll_forced", false)).show();
            return;
        }
        if (action.equals("face_action_show_reenroll_dialog")) {
            BiometricNotificationDialogFactory biometricNotificationDialogFactory2 = this.mNotificationDialogFactory;
            int userId2 = this.mContext.getUserId();
            Context context3 = this.mContext;
            Objects.requireNonNull(context3);
            BiometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0 biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda02 = new BiometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0();
            biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda02.f$0 = context3;
            VarHandle.storeStoreFence();
            biometricNotificationDialogFactory2.createReenrollDialog(userId2, biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda02, BiometricSourceType.FACE, false).show();
        }
    }
}
