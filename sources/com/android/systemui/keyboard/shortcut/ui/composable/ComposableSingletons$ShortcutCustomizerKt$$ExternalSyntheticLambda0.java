package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.automirrored.filled.OpenInNewKt;
import androidx.compose.material.icons.filled.InfoKt;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComposableSingletons$ShortcutCustomizerKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ComposableSingletons$ShortcutCustomizerKt.lambda$-995813706.<anonymous> (ShortcutCustomizer.kt:312)");
                    }
                    ShortcutCustomizerKt.PressKeyPrompt(composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return unit;
            case 1:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ComposableSingletons$ShortcutHelperEndSidePanelKt.lambda$-1844008939.<anonymous> (ShortcutHelperEndSidePanel.kt:148)");
                    }
                    ImageVector imageVectorBuild = InfoKt._info;
                    if (imageVectorBuild == null) {
                        ImageVector.Builder builder = new ImageVector.Builder("Filled.Info", Dp.m739constructorimpl(24.0f), Dp.m739constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, false, 96);
                        EmptyList emptyList = VectorKt.EmptyPath;
                        SolidColor solidColor = new SolidColor(Color.Black);
                        PathBuilder pathBuilder = new PathBuilder();
                        pathBuilder.moveTo(12.0f, 2.0f);
                        pathBuilder.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                        pathBuilder.reflectiveCurveToRelative(4.48f, 10.0f, 10.0f, 10.0f);
                        pathBuilder.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
                        pathBuilder.reflectiveCurveTo(17.52f, 2.0f, 12.0f, 2.0f);
                        pathBuilder.close();
                        pathBuilder.moveTo(13.0f, 17.0f);
                        pathBuilder.horizontalLineToRelative(-2.0f);
                        pathBuilder.verticalLineToRelative(-6.0f);
                        pathBuilder.horizontalLineToRelative(2.0f);
                        pathBuilder.verticalLineToRelative(6.0f);
                        pathBuilder.close();
                        pathBuilder.moveTo(13.0f, 9.0f);
                        pathBuilder.horizontalLineToRelative(-2.0f);
                        pathBuilder.lineTo(11.0f, 7.0f);
                        pathBuilder.horizontalLineToRelative(2.0f);
                        pathBuilder.verticalLineToRelative(2.0f);
                        pathBuilder.close();
                        builder.m514addPathoIyEayM(pathBuilder._nodes, 0, "", solidColor, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                        imageVectorBuild = builder.build();
                        InfoKt._info = imageVectorBuild;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                    }
                    ColorScheme colorScheme = (ColorScheme) composer2.consume(ColorSchemeKt.LocalColorScheme);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    IconKt.m270Iconww6aTOc(imageVectorBuild, (String) null, PaddingKt.m124padding3ABfNKs(SizeKt.m139size3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(24)), Dp.m739constructorimpl(8)), colorScheme.onSecondary, composer2, 432, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                return unit;
            case 2:
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (composer3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ComposableSingletons$ShortcutHelperSharedComponentsKt.lambda$-991441064.<anonymous> (ShortcutHelperSharedComponents.kt:329)");
                    }
                    String strStringResource = StringResources_androidKt.stringResource(composer3, R.string.shortcut_helper_search_placeholder);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
                    }
                    Typography typography = (Typography) composer3.consume(TypographyKt.LocalTypography);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    TextKt.m310TextNvy7gAk(strStringResource, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, typography.bodyLarge, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                return unit;
            case 3:
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (composer4.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ComposableSingletons$ShortcutHelperSharedComponentsKt.lambda$694458871.<anonymous> (ShortcutHelperSharedComponents.kt:327)");
                    }
                    ImageVector imageVectorBuild2 = SearchKt._search;
                    if (imageVectorBuild2 == null) {
                        ImageVector.Builder builder2 = new ImageVector.Builder("Filled.Search", Dp.m739constructorimpl(24.0f), Dp.m739constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, false, 96);
                        EmptyList emptyList2 = VectorKt.EmptyPath;
                        SolidColor solidColor2 = new SolidColor(Color.Black);
                        PathBuilder pathBuilder2 = new PathBuilder();
                        pathBuilder2.moveTo(15.5f, 14.0f);
                        pathBuilder2.horizontalLineToRelative(-0.79f);
                        pathBuilder2.lineToRelative(-0.28f, -0.27f);
                        pathBuilder2.curveTo(15.41f, 12.59f, 16.0f, 11.11f, 16.0f, 9.5f);
                        pathBuilder2.curveTo(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f);
                        pathBuilder2.reflectiveCurveTo(3.0f, 5.91f, 3.0f, 9.5f);
                        pathBuilder2.reflectiveCurveTo(5.91f, 16.0f, 9.5f, 16.0f);
                        pathBuilder2.curveToRelative(1.61f, 0.0f, 3.09f, -0.59f, 4.23f, -1.57f);
                        pathBuilder2.lineToRelative(0.27f, 0.28f);
                        pathBuilder2.verticalLineToRelative(0.79f);
                        pathBuilder2.lineToRelative(5.0f, 4.99f);
                        pathBuilder2.lineTo(20.49f, 19.0f);
                        pathBuilder2.lineToRelative(-4.99f, -5.0f);
                        pathBuilder2.close();
                        pathBuilder2.moveTo(9.5f, 14.0f);
                        pathBuilder2.curveTo(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
                        pathBuilder2.reflectiveCurveTo(7.01f, 5.0f, 9.5f, 5.0f);
                        pathBuilder2.reflectiveCurveTo(14.0f, 7.01f, 14.0f, 9.5f);
                        pathBuilder2.reflectiveCurveTo(11.99f, 14.0f, 9.5f, 14.0f);
                        pathBuilder2.close();
                        builder2.m514addPathoIyEayM(pathBuilder2._nodes, 0, "", solidColor2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                        imageVectorBuild2 = builder2.build();
                        SearchKt._search = imageVectorBuild2;
                    }
                    IconKt.m270Iconww6aTOc(imageVectorBuild2, (String) null, (Modifier) null, 0L, composer4, 48, 12);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer4.skipToGroupEnd();
                }
                return unit;
            default:
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (composer5.shouldExecute((iIntValue5 & 3) != 2, iIntValue5 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ComposableSingletons$ShortcutHelperSharedComponentsKt.lambda$-2098445538.<anonymous> (ShortcutHelperSharedComponents.kt:361)");
                    }
                    Alignment.Companion.getClass();
                    Modifier.Companion companion = Modifier.Companion;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.CenterVertically, composer5, 48);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer5.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer5, companion);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
                    Function0 constructor = companion2.getConstructor();
                    if (composer5.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                        throw null;
                    }
                    composer5.startReusableNode();
                    if (composer5.getInserting()) {
                        composer5.createNode(constructor);
                    } else {
                        composer5.useNode();
                    }
                    Composer composerM326constructorimpl = Updater.m326constructorimpl(composer5);
                    Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyRowMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
                    if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                        AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
                    }
                    Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                    TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer5, R.string.shortcut_helper_keyboard_settings_buttons_label), RowScope.weight$default(RowScopeInstance.INSTANCE, companion, 1.0f, false, 2, null), MaterialTheme.getColorScheme(composer5).onSurfaceVariant, TextUnitKt.getSp(16), null, 0L, null, 0L, 0, false, 0, 0, MaterialTheme.getTypography(composer5).titleMedium, composer5, 24576, 0, 131048);
                    SpacerKt.Spacer(SizeKt.m144width3ABfNKs(companion, Dp.m739constructorimpl(8)), composer5, 6);
                    ImageVector imageVectorBuild3 = OpenInNewKt._openInNew;
                    if (imageVectorBuild3 == null) {
                        ImageVector.Builder builder3 = new ImageVector.Builder("AutoMirrored.Filled.OpenInNew", Dp.m739constructorimpl(24.0f), Dp.m739constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, true, 96);
                        EmptyList emptyList3 = VectorKt.EmptyPath;
                        SolidColor solidColor3 = new SolidColor(Color.Black);
                        PathBuilder pathBuilder3 = new PathBuilder();
                        pathBuilder3.moveTo(19.0f, 19.0f);
                        pathBuilder3.horizontalLineTo(5.0f);
                        pathBuilder3.verticalLineTo(5.0f);
                        pathBuilder3.horizontalLineToRelative(7.0f);
                        pathBuilder3.verticalLineTo(3.0f);
                        pathBuilder3.horizontalLineTo(5.0f);
                        pathBuilder3.curveToRelative(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        pathBuilder3.verticalLineToRelative(14.0f);
                        pathBuilder3.curveToRelative(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
                        pathBuilder3.horizontalLineToRelative(14.0f);
                        pathBuilder3.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        pathBuilder3.verticalLineToRelative(-7.0f);
                        pathBuilder3.horizontalLineToRelative(-2.0f);
                        pathBuilder3.verticalLineToRelative(7.0f);
                        pathBuilder3.close();
                        pathBuilder3.moveTo(14.0f, 3.0f);
                        pathBuilder3.verticalLineToRelative(2.0f);
                        pathBuilder3.horizontalLineToRelative(3.59f);
                        pathBuilder3.lineToRelative(-9.83f, 9.83f);
                        pathBuilder3.lineToRelative(1.41f, 1.41f);
                        pathBuilder3.lineTo(19.0f, 6.41f);
                        pathBuilder3.verticalLineTo(10.0f);
                        pathBuilder3.horizontalLineToRelative(2.0f);
                        pathBuilder3.verticalLineTo(3.0f);
                        pathBuilder3.horizontalLineToRelative(-7.0f);
                        pathBuilder3.close();
                        builder3.m514addPathoIyEayM(pathBuilder3._nodes, 0, "", solidColor3, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                        imageVectorBuild3 = builder3.build();
                        OpenInNewKt._openInNew = imageVectorBuild3;
                    }
                    IconKt.m270Iconww6aTOc(imageVectorBuild3, (String) null, SizeKt.m139size3ABfNKs(companion, Dp.m739constructorimpl(24)), MaterialTheme.getColorScheme(composer5).onSurfaceVariant, composer5, 432, 0);
                    composer5.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer5.skipToGroupEnd();
                }
                return unit;
        }
    }
}
