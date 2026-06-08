package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.systemui.keyboard.shortcut.ui.model.IconSource;
import java.lang.invoke.VarHandle;
import kotlin.ULong;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SurfacesKt {
    /* JADX INFO: renamed from: ClickableShortcutSurface-9FW6N_Y, reason: not valid java name */
    public static final void m2304ClickableShortcutSurface9FW6N_Y(Function0 function0, Modifier modifier, boolean z, Shape shape, long j, BorderStroke borderStroke, InteractionsConfig interactionsConfig, Function2 function2, Composer composer, int i, int i2) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        long jM257contentColorForek8zF_U = ColorSchemeKt.m257contentColorForek8zF_U(j, composer);
        float fM739constructorimpl = Dp.m739constructorimpl(0);
        float fM739constructorimpl2 = Dp.m739constructorimpl(0);
        BorderStroke borderStroke2 = (i2 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? null : borderStroke;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ClickableShortcutSurface (Surfaces.kt:162)");
        }
        composer.startReplaceGroup(1834662978);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = SurfaceKt.LocalAbsoluteTonalElevation;
        float fM739constructorimpl3 = Dp.m739constructorimpl(((Dp) composer.consume(dynamicProvidableCompositionLocal)).value + fM739constructorimpl);
        ProvidedValue[] providedValueArr = {ContentColorKt.LocalContentColor.provides(Color.m434boximpl(jM257contentColorForek8zF_U)), dynamicProvidableCompositionLocal.provides(Dp.m738boximpl(fM739constructorimpl3))};
        SurfacesKt$$ExternalSyntheticLambda6 surfacesKt$$ExternalSyntheticLambda6 = new SurfacesKt$$ExternalSyntheticLambda6();
        surfacesKt$$ExternalSyntheticLambda6.f$0 = modifier;
        surfacesKt$$ExternalSyntheticLambda6.f$1 = shape;
        surfacesKt$$ExternalSyntheticLambda6.f$2 = j;
        surfacesKt$$ExternalSyntheticLambda6.f$3 = fM739constructorimpl3;
        surfacesKt$$ExternalSyntheticLambda6.f$4 = borderStroke2;
        surfacesKt$$ExternalSyntheticLambda6.f$5 = (MutableInteractionSource) objRememberedValue;
        surfacesKt$$ExternalSyntheticLambda6.f$6 = interactionsConfig;
        surfacesKt$$ExternalSyntheticLambda6.f$7 = z;
        surfacesKt$$ExternalSyntheticLambda6.f$8 = function0;
        surfacesKt$$ExternalSyntheticLambda6.f$9 = fM739constructorimpl2;
        surfacesKt$$ExternalSyntheticLambda6.f$10 = function2;
        VarHandle.storeStoreFence();
        CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.rememberComposableLambda(-117290311, true, surfacesKt$$ExternalSyntheticLambda6, composer, 54), composer, 56);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    public static final void ProvideShortcutHelperIndication(InteractionsConfig interactionsConfig, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(490602238);
        int i2 = i | (composerStartRestartGroup.changed(interactionsConfig) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ProvideShortcutHelperIndication (Surfaces.kt:446)");
            }
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = IndicationKt.LocalIndication;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.rememberShortcutHelperIndication (Surfaces.kt:454)");
            }
            boolean zChanged = composerStartRestartGroup.changed(interactionsConfig);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ShortcutHelperIndication(interactionsConfig);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ShortcutHelperIndication shortcutHelperIndication = (ShortcutHelperIndication) objRememberedValue;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            CompositionLocalKt.CompositionLocalProvider(dynamicProvidableCompositionLocal.provides(shortcutHelperIndication), function2, composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SurfacesKt$$ExternalSyntheticLambda1 surfacesKt$$ExternalSyntheticLambda1 = new SurfacesKt$$ExternalSyntheticLambda1();
            surfacesKt$$ExternalSyntheticLambda1.f$0 = interactionsConfig;
            surfacesKt$$ExternalSyntheticLambda1.f$1 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(surfacesKt$$ExternalSyntheticLambda1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0114  */
    /* JADX INFO: renamed from: ShortcutHelperButton-01TuoB8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m2305ShortcutHelperButton01TuoB8(kotlin.jvm.functions.Function0 r39, long r40, long r42, androidx.compose.ui.Modifier r44, androidx.compose.ui.graphics.Shape r45, com.android.systemui.keyboard.shortcut.ui.model.IconSource r46, java.lang.String r47, float r48, float r49, boolean r50, androidx.compose.foundation.BorderStroke r51, java.lang.String r52, androidx.compose.runtime.Composer r53, int r54, int r55) {
        /*
            Method dump skipped, instruction units count: 777
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.SurfacesKt.m2305ShortcutHelperButton01TuoB8(kotlin.jvm.functions.Function0, long, long, androidx.compose.ui.Modifier, androidx.compose.ui.graphics.Shape, com.android.systemui.keyboard.shortcut.ui.model.IconSource, java.lang.String, float, float, boolean, androidx.compose.foundation.BorderStroke, java.lang.String, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: renamed from: ShortcutHelperButtonContent-3IgeMak, reason: not valid java name */
    public static final void m2306ShortcutHelperButtonContent3IgeMak(IconSource iconSource, long j, String str, String str2, Composer composer, int i) {
        long j2 = j;
        String str3 = str;
        Composer composerStartRestartGroup = composer.startRestartGroup(-408906921);
        int i2 = i | (composerStartRestartGroup.changedInstance(iconSource) ? 4 : 2) | (composerStartRestartGroup.changed(j2) ? 32 : 16) | (composerStartRestartGroup.changed(str3) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changed(str2) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR);
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperButtonContent (Surfaces.kt:272)");
            }
            ImageVector imageVector = iconSource.imageVector;
            BiasAlignment biasAlignment = Alignment.Companion.Center;
            if (imageVector != null) {
                composerStartRestartGroup.startReplaceGroup(-1218624043);
                ImageVector imageVector2 = iconSource.imageVector;
                Modifier modifierM139size3ABfNKs = SizeKt.m139size3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(20));
                Alignment.Companion.getClass();
                IconKt.m270Iconww6aTOc(imageVector2, str2, SizeKt.wrapContentSize$default(modifierM139size3ABfNKs, biasAlignment, false, 2, null), j2, composerStartRestartGroup, ((i2 >> 6) & 112) | 384 | ((i2 << 6) & 7168), 0);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1229886901);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (iconSource.imageVector == null || str3 == null) {
                composerStartRestartGroup.startReplaceGroup(-1229886901);
            } else {
                composerStartRestartGroup.startReplaceGroup(-2117510914);
                SpacerKt.Spacer(SizeKt.m144width3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(8)), composerStartRestartGroup, 6);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (str3 != null) {
                composerStartRestartGroup.startReplaceGroup(-1218258832);
                long sp = TextUnitKt.getSp(14);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
                }
                Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                TextStyle textStyle = typography.labelLarge;
                Modifier.Companion companion = Modifier.Companion;
                Alignment.Companion.getClass();
                j2 = j;
                TextKt.m310TextNvy7gAk(str, SizeKt.wrapContentSize$default(companion, biasAlignment, false, 2, null), j2, sp, null, 0L, null, 0L, 2, false, 0, 0, textStyle, composerStartRestartGroup, (14 & (i2 >> 6)) | 24624 | ((i2 << 3) & 896), 384, 126952);
                str3 = str;
                composerStartRestartGroup = composerStartRestartGroup;
            } else {
                j2 = j;
                composerStartRestartGroup.startReplaceGroup(-1229886901);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SurfacesKt$$ExternalSyntheticLambda5 surfacesKt$$ExternalSyntheticLambda5 = new SurfacesKt$$ExternalSyntheticLambda5();
            surfacesKt$$ExternalSyntheticLambda5.f$0 = iconSource;
            surfacesKt$$ExternalSyntheticLambda5.f$1 = j2;
            surfacesKt$$ExternalSyntheticLambda5.f$2 = str3;
            surfacesKt$$ExternalSyntheticLambda5.f$3 = str2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(surfacesKt$$ExternalSyntheticLambda5);
        }
    }

    /* JADX INFO: renamed from: surface-XO-JAsU, reason: not valid java name */
    public static final Modifier m2307surfaceXOJAsU(Modifier modifier, Shape shape, long j, BorderStroke borderStroke, float f) {
        Modifier modifierThen = f > 0.0f ? modifier.then(GraphicsLayerModifierKt.m448graphicsLayer_6ThJ44$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f, shape, false, 518111)) : modifier;
        if (borderStroke != null) {
            Modifier.Companion companion = Modifier.Companion;
            borderStroke.getClass();
            modifierThen = modifierThen.then(BorderKt.m35borderziNgDLE(companion, borderStroke.width, borderStroke.brush, shape));
        }
        return BackgroundKt.m32backgroundbw27NRU(modifierThen, j, shape);
    }

    /* JADX INFO: renamed from: surfaceColorAtElevation-CLU3JFs, reason: not valid java name */
    public static final long m2308surfaceColorAtElevationCLU3JFs(long j, float f, Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.surfaceColorAtElevation (Surfaces.kt:300)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
        }
        ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.applyTonalElevation (Surfaces.kt:305)");
        }
        boolean zBooleanValue = ((Boolean) composer.consume(ColorSchemeKt.LocalTonalElevationEnabled)).booleanValue();
        long j2 = colorScheme.surface;
        int i = Color.$r8$clinit;
        if (ULong.m2651equalsimpl0(j, j2) && zBooleanValue) {
            j = ColorSchemeKt.m259surfaceColorAtElevation3ABfNKs(colorScheme, f);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return j;
    }
}
