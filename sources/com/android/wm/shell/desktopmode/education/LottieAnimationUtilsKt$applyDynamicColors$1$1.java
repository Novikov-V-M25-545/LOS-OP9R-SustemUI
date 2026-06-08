package com.android.wm.shell.desktopmode.education;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import com.airbnb.lottie.value.SimpleLottieValueCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LottieAnimationUtilsKt$applyDynamicColors$1$1 implements SimpleLottieValueCallback {
    public /* synthetic */ long $color;

    @Override // com.airbnb.lottie.value.SimpleLottieValueCallback
    public final Object getValue() {
        return new PorterDuffColorFilter(ColorKt.m445toArgb8_81llA(this.$color), PorterDuff.Mode.SRC_ATOP);
    }
}
