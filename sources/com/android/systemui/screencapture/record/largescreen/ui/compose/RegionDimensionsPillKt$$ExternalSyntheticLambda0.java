package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RegionDimensionsPillKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f$0;
        int i2 = this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.largescreen.ui.compose.RegionDimensionsPill.<anonymous> (RegionDimensionsPill.kt:46)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.screen_capture_region_dimensions, new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}, composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j = colorScheme.onSurface;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composer.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextKt.m310TextNvy7gAk(strStringResource, PaddingKt.m125paddingVpY3zN4(Modifier.Companion, Dp.m739constructorimpl(16), Dp.m739constructorimpl(12)), j, typography.titleMedium.spanStyle.fontSize, FontWeight.Medium, 0L, null, 0L, 0, false, 0, 0, null, composer, 1572912, 3072, 253864);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
