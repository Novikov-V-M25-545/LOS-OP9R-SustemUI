package com.android.systemui.statusbar;

import android.os.VibrationAttributes;
import android.os.VibrationEffect;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VibratorHelper$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ VibratorHelper f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ VibrationEffect f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ VibrationAttributes f$5;

    @Override // java.lang.Runnable
    public final void run() {
        VibratorHelper vibratorHelper = this.f$0;
        vibratorHelper.mVibrator.vibrate(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5);
    }
}
