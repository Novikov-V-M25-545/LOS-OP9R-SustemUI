package com.android.systemui.accessibility.hearingaid;

import android.content.Context;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import java.lang.invoke.VarHandle;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HearingDevicesChecker {
    public final Context mContext;
    public final LocalBluetoothManager mLocalBluetoothManager;

    public HearingDevicesChecker(Context context, LocalBluetoothManager localBluetoothManager) {
        this.mContext = context;
        this.mLocalBluetoothManager = localBluetoothManager;
    }

    public final boolean isAnyActiveHearingDevice() {
        LocalBluetoothManager localBluetoothManager = this.mLocalBluetoothManager;
        if (localBluetoothManager == null || !localBluetoothManager.mLocalAdapter.mAdapter.isEnabled()) {
            return false;
        }
        Stream stream = localBluetoothManager.mCachedDeviceManager.getCachedDevicesCopy().stream();
        HearingDevicesChecker$$ExternalSyntheticLambda0 hearingDevicesChecker$$ExternalSyntheticLambda0 = new HearingDevicesChecker$$ExternalSyntheticLambda0(1);
        hearingDevicesChecker$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return stream.anyMatch(hearingDevicesChecker$$ExternalSyntheticLambda0);
    }

    public final boolean isAnyPairedHearingDevice() {
        int i = 0;
        LocalBluetoothManager localBluetoothManager = this.mLocalBluetoothManager;
        if (localBluetoothManager == null || !localBluetoothManager.mLocalAdapter.mAdapter.isEnabled()) {
            return false;
        }
        Stream stream = localBluetoothManager.mCachedDeviceManager.getCachedDevicesCopy().stream();
        HearingDevicesChecker$$ExternalSyntheticLambda0 hearingDevicesChecker$$ExternalSyntheticLambda0 = new HearingDevicesChecker$$ExternalSyntheticLambda0(i);
        hearingDevicesChecker$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return stream.anyMatch(hearingDevicesChecker$$ExternalSyntheticLambda0);
    }
}
