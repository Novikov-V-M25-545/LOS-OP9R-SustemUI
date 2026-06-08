package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.bluetooth.BluetoothDevice;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientVolumeUiController$$ExternalSyntheticLambda11 implements BiConsumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AmbientVolumeUiController f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ AmbientVolumeUiController$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                AmbientVolumeUiController ambientVolumeUiController = this.f$0;
                int i = this.f$1;
                ambientVolumeUiController.mLocalDataManager.updateGroupAmbient((BluetoothDevice) obj2, i);
                break;
            default:
                AmbientVolumeUiController ambientVolumeUiController2 = this.f$0;
                int i2 = this.f$1;
                ambientVolumeUiController2.mVolumeController.setAmbient((BluetoothDevice) obj2, i2);
                break;
        }
    }
}
