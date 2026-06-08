package com.android.systemui.keyboard.stickykeys.ui.view;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.ShapesKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.systemui.keyboard.stickykeys.shared.model.ModifierKey;
import com.android.systemui.keyboard.stickykeys.ui.viewmodel.StickyKeysIndicatorViewModel;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class StickyKeysIndicatorKt {
    /* JADX INFO: renamed from: StickyKeyText-GLLOLKI, reason: not valid java name */
    public static final void m2310StickyKeyTextGLLOLKI(ModifierKey modifierKey, boolean z, Modifier modifier, Composer composer, int i) {
        Composer composer2;
        Modifier modifier2;
        long j;
        Composer composerStartRestartGroup = composer.startRestartGroup(1454168994);
        int i2 = i | (composerStartRestartGroup.changed(modifierKey.ordinal()) ? 4 : 2) | (composerStartRestartGroup.changed(z) ? 32 : 16) | 384;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            modifier2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.stickykeys.ui.view.StickyKeyText (StickyKeysIndicator.kt:81)");
            }
            String displayedText = modifierKey.getDisplayedText();
            FontWeight fontWeight = z ? FontWeight.Bold : FontWeight.Normal;
            TextStyle textStyle = MaterialTheme.getTypography(composerStartRestartGroup).bodyMedium;
            if (z) {
                composerStartRestartGroup.startReplaceGroup(2108687414);
                j = MaterialTheme.getColorScheme(composerStartRestartGroup).inverseOnSurface;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(2108766712);
                j = MaterialTheme.getColorScheme(composerStartRestartGroup).outlineVariant;
                composerStartRestartGroup.endReplaceGroup();
            }
            composer2 = composerStartRestartGroup;
            TextKt.m310TextNvy7gAk(displayedText, modifier2, j, 0L, fontWeight, 0L, null, 0L, 0, false, 0, 0, textStyle, composer2, 48, 0, 131000);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            StickyKeysIndicatorKt$$ExternalSyntheticLambda6 stickyKeysIndicatorKt$$ExternalSyntheticLambda6 = new StickyKeysIndicatorKt$$ExternalSyntheticLambda6();
            stickyKeysIndicatorKt$$ExternalSyntheticLambda6.f$0 = modifierKey;
            stickyKeysIndicatorKt$$ExternalSyntheticLambda6.f$1 = z;
            stickyKeysIndicatorKt$$ExternalSyntheticLambda6.f$2 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(stickyKeysIndicatorKt$$ExternalSyntheticLambda6);
        }
    }

    public static final void StickyKeysIndicator(StickyKeysIndicatorViewModel stickyKeysIndicatorViewModel, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-322293386);
        int i2 = i | (composerStartRestartGroup.changedInstance(stickyKeysIndicatorViewModel) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.stickykeys.ui.view.StickyKeysIndicator (StickyKeysIndicator.kt:58)");
            }
            StickyKeysIndicator((Map) FlowExtKt.collectAsStateWithLifecycle(stickyKeysIndicatorViewModel.indicatorContent, MapsKt.emptyMap(), composerStartRestartGroup, 48).getValue(), null, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            StickyKeysIndicatorKt$$ExternalSyntheticLambda0 stickyKeysIndicatorKt$$ExternalSyntheticLambda0 = new StickyKeysIndicatorKt$$ExternalSyntheticLambda0(3);
            stickyKeysIndicatorKt$$ExternalSyntheticLambda0.f$0 = stickyKeysIndicatorViewModel;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(stickyKeysIndicatorKt$$ExternalSyntheticLambda0);
        }
    }

    public static final void StickyKeysIndicator(Map map, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(371615851);
        int i2 = 4;
        int i3 = i | (composerStartRestartGroup.changedInstance(map) ? 4 : 2) | 48;
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            modifier = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.stickykeys.ui.view.StickyKeysIndicator (StickyKeysIndicator.kt:64)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j = colorScheme.inverseSurface;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-shapes> (MaterialTheme.kt:138)");
            }
            Shapes shapes = (Shapes) composerStartRestartGroup.consume(ShapesKt.LocalShapes);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            CornerBasedShape cornerBasedShape = shapes.medium;
            Modifier modifierM144width3ABfNKs = SizeKt.m144width3ABfNKs(SizeKt.m133heightInVpY3zN4$default(modifier, Dp.m739constructorimpl(84), 0.0f, 2, null), Dp.m739constructorimpl(96));
            StickyKeysIndicatorKt$$ExternalSyntheticLambda0 stickyKeysIndicatorKt$$ExternalSyntheticLambda0 = new StickyKeysIndicatorKt$$ExternalSyntheticLambda0(i2);
            stickyKeysIndicatorKt$$ExternalSyntheticLambda0.f$0 = map;
            VarHandle.storeStoreFence();
            SurfaceKt.m300SurfaceT9BRK9s(modifierM144width3ABfNKs, cornerBasedShape, j, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1119523152, true, stickyKeysIndicatorKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            StickyKeysIndicatorKt$$ExternalSyntheticLambda5 stickyKeysIndicatorKt$$ExternalSyntheticLambda5 = new StickyKeysIndicatorKt$$ExternalSyntheticLambda5();
            stickyKeysIndicatorKt$$ExternalSyntheticLambda5.f$0 = map;
            stickyKeysIndicatorKt$$ExternalSyntheticLambda5.f$1 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(stickyKeysIndicatorKt$$ExternalSyntheticLambda5);
        }
    }
}
