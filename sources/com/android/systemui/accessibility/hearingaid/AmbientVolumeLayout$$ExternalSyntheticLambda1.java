package com.android.systemui.accessibility.hearingaid;

import android.bluetooth.BluetoothDevice;
import android.view.View;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController$$ExternalSyntheticLambda4;
import com.google.common.collect.HashBiMap;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientVolumeLayout$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AmbientVolumeLayout f$0;

    public /* synthetic */ AmbientVolumeLayout$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        AmbientVolumeLayout ambientVolumeLayout = this.f$0;
        switch (i) {
            case 0:
                int i2 = AmbientVolumeLayout.$r8$clinit;
                if (ambientVolumeLayout.isMutable()) {
                    ambientVolumeLayout.setSliderMuteState(999, !ambientVolumeLayout.isMuted() ? 1 : 0);
                    if (ambientVolumeLayout.mUiEventLogger != null) {
                        ambientVolumeLayout.mUiEventLogger.log(ambientVolumeLayout.isMuted() ? HearingDevicesUiEvent.HEARING_DEVICES_AMBIENT_MUTE : HearingDevicesUiEvent.HEARING_DEVICES_AMBIENT_UNMUTE, ambientVolumeLayout.mLaunchSourceId, null);
                    }
                    AmbientVolumeUiController ambientVolumeUiController = ambientVolumeLayout.mListener;
                    if (ambientVolumeUiController != null) {
                        HashBiMap hashBiMap = ambientVolumeUiController.mSideToDeviceMap;
                        AmbientVolumeLayout ambientVolumeLayout2 = (AmbientVolumeLayout) ambientVolumeUiController.mAmbientLayout;
                        if (!ambientVolumeLayout2.isMuted()) {
                            AmbientVolumeUiController$$ExternalSyntheticLambda4 ambientVolumeUiController$$ExternalSyntheticLambda4 = new AmbientVolumeUiController$$ExternalSyntheticLambda4(2);
                            ambientVolumeUiController$$ExternalSyntheticLambda4.f$0 = ambientVolumeUiController;
                            VarHandle.storeStoreFence();
                            hashBiMap.forEach(ambientVolumeUiController$$ExternalSyntheticLambda4);
                        }
                        Iterator it = ((HashBiMap.View) hashBiMap.values()).iterator();
                        while (it.hasNext()) {
                            ambientVolumeUiController.mVolumeController.setMuted((BluetoothDevice) it.next(), ambientVolumeLayout2.isMuted());
                        }
                    }
                    break;
                }
                break;
            default:
                if (ambientVolumeLayout.mExpandable) {
                    boolean z = ambientVolumeLayout.mExpanded;
                    boolean z2 = !z;
                    if (z != z2) {
                        ambientVolumeLayout.mExpanded = z2;
                        ambientVolumeLayout.updateExpandIcon();
                        HashBiMap hashBiMap2 = ambientVolumeLayout.mSideToSliderMap;
                        AmbientVolumeLayout$$ExternalSyntheticLambda3 ambientVolumeLayout$$ExternalSyntheticLambda3 = new AmbientVolumeLayout$$ExternalSyntheticLambda3();
                        ambientVolumeLayout$$ExternalSyntheticLambda3.f$0 = ambientVolumeLayout;
                        VarHandle.storeStoreFence();
                        hashBiMap2.forEach(ambientVolumeLayout$$ExternalSyntheticLambda3);
                        ambientVolumeLayout.updateVolumeLevel();
                    }
                    HearingDevicesUiEventLogger hearingDevicesUiEventLogger = ambientVolumeLayout.mUiEventLogger;
                    if (hearingDevicesUiEventLogger != null) {
                        hearingDevicesUiEventLogger.log(ambientVolumeLayout.mExpanded ? HearingDevicesUiEvent.HEARING_DEVICES_AMBIENT_EXPAND_CONTROLS : HearingDevicesUiEvent.HEARING_DEVICES_AMBIENT_COLLAPSE_CONTROLS, ambientVolumeLayout.mLaunchSourceId, null);
                    }
                    AmbientVolumeUiController ambientVolumeUiController2 = ambientVolumeLayout.mListener;
                    if (ambientVolumeUiController2 != null) {
                        HashBiMap hashBiMap3 = ambientVolumeUiController2.mSideToDeviceMap;
                        AmbientVolumeUiController$$ExternalSyntheticLambda4 ambientVolumeUiController$$ExternalSyntheticLambda42 = new AmbientVolumeUiController$$ExternalSyntheticLambda4(0);
                        ambientVolumeUiController$$ExternalSyntheticLambda42.f$0 = ambientVolumeUiController2;
                        VarHandle.storeStoreFence();
                        hashBiMap3.forEach(ambientVolumeUiController$$ExternalSyntheticLambda42);
                        ambientVolumeUiController2.mLocalDataManager.flush();
                    }
                    break;
                }
                break;
        }
    }
}
