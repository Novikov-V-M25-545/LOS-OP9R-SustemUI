package com.android.systemui.accessibility.hearingaid;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import com.android.settingslib.bluetooth.hearingdevices.AmbientVolumeController;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUi;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController$$ExternalSyntheticLambda16;
import com.google.common.collect.HashBiMap;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientVolumeLayout$$ExternalSyntheticLambda0 {
    public /* synthetic */ AmbientVolumeLayout f$0;

    public final void onValueChange(AmbientVolumeSlider ambientVolumeSlider, int i) {
        AmbientVolumeLayout ambientVolumeLayout = this.f$0;
        Integer num = (Integer) ambientVolumeLayout.mSideToSliderMap.inverse().get(ambientVolumeSlider);
        if (num != null) {
            if (ambientVolumeLayout.mUiEventLogger != null) {
                ambientVolumeLayout.mUiEventLogger.log(num.intValue() == 999 ? HearingDevicesUiEvent.HEARING_DEVICES_AMBIENT_CHANGE_UNIFIED : HearingDevicesUiEvent.HEARING_DEVICES_AMBIENT_CHANGE_SEPARATED, ambientVolumeLayout.mLaunchSourceId, null);
            }
            AmbientVolumeUiController ambientVolumeUiController = ambientVolumeLayout.mListener;
            if (ambientVolumeUiController != null) {
                int iIntValue = num.intValue();
                AmbientVolumeController ambientVolumeController = ambientVolumeUiController.mVolumeController;
                HashBiMap hashBiMap = ambientVolumeUiController.mSideToDeviceMap;
                AmbientVolumeUi ambientVolumeUi = ambientVolumeUiController.mAmbientLayout;
                Log.d("AmbientVolumeUiController", "onSliderValueChange: side=" + iIntValue + ", value=" + i);
                ambientVolumeUiController.setVolumeIfValid(iIntValue, i);
                AmbientVolumeUiController$$ExternalSyntheticLambda16 ambientVolumeUiController$$ExternalSyntheticLambda16 = new AmbientVolumeUiController$$ExternalSyntheticLambda16();
                ambientVolumeUiController$$ExternalSyntheticLambda16.f$0 = ambientVolumeUiController;
                ambientVolumeUiController$$ExternalSyntheticLambda16.f$1 = iIntValue;
                ambientVolumeUiController$$ExternalSyntheticLambda16.f$2 = i;
                VarHandle.storeStoreFence();
                if (iIntValue != 999) {
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) hashBiMap.get(num);
                    if (ambientVolumeUiController.isDeviceMuted(bluetoothDevice)) {
                        ((AmbientVolumeLayout) ambientVolumeUi).setSliderMuteState(iIntValue, 0);
                        ambientVolumeController.setMuted(bluetoothDevice, false);
                        ambientVolumeUiController.mContext.getMainThreadHandler().postDelayed(ambientVolumeUiController$$ExternalSyntheticLambda16, 1000L);
                        return;
                    }
                    ambientVolumeUiController$$ExternalSyntheticLambda16.run();
                }
                AmbientVolumeLayout ambientVolumeLayout2 = (AmbientVolumeLayout) ambientVolumeUi;
                if (ambientVolumeLayout2.isMuted()) {
                    ambientVolumeLayout2.setSliderMuteState(iIntValue, 0);
                    Iterator it = ((HashBiMap.View) hashBiMap.values()).iterator();
                    while (it.hasNext()) {
                        ambientVolumeController.setMuted((BluetoothDevice) it.next(), false);
                    }
                    ambientVolumeUiController.mContext.getMainThreadHandler().postDelayed(ambientVolumeUiController$$ExternalSyntheticLambda16, 1000L);
                    return;
                }
                ambientVolumeUiController$$ExternalSyntheticLambda16.run();
            }
        }
    }
}
