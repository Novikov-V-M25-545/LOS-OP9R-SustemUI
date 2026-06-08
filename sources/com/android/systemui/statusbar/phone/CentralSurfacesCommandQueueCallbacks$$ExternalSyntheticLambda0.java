package com.android.systemui.statusbar.phone;

import android.os.Vibrator;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesCommandQueueCallbacks$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ CentralSurfacesCommandQueueCallbacks f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((Vibrator) obj).vibrate(this.f$0.mCameraLaunchGestureVibrationEffect, CentralSurfacesCommandQueueCallbacks.HARDWARE_FEEDBACK_VIBRATION_ATTRIBUTES);
    }
}
