package com.android.compose;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PlatformSliderDefaults {
    static {
        Dp.m739constructorimpl(8);
    }

    public static PlatformSliderColors defaultPlatformSliderColors(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.compose.PlatformSliderDefaults.defaultPlatformSliderColors (PlatformSlider.kt:458)");
        }
        long j = MaterialTheme.getColorScheme(composer).secondaryContainer;
        long j2 = MaterialTheme.getColorScheme(composer).primary;
        long j3 = MaterialTheme.getColorScheme(composer).onPrimary;
        long j4 = MaterialTheme.getColorScheme(composer).onPrimary;
        long j5 = MaterialTheme.getColorScheme(composer).onSecondaryContainer;
        long j6 = MaterialTheme.getColorScheme(composer).surfaceContainerHighest;
        long j7 = MaterialTheme.getColorScheme(composer).surfaceContainerHighest;
        long j8 = MaterialTheme.getColorScheme(composer).outline;
        long j9 = MaterialTheme.getColorScheme(composer).onSurfaceVariant;
        PlatformSliderColors platformSliderColors = new PlatformSliderColors();
        platformSliderColors.trackColor = j;
        platformSliderColors.indicatorColor = j2;
        platformSliderColors.iconColor = j3;
        platformSliderColors.labelColorOnIndicator = j4;
        platformSliderColors.labelColorOnTrack = j5;
        platformSliderColors.disabledTrackColor = j6;
        platformSliderColors.disabledIndicatorColor = j7;
        platformSliderColors.disabledIconColor = j8;
        platformSliderColors.disabledLabelColor = j9;
        VarHandle.storeStoreFence();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return platformSliderColors;
    }
}
