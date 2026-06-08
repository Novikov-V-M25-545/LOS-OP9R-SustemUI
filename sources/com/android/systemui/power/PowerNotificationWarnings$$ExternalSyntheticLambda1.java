package com.android.systemui.power;

import android.content.DialogInterface;
import android.content.Intent;
import com.android.settingslib.fuelgauge.BatterySaverUtils;
import com.android.systemui.plugins.ActivityStarter;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PowerNotificationWarnings$$ExternalSyntheticLambda1 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PowerNotificationWarnings f$0;

    public /* synthetic */ PowerNotificationWarnings$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.$r8$classId;
        PowerNotificationWarnings powerNotificationWarnings = this.f$0;
        switch (i2) {
            case 0:
                powerNotificationWarnings.mUsbHighTempDialog = null;
                break;
            case 1:
                String string = powerNotificationWarnings.mContext.getString(R.string.high_temp_alarm_help_url);
                Intent intent = new Intent();
                intent.setClassName("com.android.settings", "com.android.settings.HelpTrampoline");
                intent.putExtra("android.intent.extra.TEXT", string);
                ActivityStarter activityStarter = powerNotificationWarnings.mActivityStarter;
                PowerNotificationWarnings$$ExternalSyntheticLambda4 powerNotificationWarnings$$ExternalSyntheticLambda4 = new PowerNotificationWarnings$$ExternalSyntheticLambda4(0);
                powerNotificationWarnings$$ExternalSyntheticLambda4.f$0 = powerNotificationWarnings;
                VarHandle.storeStoreFence();
                activityStarter.startActivity(intent, true, (ActivityStarter.Callback) powerNotificationWarnings$$ExternalSyntheticLambda4);
                break;
            case 2:
                BatterySaverUtils.setPowerSaveMode(powerNotificationWarnings.mContext, true, false, 1);
                powerNotificationWarnings.logEvent(BatteryWarningEvents$LowBatteryWarningEvent.SAVER_CONFIRM_OK);
                break;
            default:
                powerNotificationWarnings.getClass();
                powerNotificationWarnings.logEvent(BatteryWarningEvents$LowBatteryWarningEvent.SAVER_CONFIRM_CANCEL);
                break;
        }
    }
}
