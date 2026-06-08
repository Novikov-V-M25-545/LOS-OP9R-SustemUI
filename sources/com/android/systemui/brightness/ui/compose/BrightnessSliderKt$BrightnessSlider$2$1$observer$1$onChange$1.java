package com.android.systemui.brightness.ui.compose;

import android.content.ContentResolver;
import androidx.compose.runtime.MutableState;
import lineageos.providers.LineageSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BrightnessSliderKt$BrightnessSlider$2$1$observer$1$onChange$1 implements Runnable {
    public /* synthetic */ ContentResolver $cr;
    public /* synthetic */ MutableState $showAutoBrightness$delegate;

    @Override // java.lang.Runnable
    public final void run() {
        MutableState mutableState = this.$showAutoBrightness$delegate;
        ContentResolver contentResolver = this.$cr;
        contentResolver.getClass();
        boolean z = false;
        try {
            if (LineageSettings.Secure.getIntForUser(contentResolver, "qs_show_auto_brightness", 1, -2) != 0) {
                z = true;
            }
        } catch (Throwable unused) {
        }
        mutableState.setValue(Boolean.valueOf(z));
    }
}
