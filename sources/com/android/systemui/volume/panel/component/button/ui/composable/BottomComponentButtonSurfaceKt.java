package com.android.systemui.volume.panel.component.button.ui.composable;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BottomComponentButtonSurfaceKt {
    public static final void BottomComponentButtonSurface(Modifier modifier, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(579714087);
        int i2 = i | 6;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            modifier = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.volume.panel.component.button.ui.composable.BottomComponentButtonSurface (BottomComponentButtonSurface.kt:33)");
            }
            Modifier modifierM131height3ABfNKs = SizeKt.m131height3ABfNKs(modifier, Dp.m739constructorimpl(64));
            RoundedCornerShape roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(28));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            SurfaceKt.m300SurfaceT9BRK9s(modifierM131height3ABfNKs, roundedCornerShapeM181RoundedCornerShape0680j_4, colorScheme.surface, 0L, 0.0f, 0.0f, function2, composerStartRestartGroup, 12582912, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BottomComponentButtonSurfaceKt$$ExternalSyntheticLambda0 bottomComponentButtonSurfaceKt$$ExternalSyntheticLambda0 = new BottomComponentButtonSurfaceKt$$ExternalSyntheticLambda0();
            bottomComponentButtonSurfaceKt$$ExternalSyntheticLambda0.f$0 = modifier;
            bottomComponentButtonSurfaceKt$$ExternalSyntheticLambda0.f$1 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bottomComponentButtonSurfaceKt$$ExternalSyntheticLambda0);
        }
    }
}
