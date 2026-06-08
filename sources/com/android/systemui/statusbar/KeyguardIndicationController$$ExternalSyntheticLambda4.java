package com.android.systemui.statusbar;

import android.app.AlarmManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardIndicationController$$ExternalSyntheticLambda4 implements AlarmManager.OnAlarmListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardIndicationController f$0;

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() {
        int i = this.$r8$classId;
        KeyguardIndicationController keyguardIndicationController = this.f$0;
        switch (i) {
            case 0:
                if (keyguardIndicationController.mTransientIndication != null) {
                    keyguardIndicationController.mTransientIndication = null;
                    keyguardIndicationController.mHideTransientMessageHandler.cancel();
                    keyguardIndicationController.updateTransient();
                }
                break;
            default:
                keyguardIndicationController.hideBiometricMessage();
                break;
        }
    }
}
