package com.android.settingslib.bluetooth.hearingdevices.metrics;

import android.provider.Settings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingDeviceLocalDataManager$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ HearingDeviceLocalDataManager f$0;
    public /* synthetic */ StringBuilder f$1;

    @Override // java.lang.Runnable
    public final void run() {
        Settings.Global.putStringForUser(this.f$0.mContext.getContentResolver(), "hearing_device_local_ambient_volume", this.f$1.toString(), 0);
    }
}
