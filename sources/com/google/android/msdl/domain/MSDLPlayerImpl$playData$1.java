package com.google.android.msdl.domain;

import android.os.VibrationAttributes;
import android.os.VibrationEffect;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MSDLPlayerImpl$playData$1 implements Runnable {
    public /* synthetic */ VibrationAttributes $attributes;
    public /* synthetic */ VibrationEffect $effect;
    public /* synthetic */ MSDLPlayerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.vibrator.vibrate(this.$effect, this.$attributes);
    }
}
