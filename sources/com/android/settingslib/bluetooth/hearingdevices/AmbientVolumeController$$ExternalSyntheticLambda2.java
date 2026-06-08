package com.android.settingslib.bluetooth.hearingdevices;

import android.bluetooth.AudioInputControl;
import android.util.Log;
import com.android.settingslib.bluetooth.hearingdevices.AmbientVolumeController;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientVolumeController$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ Executor f$0;
    public /* synthetic */ AmbientVolumeController.AmbientCallback f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        try {
            ((AudioInputControl) obj).registerCallback(this.f$0, this.f$1);
        } catch (IllegalArgumentException e) {
            Log.i("AmbientController", "Skip registering the callback, " + e.getMessage());
        }
    }
}
