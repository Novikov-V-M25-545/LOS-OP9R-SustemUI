package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.bluetooth.AudioInputControl;
import android.bluetooth.BluetoothDevice;
import android.util.ArraySet;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.settingslib.bluetooth.hearingdevices.AmbientVolumeController;
import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceLocalDataManager;
import com.android.systemui.accessibility.hearingaid.AmbientVolumeLayout;
import com.android.systemui.accessibility.hearingaid.AmbientVolumeSlider;
import com.google.android.material.slider.Slider;
import java.util.List;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientVolumeUiController$$ExternalSyntheticLambda4 implements BiConsumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AmbientVolumeUiController f$0;

    public /* synthetic */ AmbientVolumeUiController$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i = this.$r8$classId;
        AmbientVolumeUiController ambientVolumeUiController = this.f$0;
        Integer num = (Integer) obj;
        BluetoothDevice bluetoothDevice = (BluetoothDevice) obj2;
        switch (i) {
            case 0:
                AmbientVolumeUi ambientVolumeUi = ambientVolumeUiController.mAmbientLayout;
                HearingDeviceLocalDataManager hearingDeviceLocalDataManager = ambientVolumeUiController.mLocalDataManager;
                if (!ambientVolumeUiController.isDeviceMuted(bluetoothDevice)) {
                    HearingDeviceLocalDataManager.Data data = hearingDeviceLocalDataManager.get(bluetoothDevice);
                    ambientVolumeUiController.mVolumeController.setAmbient(bluetoothDevice, ((AmbientVolumeLayout) ambientVolumeUi).mExpanded ? data.ambient : data.groupAmbient);
                }
                hearingDeviceLocalDataManager.updateAmbientControlExpanded(bluetoothDevice, ((AmbientVolumeLayout) ambientVolumeUi).mExpanded);
                break;
            case 1:
                AmbientVolumeUi ambientVolumeUi2 = ambientVolumeUiController.mAmbientLayout;
                AmbientVolumeController ambientVolumeController = ambientVolumeUiController.mVolumeController;
                if (!((ArraySet) ambientVolumeUiController.mRangeInitializedSliderSides).contains(num)) {
                    List ambientControls = ambientVolumeController.getAmbientControls(bluetoothDevice);
                    int i2 = HearingDeviceLocalDataManager.Data.$r8$clinit;
                    boolean zIsEmpty = ambientControls.isEmpty();
                    int gainSettingMin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
                    int gainSettingMax = !zIsEmpty ? ((AudioInputControl) ambientControls.getFirst()).getGainSettingMax() : Integer.MIN_VALUE;
                    List ambientControls2 = ambientVolumeController.getAmbientControls(bluetoothDevice);
                    if (!ambientControls2.isEmpty()) {
                        gainSettingMin = ((AudioInputControl) ambientControls2.getFirst()).getGainSettingMin();
                    }
                    if (gainSettingMin != gainSettingMax) {
                        num.intValue();
                        AmbientVolumeLayout ambientVolumeLayout = (AmbientVolumeLayout) ambientVolumeUi2;
                        AmbientVolumeSlider ambientVolumeSlider = (AmbientVolumeSlider) ambientVolumeLayout.mSideToSliderMap.get(num);
                        if (ambientVolumeSlider != null) {
                            Slider slider = ambientVolumeSlider.mSlider;
                            slider.valueFrom = gainSettingMin;
                            slider.dirtyConfig = true;
                            slider.postInvalidate();
                            Slider slider2 = ambientVolumeSlider.mSlider;
                            slider2.valueTo = gainSettingMax;
                            slider2.dirtyConfig = true;
                            slider2.postInvalidate();
                        }
                        List list = ExpandableControlUi.VALID_SIDES;
                        AmbientVolumeSlider ambientVolumeSlider2 = (AmbientVolumeSlider) ambientVolumeLayout.mSideToSliderMap.get(999);
                        if (ambientVolumeSlider2 != null) {
                            Slider slider3 = ambientVolumeSlider2.mSlider;
                            slider3.valueFrom = gainSettingMin;
                            slider3.dirtyConfig = true;
                            slider3.postInvalidate();
                            Slider slider4 = ambientVolumeSlider2.mSlider;
                            slider4.valueTo = gainSettingMax;
                            slider4.dirtyConfig = true;
                            slider4.postInvalidate();
                        }
                        ((ArraySet) ambientVolumeUiController.mRangeInitializedSliderSides).add(num);
                        ((ArraySet) ambientVolumeUiController.mRangeInitializedSliderSides).add(999);
                    }
                }
                break;
            default:
                ambientVolumeUiController.loadLocalDataToUi(bluetoothDevice);
                break;
        }
    }
}
