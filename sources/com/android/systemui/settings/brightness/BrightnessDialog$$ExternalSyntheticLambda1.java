package com.android.systemui.settings.brightness;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BrightnessDialog$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ BrightnessDialog f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        BrightnessDialog brightnessDialog = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i = BrightnessDialog.DIALOG_TIMEOUT_MILLIS;
        if (zBooleanValue) {
            brightnessDialog.finish();
        } else {
            brightnessDialog.getClass();
        }
    }
}
