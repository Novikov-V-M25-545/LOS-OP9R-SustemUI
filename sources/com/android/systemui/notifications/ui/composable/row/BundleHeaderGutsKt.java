package com.android.systemui.notifications.ui.composable.row;

import android.content.Context;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.filled.SettingsKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidBlendMode_androidKt;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.graphics.vector.VectorPainterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BundleHeaderGutsKt {
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void BottomRow(com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel r32, androidx.compose.ui.Modifier r33, androidx.compose.runtime.Composer r34, int r35) {
        /*
            Method dump skipped, instruction units count: 531
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.row.BundleHeaderGutsKt.BottomRow(com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void BundleHeaderGuts(BundleHeaderGutsViewModel bundleHeaderGutsViewModel, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(326981391);
        int i2 = i | (composerStartRestartGroup.changed(bundleHeaderGutsViewModel) ? 4 : 2) | (composerStartRestartGroup.changed(modifier) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.notifications.ui.composable.row.BundleHeaderGuts (BundleHeaderGuts.kt:72)");
            }
            Modifier modifierM126paddingVpY3zN4$default = PaddingKt.m126paddingVpY3zN4$default(modifier, Dp.m739constructorimpl(16), 0.0f, 2, null);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM126paddingVpY3zN4$default);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyColumnMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
            int i3 = i2 & 14;
            TopRow(bundleHeaderGutsViewModel, null, composerStartRestartGroup, i3);
            ContentRow(bundleHeaderGutsViewModel, null, composerStartRestartGroup, i3);
            BottomRow(bundleHeaderGutsViewModel, null, composerStartRestartGroup, i3);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BundleHeaderGutsKt$$ExternalSyntheticLambda0 bundleHeaderGutsKt$$ExternalSyntheticLambda0 = new BundleHeaderGutsKt$$ExternalSyntheticLambda0();
            bundleHeaderGutsKt$$ExternalSyntheticLambda0.f$0 = bundleHeaderGutsViewModel;
            bundleHeaderGutsKt$$ExternalSyntheticLambda0.f$1 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bundleHeaderGutsKt$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ContentRow(com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel r26, androidx.compose.ui.Modifier r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instruction units count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.row.BundleHeaderGutsKt.ContentRow(com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void TopRow(BundleHeaderGutsViewModel bundleHeaderGutsViewModel, Modifier modifier, Composer composer, int i) {
        int i2;
        int i3;
        Composer composer2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(799806808);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(bundleHeaderGutsViewModel) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i4 = i2 | 48;
        if (composerStartRestartGroup.shouldExecute((i4 & 19) != 18, i4 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.notifications.ui.composable.row.TopRow (BundleHeaderGuts.kt:81)");
            }
            Alignment.Companion.getClass();
            float f = 16;
            Modifier modifierM126paddingVpY3zN4$default = PaddingKt.m126paddingVpY3zN4$default(companion, 0.0f, Dp.m739constructorimpl(f), 1, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.CenterVertically, composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM126paddingVpY3zN4$default);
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
            NotificationRowPrimitivesKt.BundleIcon(Integer.valueOf(bundleHeaderGutsViewModel.bundleIcon), true, PaddingKt.m128paddingqDBjuR0$default(companion, 0.0f, 0.0f, Dp.m739constructorimpl(f), 0.0f, 11, null), composerStartRestartGroup, 432);
            i3 = 2;
            modifier2 = companion;
            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composerStartRestartGroup, bundleHeaderGutsViewModel.titleText), RowScope.weight$default(RowScopeInstance.INSTANCE, companion, 1.0f, false, 2, null), MaterialTheme.getColorScheme(composerStartRestartGroup).primary, 0L, null, 0L, null, 0L, 2, false, 1, 0, MaterialTheme.getTypography(composerStartRestartGroup).titleMediumEmphasized, composerStartRestartGroup, 0, 24960, 110584);
            ImageVector imageVectorBuild = SettingsKt._settings;
            if (imageVectorBuild == null) {
                ImageVector.Builder builder = new ImageVector.Builder("Filled.Settings", Dp.m739constructorimpl(24.0f), Dp.m739constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, false, 96);
                EmptyList emptyList = VectorKt.EmptyPath;
                SolidColor solidColor = new SolidColor(Color.Black);
                PathBuilder pathBuilder = new PathBuilder();
                pathBuilder.moveTo(19.14f, 12.94f);
                pathBuilder.curveToRelative(0.04f, -0.3f, 0.06f, -0.61f, 0.06f, -0.94f);
                pathBuilder.curveToRelative(0.0f, -0.32f, -0.02f, -0.64f, -0.07f, -0.94f);
                pathBuilder.lineToRelative(2.03f, -1.58f);
                pathBuilder.curveToRelative(0.18f, -0.14f, 0.23f, -0.41f, 0.12f, -0.61f);
                pathBuilder.lineToRelative(-1.92f, -3.32f);
                pathBuilder.curveToRelative(-0.12f, -0.22f, -0.37f, -0.29f, -0.59f, -0.22f);
                pathBuilder.lineToRelative(-2.39f, 0.96f);
                pathBuilder.curveToRelative(-0.5f, -0.38f, -1.03f, -0.7f, -1.62f, -0.94f);
                pathBuilder.lineTo(14.4f, 2.81f);
                pathBuilder.curveToRelative(-0.04f, -0.24f, -0.24f, -0.41f, -0.48f, -0.41f);
                pathBuilder.horizontalLineToRelative(-3.84f);
                pathBuilder.curveToRelative(-0.24f, 0.0f, -0.43f, 0.17f, -0.47f, 0.41f);
                pathBuilder.lineTo(9.25f, 5.35f);
                pathBuilder.curveTo(8.66f, 5.59f, 8.12f, 5.92f, 7.63f, 6.29f);
                pathBuilder.lineTo(5.24f, 5.33f);
                pathBuilder.curveToRelative(-0.22f, -0.08f, -0.47f, 0.0f, -0.59f, 0.22f);
                pathBuilder.lineTo(2.74f, 8.87f);
                pathBuilder.curveTo(2.62f, 9.08f, 2.66f, 9.34f, 2.86f, 9.48f);
                pathBuilder.lineToRelative(2.03f, 1.58f);
                pathBuilder.curveTo(4.84f, 11.36f, 4.8f, 11.69f, 4.8f, 12.0f);
                pathBuilder.reflectiveCurveToRelative(0.02f, 0.64f, 0.07f, 0.94f);
                pathBuilder.lineToRelative(-2.03f, 1.58f);
                pathBuilder.curveToRelative(-0.18f, 0.14f, -0.23f, 0.41f, -0.12f, 0.61f);
                pathBuilder.lineToRelative(1.92f, 3.32f);
                pathBuilder.curveToRelative(0.12f, 0.22f, 0.37f, 0.29f, 0.59f, 0.22f);
                pathBuilder.lineToRelative(2.39f, -0.96f);
                pathBuilder.curveToRelative(0.5f, 0.38f, 1.03f, 0.7f, 1.62f, 0.94f);
                pathBuilder.lineToRelative(0.36f, 2.54f);
                pathBuilder.curveToRelative(0.05f, 0.24f, 0.24f, 0.41f, 0.48f, 0.41f);
                pathBuilder.horizontalLineToRelative(3.84f);
                pathBuilder.curveToRelative(0.24f, 0.0f, 0.44f, -0.17f, 0.47f, -0.41f);
                pathBuilder.lineToRelative(0.36f, -2.54f);
                pathBuilder.curveToRelative(0.59f, -0.24f, 1.13f, -0.56f, 1.62f, -0.94f);
                pathBuilder.lineToRelative(2.39f, 0.96f);
                pathBuilder.curveToRelative(0.22f, 0.08f, 0.47f, 0.0f, 0.59f, -0.22f);
                pathBuilder.lineToRelative(1.92f, -3.32f);
                pathBuilder.curveToRelative(0.12f, -0.22f, 0.07f, -0.47f, -0.12f, -0.61f);
                pathBuilder.lineTo(19.14f, 12.94f);
                pathBuilder.close();
                pathBuilder.moveTo(12.0f, 15.6f);
                pathBuilder.curveToRelative(-1.98f, 0.0f, -3.6f, -1.62f, -3.6f, -3.6f);
                pathBuilder.reflectiveCurveToRelative(1.62f, -3.6f, 3.6f, -3.6f);
                pathBuilder.reflectiveCurveToRelative(3.6f, 1.62f, 3.6f, 3.6f);
                pathBuilder.reflectiveCurveTo(13.98f, 15.6f, 12.0f, 15.6f);
                pathBuilder.close();
                builder.m514addPathoIyEayM(pathBuilder._nodes, 0, "", solidColor, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                imageVectorBuild = builder.build();
                SettingsKt._settings = imageVectorBuild;
            }
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.accessibility_long_click_tile);
            Modifier modifierM40clickableO2vRcR0$default = ClickableKt.m40clickableO2vRcR0$default(SizeKt.m139size3ABfNKs(modifier2, Dp.m739constructorimpl(24)), null, null, false, null, null, bundleHeaderGutsViewModel.onSettingsClicked, 28);
            long j = MaterialTheme.getColorScheme(composerStartRestartGroup).primary;
            BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(new android.graphics.BlendModeColorFilter(ColorKt.m445toArgb8_81llA(j), AndroidBlendMode_androidKt.m406toAndroidBlendModes9anfk8(5)));
            blendModeColorFilter.color = j;
            blendModeColorFilter.blendMode = 5;
            VarHandle.storeStoreFence();
            ContentScale.Companion.getClass();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.Image (Image.kt:202)");
            }
            ImageKt.Image(VectorPainterKt.rememberVectorPainter(imageVectorBuild, composerStartRestartGroup), strStringResource, modifierM40clickableO2vRcR0$default, Alignment.Companion.Center, ContentScale.Companion.Fit, 1.0f, blendModeColorFilter, composerStartRestartGroup, 8, 0);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i3 = 2;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BundleHeaderGutsKt$$ExternalSyntheticLambda3 bundleHeaderGutsKt$$ExternalSyntheticLambda3 = new BundleHeaderGutsKt$$ExternalSyntheticLambda3(i3);
            bundleHeaderGutsKt$$ExternalSyntheticLambda3.f$0 = bundleHeaderGutsViewModel;
            bundleHeaderGutsKt$$ExternalSyntheticLambda3.f$1 = modifier2;
            bundleHeaderGutsKt$$ExternalSyntheticLambda3.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bundleHeaderGutsKt$$ExternalSyntheticLambda3);
        }
    }

    public static final ComposeView createBundleHeaderGutsComposeView(Context context) {
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        RepeatWhenAttachedKt.repeatWhenAttached$default(composeView, null, new BundleHeaderGutsKt$createBundleHeaderGutsComposeView$1$1(composeView, null), 3);
        return composeView;
    }
}
