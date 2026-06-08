package com.android.settingslib.bluetooth.hearingdevices;

import android.bluetooth.AudioInputControl;
import android.util.Log;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientVolumeController$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ boolean f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        try {
            ((AudioInputControl) obj).setMute(this.f$0 ? 1 : 0);
        } catch (IllegalStateException unused) {
            Log.w("AmbientController", "Remote mute state is currently disabled.");
        }
    }
}
