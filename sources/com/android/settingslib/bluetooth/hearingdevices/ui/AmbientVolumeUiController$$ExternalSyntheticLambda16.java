package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.bluetooth.BluetoothDevice;
import com.google.common.collect.HashBiMap;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientVolumeUiController$$ExternalSyntheticLambda16 implements Runnable {
    public /* synthetic */ AmbientVolumeUiController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        AmbientVolumeUiController ambientVolumeUiController = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        HashBiMap hashBiMap = ambientVolumeUiController.mSideToDeviceMap;
        List list = ExpandableControlUi.VALID_SIDES;
        if (i != 999) {
            ambientVolumeUiController.mVolumeController.setAmbient((BluetoothDevice) hashBiMap.get(Integer.valueOf(i)), i2);
            return;
        }
        AmbientVolumeUiController$$ExternalSyntheticLambda11 ambientVolumeUiController$$ExternalSyntheticLambda11 = new AmbientVolumeUiController$$ExternalSyntheticLambda11(1);
        ambientVolumeUiController$$ExternalSyntheticLambda11.f$0 = ambientVolumeUiController;
        ambientVolumeUiController$$ExternalSyntheticLambda11.f$1 = i2;
        VarHandle.storeStoreFence();
        hashBiMap.forEach(ambientVolumeUiController$$ExternalSyntheticLambda11);
    }
}
