package com.android.systemui.inputdevice.tutorial.ui.composable;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.ColorKt;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.compose.LottieDynamicPropertiesKt;
import com.airbnb.lottie.compose.LottieDynamicProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LottieHelpersKt {
    /* JADX INFO: renamed from: rememberColorFilterProperty-RPmYEkk, reason: not valid java name */
    public static final LottieDynamicProperty m2297rememberColorFilterPropertyRPmYEkk(String str, long j, Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.inputdevice.tutorial.ui.composable.rememberColorFilterProperty (LottieHelpers.kt:32)");
        }
        LottieDynamicProperty lottieDynamicPropertyRememberLottieDynamicProperty = LottieDynamicPropertiesKt.rememberLottieDynamicProperty(LottieProperty.COLOR_FILTER, new PorterDuffColorFilter(ColorKt.m445toArgb8_81llA(j), PorterDuff.Mode.SRC_ATOP), new String[]{"**", str, "**"}, composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return lottieDynamicPropertyRememberLottieDynamicProperty;
    }
}
