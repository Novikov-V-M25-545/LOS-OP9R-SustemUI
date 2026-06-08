package com.android.systemui.statusbar;

import android.os.VibrationEffect;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VibratorHelper$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ VibratorHelper f$0;
    public /* synthetic */ VibrationEffect f$1;

    @Override // java.lang.Runnable
    public final void run() {
        VibratorHelper vibratorHelper = this.f$0;
        vibratorHelper.mVibrator.vibrate(this.f$1);
    }
}
