package com.android.settingslib.devicestate;

import android.provider.Settings;
import com.android.settingslib.devicestate.DeviceStateAutoRotateSettingManagerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DeviceStateAutoRotateSettingManagerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DeviceStateAutoRotateSettingManagerImpl f$0;
    public /* synthetic */ DeviceStateAutoRotateSettingManagerImpl.AnonymousClass1 f$1;

    @Override // java.lang.Runnable
    public final void run() {
        DeviceStateAutoRotateSettingManagerImpl deviceStateAutoRotateSettingManagerImpl = this.f$0;
        deviceStateAutoRotateSettingManagerImpl.mSecureSettings.mContentResolver.registerContentObserver(Settings.Secure.getUriFor("device_state_rotation_lock"), false, this.f$1, -2);
    }
}
