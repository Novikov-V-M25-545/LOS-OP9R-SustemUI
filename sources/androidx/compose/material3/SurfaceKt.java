package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.ULong;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SurfaceKt {
    public static final DynamicProvidableCompositionLocal LocalAbsoluteTonalElevation = CompositionLocalKt.compositionLocalOf$default(new SurfaceKt$$ExternalSyntheticLambda0());

    /* JADX INFO: renamed from: Surface-T9BRK9s, reason: not valid java name */
    public static final void m300SurfaceT9BRK9s(Modifier modifier, Shape shape, long j, long j2, float f, float f2, Function2 function2, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            modifier = Modifier.Companion;
        }
        if ((i2 & 2) != 0) {
            shape = RectangleShapeKt.RectangleShape;
        }
        if ((i2 & 8) != 0) {
            j2 = ColorSchemeKt.m257contentColorForek8zF_U(j, composer);
        }
        if ((i2 & 16) != 0) {
            f = Dp.m739constructorimpl(0);
        }
        if ((i2 & 32) != 0) {
            f2 = Dp.m739constructorimpl(0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.Surface (Surface.kt:104)");
        }
        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = LocalAbsoluteTonalElevation;
        float fM739constructorimpl = Dp.m739constructorimpl(((Dp) composer.consume(dynamicProvidableCompositionLocal)).value + f);
        ProvidedValue[] providedValueArr = {ContentColorKt.LocalContentColor.provides(Color.m434boximpl(j2)), dynamicProvidableCompositionLocal.provides(Dp.m738boximpl(fM739constructorimpl))};
        SurfaceKt$Surface$1 surfaceKt$Surface$1 = new SurfaceKt$Surface$1();
        surfaceKt$Surface$1.$modifier = modifier;
        surfaceKt$Surface$1.$shape = shape;
        surfaceKt$Surface$1.$color = j;
        surfaceKt$Surface$1.$absoluteElevation = fM739constructorimpl;
        surfaceKt$Surface$1.$border = null;
        surfaceKt$Surface$1.$shadowElevation = f2;
        surfaceKt$Surface$1.$content = function2;
        VarHandle.storeStoreFence();
        CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.rememberComposableLambda(421772006, true, surfaceKt$Surface$1, composer, 54), composer, 56);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: renamed from: Surface-o_FOJdg, reason: not valid java name */
    public static final void m301Surfaceo_FOJdg(Function0 function0, Modifier modifier, boolean z, Shape shape, long j, long j2, float f, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, ComposableLambda composableLambda, Composer composer, int i, int i2) {
        if ((i2 & 2) != 0) {
            modifier = Modifier.Companion;
        }
        boolean z2 = (i2 & 4) != 0 ? true : z;
        long jM257contentColorForek8zF_U = (i2 & 32) != 0 ? ColorSchemeKt.m257contentColorForek8zF_U(j, composer) : j2;
        float fM739constructorimpl = Dp.m739constructorimpl(0);
        float fM739constructorimpl2 = (i2 & 128) != 0 ? Dp.m739constructorimpl(0) : f;
        BorderStroke borderStroke2 = (i2 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? null : borderStroke;
        MutableInteractionSource mutableInteractionSource2 = (i2 & 512) == 0 ? mutableInteractionSource : null;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.Surface (Surface.kt:207)");
        }
        if (mutableInteractionSource2 == null) {
            composer.startReplaceGroup(-1701037204);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(objRememberedValue);
            }
            mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
        } else {
            composer.startReplaceGroup(2023337163);
        }
        composer.endReplaceGroup();
        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = LocalAbsoluteTonalElevation;
        float fM739constructorimpl3 = Dp.m739constructorimpl(((Dp) composer.consume(dynamicProvidableCompositionLocal)).value + fM739constructorimpl);
        ProvidedValue[] providedValueArr = {ContentColorKt.LocalContentColor.provides(Color.m434boximpl(jM257contentColorForek8zF_U)), dynamicProvidableCompositionLocal.provides(Dp.m738boximpl(fM739constructorimpl3))};
        SurfaceKt$Surface$2 surfaceKt$Surface$2 = new SurfaceKt$Surface$2();
        surfaceKt$Surface$2.$modifier = modifier;
        surfaceKt$Surface$2.$shape = shape;
        surfaceKt$Surface$2.$color = j;
        surfaceKt$Surface$2.$absoluteElevation = fM739constructorimpl3;
        surfaceKt$Surface$2.$border = borderStroke2;
        surfaceKt$Surface$2.$interactionSource = mutableInteractionSource2;
        surfaceKt$Surface$2.$enabled = z2;
        surfaceKt$Surface$2.$onClick = function0;
        surfaceKt$Surface$2.$shadowElevation = fM739constructorimpl2;
        surfaceKt$Surface$2.$content = composableLambda;
        VarHandle.storeStoreFence();
        CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.rememberComposableLambda(849208527, true, surfaceKt$Surface$2, composer, 54), composer, 56);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: renamed from: access$surface-XO-JAsU, reason: not valid java name */
    public static final Modifier m302access$surfaceXOJAsU(Modifier modifier, Shape shape, long j, BorderStroke borderStroke, float f) {
        Shape shape2;
        Modifier modifierM446graphicsLayerAp8cVGQ$default;
        if (f > 0.0f) {
            shape2 = shape;
            modifierM446graphicsLayerAp8cVGQ$default = GraphicsLayerModifierKt.m446graphicsLayerAp8cVGQ$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, f, shape2, 124895);
        } else {
            shape2 = shape;
            modifierM446graphicsLayerAp8cVGQ$default = Modifier.Companion;
        }
        Modifier modifierThen = modifier.then(modifierM446graphicsLayerAp8cVGQ$default);
        Modifier modifierM35borderziNgDLE = Modifier.Companion;
        if (borderStroke != null) {
            modifierM35borderziNgDLE = BorderKt.m35borderziNgDLE(modifierM35borderziNgDLE, borderStroke.width, borderStroke.brush, shape2);
        }
        return ClipKt.clip(BackgroundKt.m32backgroundbw27NRU(modifierThen.then(modifierM35borderziNgDLE), j, shape2), shape2);
    }

    /* JADX INFO: renamed from: access$surfaceColorAtElevation-CLU3JFs, reason: not valid java name */
    public static final long m303access$surfaceColorAtElevationCLU3JFs(long j, float f, Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.surfaceColorAtElevation (Surface.kt:478)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
        }
        ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.applyTonalElevation (ColorScheme.kt:1552)");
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
