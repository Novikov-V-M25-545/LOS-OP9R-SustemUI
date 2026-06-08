package com.android.systemui.statusbar.policy.ui.dialog.composable;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModeTileViewModel;
import java.lang.invoke.VarHandle;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ModeTileKt {
    public static final void ModeTile(ModeTileViewModel modeTileViewModel, Modifier modifier, ModeTileType modeTileType, Composer composer, int i, int i2) {
        long j;
        long j2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-477876006);
        int i3 = (composerStartRestartGroup.changed(modeTileViewModel) ? 4 : 2) | i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i5 = i3 | (composerStartRestartGroup.changed(modeTileType.ordinal()) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        if (composerStartRestartGroup.shouldExecute((i5 & 147) != 146, i5 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.statusbar.policy.ui.dialog.composable.ModeTile (ModeTile.kt:63)");
            }
            if (modeTileViewModel.enabled) {
                composerStartRestartGroup.startReplaceGroup(322668033);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j = colorScheme.primary;
                composerStartRestartGroup.endReplaceGroup();
            } else if (modeTileType == ModeTileType.DEFAULT) {
                composerStartRestartGroup.startReplaceGroup(322670664);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                ColorScheme colorScheme2 = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j = colorScheme2.surfaceVariant;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(322672746);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                ColorScheme colorScheme3 = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j = colorScheme3.primaryContainer;
                composerStartRestartGroup.endReplaceGroup();
            }
            State stateM11animateColorAsStateeuL9pac = SingleValueAnimationKt.m11animateColorAsStateeuL9pac(j, null, null, composerStartRestartGroup, 0, 14);
            if (modeTileViewModel.enabled) {
                composerStartRestartGroup.startReplaceGroup(322678595);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                ColorScheme colorScheme4 = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j2 = colorScheme4.onPrimary;
                composerStartRestartGroup.endReplaceGroup();
            } else if (modeTileType == ModeTileType.DEFAULT) {
                composerStartRestartGroup.startReplaceGroup(322681290);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                ColorScheme colorScheme5 = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j2 = colorScheme5.onSurfaceVariant;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(322683427);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                ColorScheme colorScheme6 = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j2 = colorScheme6.onSurface;
                composerStartRestartGroup.endReplaceGroup();
            }
            ProvidedValue providedValueProvides = ContentColorKt.LocalContentColor.provides(Color.m434boximpl(((Color) SingleValueAnimationKt.m11animateColorAsStateeuL9pac(j2, null, null, composerStartRestartGroup, 0, 14).getValue()).value));
            ModeTileKt$$ExternalSyntheticLambda0 modeTileKt$$ExternalSyntheticLambda0 = new ModeTileKt$$ExternalSyntheticLambda0();
            modeTileKt$$ExternalSyntheticLambda0.f$0 = modeTileType;
            modeTileKt$$ExternalSyntheticLambda0.f$1 = modifier;
            modeTileKt$$ExternalSyntheticLambda0.f$2 = stateM11animateColorAsStateeuL9pac;
            modeTileKt$$ExternalSyntheticLambda0.f$3 = modeTileViewModel;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(129213850, true, modeTileKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ModeTileKt$$ExternalSyntheticLambda1 modeTileKt$$ExternalSyntheticLambda1 = new ModeTileKt$$ExternalSyntheticLambda1();
            modeTileKt$$ExternalSyntheticLambda1.f$0 = modeTileViewModel;
            modeTileKt$$ExternalSyntheticLambda1.f$1 = modifier;
            modeTileKt$$ExternalSyntheticLambda1.f$2 = modeTileType;
            modeTileKt$$ExternalSyntheticLambda1.f$3 = i;
            modeTileKt$$ExternalSyntheticLambda1.f$4 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(modeTileKt$$ExternalSyntheticLambda1);
        }
    }
}
