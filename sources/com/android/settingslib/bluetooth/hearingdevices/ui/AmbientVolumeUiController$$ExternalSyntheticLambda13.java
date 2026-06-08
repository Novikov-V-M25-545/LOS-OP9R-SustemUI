package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.bluetooth.BluetoothDevice;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientVolumeUiController$$ExternalSyntheticLambda13 implements BiConsumer {
    public /* synthetic */ AmbientVolumeUiController f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        AmbientVolumeUiController ambientVolumeUiController = this.f$0;
        boolean z = this.f$1;
        ambientVolumeUiController.mLocalDataManager.updateAmbientControlExpanded((BluetoothDevice) obj2, z);
    }
}
