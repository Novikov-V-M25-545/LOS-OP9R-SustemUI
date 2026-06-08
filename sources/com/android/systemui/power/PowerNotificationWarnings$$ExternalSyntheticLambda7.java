package com.android.systemui.power;

import android.content.ContentResolver;
import android.content.DialogInterface;
import android.provider.Settings;
import com.android.systemui.settings.UserTrackerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PowerNotificationWarnings$$ExternalSyntheticLambda7 implements DialogInterface.OnClickListener {
    public /* synthetic */ PowerNotificationWarnings f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        PowerNotificationWarnings powerNotificationWarnings = this.f$0;
        int i2 = this.f$1;
        int i3 = this.f$2;
        ContentResolver contentResolver = powerNotificationWarnings.mContext.getContentResolver();
        Settings.Global.putInt(contentResolver, "automatic_power_save_mode", i2);
        Settings.Global.putInt(contentResolver, "low_power_trigger_level", i3);
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) powerNotificationWarnings.mUserTracker;
        Settings.Secure.putIntForUser(contentResolver, "low_power_warning_acknowledged", 1, userTrackerImpl.getUserId());
        Settings.Secure.putIntForUser(contentResolver, "extra_low_power_warning_acknowledged", 1, userTrackerImpl.getUserId());
    }
}
