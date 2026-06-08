package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.FloatingToolbarColors;
import androidx.compose.material3.FloatingToolbarDefaults;
import androidx.compose.material3.FloatingToolbarKt;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.FloatingToolbarTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ToolbarKt {
    /* JADX INFO: renamed from: Toolbar-WH-ejsw, reason: not valid java name */
    public static final void m2545ToolbarWHejsw(Function0 function0, Modifier modifier, FloatingToolbarColors floatingToolbarColors, float f, Function3 function3, Composer composer, int i) {
        int i2;
        FloatingToolbarColors floatingToolbarColors2;
        float fM739constructorimpl;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1122545346);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(true) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= LineageHardwareManager.FEATURE_VIBRATOR;
        }
        int i4 = i2 | 24576;
        if ((196608 & i) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function3) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i4) != 74898, i4 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.screencapture.common.ui.compose.defaultColors (Toolbar.kt:66)");
                }
                float f2 = FloatingToolbarDefaults.ContainerSize;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
                ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                long j = colorScheme.surfaceBright;
                long j2 = Color.Unspecified;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.FloatingToolbarDefaults.standardFloatingToolbarColors (FloatingToolbar.kt:874)");
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                ColorScheme colorScheme2 = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                FloatingToolbarColors floatingToolbarColors3 = colorScheme2.defaultFloatingToolbarStandardColorsCached;
                if (floatingToolbarColors3 == null) {
                    ColorSchemeKeyTokens colorSchemeKeyTokens = FloatingToolbarTokens.StandardContainerColor;
                    long jFromToken = ColorSchemeKt.fromToken(colorScheme2, colorSchemeKeyTokens);
                    long jM256contentColorFor4WTKRHQ = ColorSchemeKt.m256contentColorFor4WTKRHQ(colorScheme2, ColorSchemeKt.fromToken(colorScheme2, colorSchemeKeyTokens));
                    ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.PrimaryContainer;
                    FloatingToolbarColors floatingToolbarColors4 = new FloatingToolbarColors(jFromToken, jM256contentColorFor4WTKRHQ, ColorSchemeKt.fromToken(colorScheme2, colorSchemeKeyTokens2), ColorSchemeKt.m256contentColorFor4WTKRHQ(colorScheme2, ColorSchemeKt.fromToken(colorScheme2, colorSchemeKeyTokens2)));
                    colorScheme2.defaultFloatingToolbarStandardColorsCached = floatingToolbarColors4;
                    floatingToolbarColors3 = floatingToolbarColors4;
                }
                if (j == 16) {
                    j = floatingToolbarColors3.toolbarContainerColor;
                }
                long j3 = j;
                long j4 = j2 != 16 ? j2 : floatingToolbarColors3.toolbarContentColor;
                long j5 = j2 != 16 ? j2 : floatingToolbarColors3.fabContainerColor;
                if (j2 == 16) {
                    j2 = floatingToolbarColors3.fabContentColor;
                }
                FloatingToolbarColors floatingToolbarColors5 = new FloatingToolbarColors(j3, j4, j5, j2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                fM739constructorimpl = Dp.m739constructorimpl(2);
                i3 = i4 & (-7169);
                floatingToolbarColors2 = floatingToolbarColors5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                fM739constructorimpl = f;
                i3 = i4 & (-7169);
                floatingToolbarColors2 = floatingToolbarColors;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.common.ui.compose.Toolbar (Toolbar.kt:44)");
            }
            int i5 = i3;
            Shape containerShape = FloatingToolbarDefaults.getContainerShape(composerStartRestartGroup);
            ToolbarKt$$ExternalSyntheticLambda0 toolbarKt$$ExternalSyntheticLambda0 = new ToolbarKt$$ExternalSyntheticLambda0();
            toolbarKt$$ExternalSyntheticLambda0.f$0 = function0;
            VarHandle.storeStoreFence();
            FloatingToolbarKt.m262HorizontalFloatingToolbarLJWHXA8(modifier, floatingToolbarColors2, null, containerShape, ComposableLambdaKt.rememberComposableLambda(1634141558, true, toolbarKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), fM739constructorimpl, 0.0f, function3, composerStartRestartGroup, ((i5 << 12) & 234881024) | (i5 & 14) | 1572864 | ((i5 >> 3) & 112), (i5 >> 15) & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            floatingToolbarColors2 = floatingToolbarColors;
            fM739constructorimpl = f;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ToolbarKt$$ExternalSyntheticLambda1 toolbarKt$$ExternalSyntheticLambda1 = new ToolbarKt$$ExternalSyntheticLambda1();
            toolbarKt$$ExternalSyntheticLambda1.f$1 = function0;
            toolbarKt$$ExternalSyntheticLambda1.f$2 = modifier;
            toolbarKt$$ExternalSyntheticLambda1.f$3 = floatingToolbarColors2;
            toolbarKt$$ExternalSyntheticLambda1.f$4 = fM739constructorimpl;
            toolbarKt$$ExternalSyntheticLambda1.f$5 = function3;
            toolbarKt$$ExternalSyntheticLambda1.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(toolbarKt$$ExternalSyntheticLambda1);
        }
    }
}
