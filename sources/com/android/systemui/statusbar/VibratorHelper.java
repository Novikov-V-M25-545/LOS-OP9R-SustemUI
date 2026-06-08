package com.android.systemui.statusbar;

import android.media.AudioAttributes;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class VibratorHelper {
    public final Executor mExecutor;
    public final Vibrator mVibrator;

    static {
        VibrationAttributes.createForUsage(18);
        VibrationEffect.get(0);
        VibrationEffect.get(1);
        VibrationAttributes.createForUsage(50);
        VibrationAttributes.createForUsage(65);
    }

    public VibratorHelper(Vibrator vibrator) {
        this(vibrator, Executors.newSingleThreadExecutor());
    }

    public final void cancel() {
        if (hasVibrator()) {
            Executor executor = this.mExecutor;
            Vibrator vibrator = this.mVibrator;
            Objects.requireNonNull(vibrator);
            VibratorHelper$$ExternalSyntheticLambda3 vibratorHelper$$ExternalSyntheticLambda3 = new VibratorHelper$$ExternalSyntheticLambda3();
            vibratorHelper$$ExternalSyntheticLambda3.f$0 = vibrator;
            VarHandle.storeStoreFence();
            executor.execute(vibratorHelper$$ExternalSyntheticLambda3);
        }
    }

    public final boolean hasVibrator() {
        Vibrator vibrator = this.mVibrator;
        return vibrator != null && vibrator.hasVibrator();
    }

    public final void vibrate(VibrationEffect vibrationEffect, AudioAttributes audioAttributes) {
        if (hasVibrator()) {
            Executor executor = this.mExecutor;
            VibratorHelper$$ExternalSyntheticLambda0 vibratorHelper$$ExternalSyntheticLambda0 = new VibratorHelper$$ExternalSyntheticLambda0(1);
            vibratorHelper$$ExternalSyntheticLambda0.f$0 = this;
            vibratorHelper$$ExternalSyntheticLambda0.f$1 = vibrationEffect;
            vibratorHelper$$ExternalSyntheticLambda0.f$2 = audioAttributes;
            VarHandle.storeStoreFence();
            executor.execute(vibratorHelper$$ExternalSyntheticLambda0);
        }
    }

    public VibratorHelper(Vibrator vibrator, Executor executor) {
        this.mExecutor = executor;
        this.mVibrator = vibrator;
    }

    public final void vibrate(VibrationEffect vibrationEffect) {
        if (hasVibrator()) {
            Executor executor = this.mExecutor;
            VibratorHelper$$ExternalSyntheticLambda1 vibratorHelper$$ExternalSyntheticLambda1 = new VibratorHelper$$ExternalSyntheticLambda1();
            vibratorHelper$$ExternalSyntheticLambda1.f$0 = this;
            vibratorHelper$$ExternalSyntheticLambda1.f$1 = vibrationEffect;
            VarHandle.storeStoreFence();
            executor.execute(vibratorHelper$$ExternalSyntheticLambda1);
        }
    }
}
