package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.os.UserHandle;
import android.os.UserManager;
import com.android.systemui.statusbar.policy.BluetoothControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BluetoothTile$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ BluetoothTile f$0;

    @Override // java.lang.Runnable
    public final void run() {
        BluetoothTile bluetoothTile = this.f$0;
        BluetoothControllerImpl bluetoothControllerImpl = bluetoothTile.mController;
        UserManager userManager = bluetoothControllerImpl.mUserManager;
        int i = bluetoothControllerImpl.mCurrentUser;
        if (userManager.hasUserRestriction("no_config_bluetooth", UserHandle.of(i)) || bluetoothControllerImpl.mUserManager.hasUserRestriction("no_bluetooth", UserHandle.of(i))) {
            bluetoothTile.mActivityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.BLUETOOTH_SETTINGS"), 0);
        } else {
            bluetoothTile.toggleBluetooth();
        }
    }
}
