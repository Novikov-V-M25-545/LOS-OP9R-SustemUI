package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RegionDimensionsPillKt {
    public static final void RegionDimensionsPill(int i, int i2, Modifier modifier, Composer composer, int i3) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1448472542);
        int i4 = i3 | (composerStartRestartGroup.changed(i) ? 4 : 2) | (composerStartRestartGroup.changed(i2) ? 32 : 16) | (composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        if (composerStartRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.largescreen.ui.compose.RegionDimensionsPill (RegionDimensionsPill.kt:39)");
            }
            Modifier modifierWrapContentWidth$default = SizeKt.wrapContentWidth$default(modifier, null, false, 3, null);
            float fM739constructorimpl = Dp.m739constructorimpl(4);
            RoundedCornerShape RoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j = colorScheme.surfaceBright;
            RegionDimensionsPillKt$$ExternalSyntheticLambda0 regionDimensionsPillKt$$ExternalSyntheticLambda0 = new RegionDimensionsPillKt$$ExternalSyntheticLambda0();
            regionDimensionsPillKt$$ExternalSyntheticLambda0.f$0 = i;
            regionDimensionsPillKt$$ExternalSyntheticLambda0.f$1 = i2;
            VarHandle.storeStoreFence();
            SurfaceKt.m300SurfaceT9BRK9s(modifierWrapContentWidth$default, RoundedCornerShape, j, 0L, 0.0f, fM739constructorimpl, ComposableLambdaKt.rememberComposableLambda(1965737059, true, regionDimensionsPillKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 12779520, 88);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            RegionDimensionsPillKt$$ExternalSyntheticLambda1 regionDimensionsPillKt$$ExternalSyntheticLambda1 = new RegionDimensionsPillKt$$ExternalSyntheticLambda1();
            regionDimensionsPillKt$$ExternalSyntheticLambda1.f$0 = i;
            regionDimensionsPillKt$$ExternalSyntheticLambda1.f$1 = i2;
            regionDimensionsPillKt$$ExternalSyntheticLambda1.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(regionDimensionsPillKt$$ExternalSyntheticLambda1);
        }
    }
}
