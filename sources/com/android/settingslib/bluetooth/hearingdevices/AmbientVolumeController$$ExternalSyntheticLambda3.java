package com.android.settingslib.bluetooth.hearingdevices;

import android.bluetooth.AudioInputControl;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientVolumeController$$ExternalSyntheticLambda3 implements Consumer {
    public /* synthetic */ int f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((AudioInputControl) obj).setGainSetting(this.f$0);
    }
}
