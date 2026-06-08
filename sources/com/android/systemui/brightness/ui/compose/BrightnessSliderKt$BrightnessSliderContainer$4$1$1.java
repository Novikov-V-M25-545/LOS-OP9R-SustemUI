package com.android.systemui.brightness.ui.compose;

import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class BrightnessSliderKt$BrightnessSliderContainer$4$1$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        ((BrightnessSliderViewModel.Companion) this.receiver).getClass();
        return Integer.valueOf(fFloatValue <= 20.0f ? R.drawable.ic_brightness_low : fFloatValue >= 80.0f ? R.drawable.ic_brightness_full : R.drawable.ic_brightness_medium);
    }
}
