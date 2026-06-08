package com.android.systemui.power;

import android.R;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.volume.Events;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PowerNotificationWarnings$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ PowerNotificationWarnings f$0;

    @Override // java.lang.Runnable
    public final void run() {
        PowerNotificationWarnings powerNotificationWarnings = this.f$0;
        if (powerNotificationWarnings.mUsbHighTempDialog != null) {
            return;
        }
        SystemUIDialog systemUIDialogCreate = powerNotificationWarnings.mSystemUIDialogFactory.create();
        systemUIDialogCreate.setCancelable(false);
        systemUIDialogCreate.setIconAttribute(R.attr.alertDialogIcon);
        systemUIDialogCreate.setTitle(com.android.wm.shell.R.string.high_temp_alarm_title);
        SystemUIDialog.setShowForAllUsers(systemUIDialogCreate);
        systemUIDialogCreate.setMessage(powerNotificationWarnings.mContext.getString(com.android.wm.shell.R.string.high_temp_alarm_notify_message, ""));
        PowerNotificationWarnings$$ExternalSyntheticLambda1 powerNotificationWarnings$$ExternalSyntheticLambda1 = new PowerNotificationWarnings$$ExternalSyntheticLambda1(0);
        powerNotificationWarnings$$ExternalSyntheticLambda1.f$0 = powerNotificationWarnings;
        VarHandle.storeStoreFence();
        systemUIDialogCreate.setPositiveButton(R.string.ok, powerNotificationWarnings$$ExternalSyntheticLambda1);
        PowerNotificationWarnings$$ExternalSyntheticLambda1 powerNotificationWarnings$$ExternalSyntheticLambda12 = new PowerNotificationWarnings$$ExternalSyntheticLambda1(1);
        powerNotificationWarnings$$ExternalSyntheticLambda12.f$0 = powerNotificationWarnings;
        VarHandle.storeStoreFence();
        systemUIDialogCreate.setNegativeButton(com.android.wm.shell.R.string.high_temp_alarm_help_care_steps, powerNotificationWarnings$$ExternalSyntheticLambda12, true);
        PowerNotificationWarnings$$ExternalSyntheticLambda3 powerNotificationWarnings$$ExternalSyntheticLambda3 = new PowerNotificationWarnings$$ExternalSyntheticLambda3(0);
        powerNotificationWarnings$$ExternalSyntheticLambda3.f$0 = powerNotificationWarnings;
        VarHandle.storeStoreFence();
        systemUIDialogCreate.setOnDismissListener(powerNotificationWarnings$$ExternalSyntheticLambda3);
        systemUIDialogCreate.getWindow().addFlags(2097280);
        systemUIDialogCreate.show();
        powerNotificationWarnings.mUsbHighTempDialog = systemUIDialogCreate;
        Events.writeEvent(19, 3, Boolean.valueOf(powerNotificationWarnings.mKeyguard.isKeyguardLocked()));
    }
}
