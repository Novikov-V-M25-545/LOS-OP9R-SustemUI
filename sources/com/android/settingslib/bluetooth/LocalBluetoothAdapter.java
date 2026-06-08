package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothAdapter;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LocalBluetoothAdapter {
    public static LocalBluetoothAdapter sInstance;
    public BluetoothAdapter mAdapter;
    public LocalBluetoothProfileManager mProfileManager;
    public int mState;

    public static synchronized LocalBluetoothAdapter getInstance() {
        BluetoothAdapter defaultAdapter;
        try {
            if (sInstance == null && (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) != null) {
                LocalBluetoothAdapter localBluetoothAdapter = new LocalBluetoothAdapter();
                localBluetoothAdapter.mState = ConstraintSet.Layout.UNSET_GONE_MARGIN;
                localBluetoothAdapter.mAdapter = defaultAdapter;
                VarHandle.storeStoreFence();
                sInstance = localBluetoothAdapter;
            }
        } catch (Throwable th) {
            throw th;
        }
        return sInstance;
    }

    public final void setBluetoothStateInt(int i) {
        LocalBluetoothProfileManager localBluetoothProfileManager;
        synchronized (this) {
            try {
                if (this.mState == i) {
                    return;
                }
                this.mState = i;
                if (i != 12 || (localBluetoothProfileManager = this.mProfileManager) == null) {
                    return;
                }
                localBluetoothProfileManager.updateLocalProfiles();
                localBluetoothProfileManager.mEventManager.readPairedDevices();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
