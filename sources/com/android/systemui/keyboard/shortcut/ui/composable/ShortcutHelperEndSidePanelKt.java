package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.SwitchKt$$ExternalSyntheticOutline0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShortcutHelperEndSidePanelKt {
    public static final void AppCustomShortcutLimitContainer(Modifier modifier, Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1165893802);
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.AppCustomShortcutLimitContainer (ShortcutHelperEndSidePanel.kt:130)");
            }
            float f = 40;
            Modifier modifierM124padding3ABfNKs = PaddingKt.m124padding3ABfNKs(BackgroundKt.m32backgroundbw27NRU(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), MaterialTheme.getColorScheme(composerStartRestartGroup).secondaryContainer, RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(f))), Dp.m739constructorimpl(16));
            Alignment.Companion companion = Alignment.Companion;
            companion.getClass();
            Arrangement arrangement = Arrangement.INSTANCE;
            float fM739constructorimpl = Dp.m739constructorimpl(12);
            arrangement.getClass();
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.m96spacedBy0680j_4(fM739constructorimpl), Alignment.Companion.CenterVertically, composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM124padding3ABfNKs);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM326constructorimpl = Updater.m326constructorimpl(composerStartRestartGroup);
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyRowMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
            Modifier.Companion companion3 = Modifier.Companion;
            SurfaceKt.m300SurfaceT9BRK9s(SizeKt.m139size3ABfNKs(companion3, Dp.m739constructorimpl(f)), roundedCornerShape, MaterialTheme.getColorScheme(composerStartRestartGroup).secondary, 0L, 0.0f, 0.0f, ComposableSingletons$ShortcutHelperEndSidePanelKt.f31lambda$1844008939, composerStartRestartGroup, 12582918, 120);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.m96spacedBy0680j_4(Dp.m739constructorimpl(2)), companion.getStart(), composerStartRestartGroup, 54);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion3);
            Function0 constructor2 = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM326constructorimpl2 = Updater.m326constructorimpl(composerStartRestartGroup);
            Function2 function2M2 = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl2, measurePolicyColumnMeasurePolicy, composerM326constructorimpl2, currentCompositionLocalMap2);
            if (composerM326constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode2, composerM326constructorimpl2, iHashCode2, function2M2);
            }
            Updater.m327setimpl(composerM326constructorimpl2, modifierMaterializeModifier2, companion2.getSetModifier());
            composer2 = composerStartRestartGroup;
            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_app_custom_shortcut_limit_exceeded), null, MaterialTheme.getColorScheme(composerStartRestartGroup).onSecondaryContainer, 0L, null, 0L, TextAlign.m712boximpl(3), 0L, 0, false, 0, 0, MaterialTheme.getTypography(composerStartRestartGroup).titleMediumEmphasized, composer2, 0, 0, 130042);
            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer2, R.string.shortcut_helper_app_custom_shortcut_limit_exceeded_instruction), null, MaterialTheme.getColorScheme(composer2).onSecondaryContainer, 0L, null, 0L, TextAlign.m712boximpl(3), 0L, 0, false, 0, 0, MaterialTheme.getTypography(composer2).labelMedium, composer2, 0, 0, 130042);
            if (SwitchKt$$ExternalSyntheticOutline0.m(composer2)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda4 shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda4 = new ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda4();
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda4.f$0 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void EndSidePanel(com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState.Active r17, kotlin.jvm.functions.Function1 r18, com.android.systemui.keyboard.shortcut.ui.model.ShortcutCategoryUi r19, androidx.compose.ui.Modifier r20, kotlin.jvm.functions.Function1 r21, androidx.compose.runtime.Composer r22, int r23) {
        /*
            Method dump skipped, instruction units count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperEndSidePanelKt.EndSidePanel(com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState$Active, kotlin.jvm.functions.Function1, com.android.systemui.keyboard.shortcut.ui.model.ShortcutCategoryUi, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    public static final void SubCategoryContainerDualPane(String str, ShortcutSubCategory shortcutSubCategory, boolean z, Function1 function1, boolean z2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1683722576);
        int i3 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changedInstance(shortcutSubCategory) ? 32 : 16) | (composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR) | (composerStartRestartGroup.changed(z2) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES);
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.SubCategoryContainerDualPane (ShortcutHelperEndSidePanel.kt:186)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null);
            RoundedCornerShape roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(28));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j = colorScheme.surfaceBright;
            ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0 shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0 = new ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0(i4);
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0.f$0 = shortcutSubCategory;
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0.f$1 = z;
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0.f$2 = str;
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0.f$3 = z2;
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0.f$4 = function1;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-26093035, true, shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54);
            i2 = 1;
            SurfaceKt.m300SurfaceT9BRK9s(modifierFillMaxWidth$default, roundedCornerShapeM181RoundedCornerShape0680j_4, j, 0L, 0.0f, 0.0f, composableLambdaRememberComposableLambda, composerStartRestartGroup, 12582918, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i2 = 1;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0 shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda02 = new ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0(i2);
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda02.f$2 = str;
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda02.f$0 = shortcutSubCategory;
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda02.f$1 = z;
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda02.f$4 = function1;
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda02.f$3 = z2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda02);
        }
    }
}
