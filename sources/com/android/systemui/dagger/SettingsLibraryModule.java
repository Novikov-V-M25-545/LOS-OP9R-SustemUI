package com.android.systemui.dagger;

import android.content.Context;
import android.os.Handler;
import android.os.UserHandle;
import com.android.settingslib.bluetooth.HearingAidDeviceManager;
import com.android.settingslib.bluetooth.LocalBluetoothAdapter;
import com.android.settingslib.bluetooth.LocalBluetoothManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SettingsLibraryModule {
    public static HearingAidDeviceManager provideHearingAidDeviceManager(LocalBluetoothManager localBluetoothManager) {
        if (localBluetoothManager == null) {
            return null;
        }
        return localBluetoothManager.mCachedDeviceManager.getHearingAidDeviceManager();
    }

    public static LocalBluetoothManager provideLocalBluetoothController(Context context, Handler handler) {
        UserHandle userHandle = UserHandle.ALL;
        LocalBluetoothAdapter localBluetoothAdapter = LocalBluetoothAdapter.getInstance();
        if (localBluetoothAdapter == null) {
            return null;
        }
        return new LocalBluetoothManager(localBluetoothAdapter, context, handler, userHandle);
    }
}
