package androidx.compose.material3;

import androidx.compose.material3.tokens.ColorLightTokens;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.viewcapture.data.ViewNode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ULong;
import kotlin.jvm.functions.Function0;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ColorSchemeKt {
    public static final StaticProvidableCompositionLocal LocalColorScheme;
    public static final StaticProvidableCompositionLocal LocalTonalElevationEnabled;

    static {
        final int i = 0;
        LocalColorScheme = new StaticProvidableCompositionLocal(new Function0() { // from class: androidx.compose.material3.ColorSchemeKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return ColorSchemeKt.m258lightColorScheme_VG5OTI$default(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 65535);
                    default:
                        StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
                        return Boolean.TRUE;
                }
            }
        });
        final int i2 = 1;
        LocalTonalElevationEnabled = new StaticProvidableCompositionLocal(new Function0() { // from class: androidx.compose.material3.ColorSchemeKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return ColorSchemeKt.m258lightColorScheme_VG5OTI$default(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 65535);
                    default:
                        StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
                        return Boolean.TRUE;
                }
            }
        });
    }

    /* JADX INFO: renamed from: contentColorFor-4WTKRHQ, reason: not valid java name */
    public static final long m256contentColorFor4WTKRHQ(ColorScheme colorScheme, long j) {
        long j2 = colorScheme.primary;
        long j3 = colorScheme.onTertiaryFixed;
        long j4 = colorScheme.onSecondaryFixed;
        long j5 = colorScheme.onPrimaryFixed;
        long j6 = colorScheme.onSurface;
        int i = Color.$r8$clinit;
        if (ULong.m2651equalsimpl0(j, j2)) {
            return colorScheme.onPrimary;
        }
        if (ULong.m2651equalsimpl0(j, colorScheme.secondary)) {
            return colorScheme.onSecondary;
        }
        if (ULong.m2651equalsimpl0(j, colorScheme.tertiary)) {
            return colorScheme.onTertiary;
        }
        if (ULong.m2651equalsimpl0(j, colorScheme.background)) {
            return colorScheme.onBackground;
        }
        if (ULong.m2651equalsimpl0(j, colorScheme.error)) {
            return colorScheme.onError;
        }
        if (ULong.m2651equalsimpl0(j, colorScheme.primaryContainer)) {
            return colorScheme.onPrimaryContainer;
        }
        if (ULong.m2651equalsimpl0(j, colorScheme.secondaryContainer)) {
            return colorScheme.onSecondaryContainer;
        }
        if (ULong.m2651equalsimpl0(j, colorScheme.tertiaryContainer)) {
            return colorScheme.onTertiaryContainer;
        }
        if (ULong.m2651equalsimpl0(j, colorScheme.errorContainer)) {
            return colorScheme.onErrorContainer;
        }
        if (ULong.m2651equalsimpl0(j, colorScheme.inverseSurface)) {
            return colorScheme.inverseOnSurface;
        }
        if (ULong.m2651equalsimpl0(j, colorScheme.surface)) {
            return j6;
        }
        if (ULong.m2651equalsimpl0(j, colorScheme.surfaceVariant)) {
            return colorScheme.onSurfaceVariant;
        }
        if (ULong.m2651equalsimpl0(j, colorScheme.surfaceBright) || ULong.m2651equalsimpl0(j, colorScheme.surfaceContainer) || ULong.m2651equalsimpl0(j, colorScheme.surfaceContainerHigh) || ULong.m2651equalsimpl0(j, colorScheme.surfaceContainerHighest) || ULong.m2651equalsimpl0(j, colorScheme.surfaceContainerLow) || ULong.m2651equalsimpl0(j, colorScheme.surfaceContainerLowest) || ULong.m2651equalsimpl0(j, colorScheme.surfaceDim)) {
            return j6;
        }
        if (ULong.m2651equalsimpl0(j, colorScheme.primaryFixed) || ULong.m2651equalsimpl0(j, colorScheme.primaryFixedDim)) {
            return j5;
        }
        if (ULong.m2651equalsimpl0(j, colorScheme.secondaryFixed) || ULong.m2651equalsimpl0(j, colorScheme.secondaryFixedDim)) {
            return j4;
        }
        if (ULong.m2651equalsimpl0(j, colorScheme.tertiaryFixed) || ULong.m2651equalsimpl0(j, colorScheme.tertiaryFixedDim)) {
            return j3;
        }
        int i2 = Color.$r8$clinit;
        return Color.Unspecified;
    }

    /* JADX INFO: renamed from: contentColorFor-ek8zF_U, reason: not valid java name */
    public static final long m257contentColorForek8zF_U(long j, Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.contentColorFor (ColorScheme.kt:1122)");
        }
        composer.startReplaceGroup(89374938);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
        }
        ColorScheme colorScheme = (ColorScheme) composer.consume(LocalColorScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        long jM256contentColorFor4WTKRHQ = m256contentColorFor4WTKRHQ(colorScheme, j);
        if (jM256contentColorFor4WTKRHQ == 16) {
            jM256contentColorFor4WTKRHQ = ((Color) composer.consume(ContentColorKt.LocalContentColor)).value;
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jM256contentColorFor4WTKRHQ;
    }

    public static final long fromToken(ColorScheme colorScheme, ColorSchemeKeyTokens colorSchemeKeyTokens) {
        switch (colorSchemeKeyTokens.ordinal()) {
            case 0:
                return colorScheme.background;
            case 1:
                return colorScheme.error;
            case 2:
                return colorScheme.errorContainer;
            case 3:
                return colorScheme.inverseOnSurface;
            case 4:
                return colorScheme.inversePrimary;
            case 5:
                return colorScheme.inverseSurface;
            case 6:
                return colorScheme.onBackground;
            case 7:
                return colorScheme.onError;
            case 8:
                return colorScheme.onErrorContainer;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return colorScheme.onPrimary;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return colorScheme.onPrimaryContainer;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return colorScheme.onPrimaryFixed;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return colorScheme.onPrimaryFixedVariant;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return colorScheme.onSecondary;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return colorScheme.onSecondaryContainer;
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return colorScheme.onSecondaryFixed;
            case 16:
                return colorScheme.onSecondaryFixedVariant;
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return colorScheme.onSurface;
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return colorScheme.onSurfaceVariant;
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return colorScheme.onTertiary;
            case 20:
                return colorScheme.onTertiaryContainer;
            case 21:
                return colorScheme.onTertiaryFixed;
            case 22:
                return colorScheme.onTertiaryFixedVariant;
            case 23:
                return colorScheme.outline;
            case 24:
                return colorScheme.outlineVariant;
            case 25:
                return colorScheme.primary;
            case 26:
                return colorScheme.primaryContainer;
            case 27:
                return colorScheme.primaryFixed;
            case 28:
                return colorScheme.primaryFixedDim;
            case 29:
                return colorScheme.scrim;
            case 30:
                return colorScheme.secondary;
            case 31:
                return colorScheme.secondaryContainer;
            case LineageHardwareManager.FEATURE_KEY_DISABLE /* 32 */:
                return colorScheme.secondaryFixed;
            case 33:
                return colorScheme.secondaryFixedDim;
            case 34:
                return colorScheme.surface;
            case 35:
                return colorScheme.surfaceBright;
            case 36:
                return colorScheme.surfaceContainer;
            case 37:
                return colorScheme.surfaceContainerHigh;
            case 38:
                return colorScheme.surfaceContainerHighest;
            case 39:
                return colorScheme.surfaceContainerLow;
            case 40:
                return colorScheme.surfaceContainerLowest;
            case 41:
                return colorScheme.surfaceDim;
            case 42:
                return colorScheme.surfaceTint;
            case 43:
                return colorScheme.surfaceVariant;
            case 44:
                return colorScheme.tertiary;
            case 45:
                return colorScheme.tertiaryContainer;
            case 46:
                return colorScheme.tertiaryFixed;
            case 47:
                return colorScheme.tertiaryFixedDim;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final long getValue(ColorSchemeKeyTokens colorSchemeKeyTokens, Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.<get-value> (ColorScheme.kt:1537)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
        }
        ColorScheme colorScheme = (ColorScheme) composer.consume(LocalColorScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        long jFromToken = fromToken(colorScheme, colorSchemeKeyTokens);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jFromToken;
    }

    /* JADX INFO: renamed from: lightColorScheme-_VG5OTI$default, reason: not valid java name */
    public static ColorScheme m258lightColorScheme_VG5OTI$default(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, int i, int i2) {
        long j44 = (i & 1) != 0 ? ColorLightTokens.Primary : j;
        return new ColorScheme(j44, (i & 2) != 0 ? ColorLightTokens.OnPrimary : j2, (i & 4) != 0 ? ColorLightTokens.PrimaryContainer : j3, (i & 8) != 0 ? ColorLightTokens.OnPrimaryContainer : j4, (i & 16) != 0 ? ColorLightTokens.InversePrimary : j5, (i & 32) != 0 ? ColorLightTokens.Secondary : j6, (i & 64) != 0 ? ColorLightTokens.OnSecondary : j7, (i & 128) != 0 ? ColorLightTokens.SecondaryContainer : j8, (i & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? ColorLightTokens.OnSecondaryContainer : j9, (i & 512) != 0 ? ColorLightTokens.Tertiary : j10, (i & LineageHardwareManager.FEATURE_VIBRATOR) != 0 ? ColorLightTokens.OnTertiary : j11, (i & LineageHardwareManager.FEATURE_TOUCH_HOVERING) != 0 ? ColorLightTokens.TertiaryContainer : j12, (i & LineageHardwareManager.FEATURE_AUTO_CONTRAST) != 0 ? ColorLightTokens.OnTertiaryContainer : j13, (i & LineageHardwareManager.FEATURE_DISPLAY_MODES) != 0 ? ColorLightTokens.Background : j14, (i & LineageHardwareManager.FEATURE_READING_ENHANCEMENT) != 0 ? ColorLightTokens.OnBackground : j15, (i & 32768) != 0 ? ColorLightTokens.Surface : j16, (65536 & i) != 0 ? ColorLightTokens.OnSurface : j17, (131072 & i) != 0 ? ColorLightTokens.SurfaceVariant : j18, (262144 & i) != 0 ? ColorLightTokens.OnSurfaceVariant : j19, (524288 & i) != 0 ? j44 : j20, (1048576 & i) != 0 ? ColorLightTokens.InverseSurface : j21, (2097152 & i) != 0 ? ColorLightTokens.InverseOnSurface : j22, ColorLightTokens.Error, ColorLightTokens.OnError, ColorLightTokens.ErrorContainer, ColorLightTokens.OnErrorContainer, (67108864 & i) != 0 ? ColorLightTokens.Outline : j23, (134217728 & i) != 0 ? ColorLightTokens.OutlineVariant : j24, ColorLightTokens.Scrim, (536870912 & i) != 0 ? ColorLightTokens.SurfaceBright : j25, (i2 & 8) != 0 ? ColorLightTokens.SurfaceDim : j31, (1073741824 & i) != 0 ? ColorLightTokens.SurfaceContainer : j26, (i & ConstraintSet.Layout.UNSET_GONE_MARGIN) != 0 ? ColorLightTokens.SurfaceContainerHigh : j27, (i2 & 1) != 0 ? ColorLightTokens.SurfaceContainerHighest : j28, (i2 & 2) != 0 ? ColorLightTokens.SurfaceContainerLow : j29, (i2 & 4) != 0 ? ColorLightTokens.SurfaceContainerLowest : j30, (i2 & 16) != 0 ? ColorLightTokens.PrimaryFixed : j32, (i2 & 32) != 0 ? ColorLightTokens.PrimaryFixedDim : j33, (i2 & 64) != 0 ? ColorLightTokens.OnPrimaryFixed : j34, (i2 & 128) != 0 ? ColorLightTokens.OnPrimaryFixedVariant : j35, (i2 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? ColorLightTokens.SecondaryFixed : j36, (i2 & 512) != 0 ? ColorLightTokens.SecondaryFixedDim : j37, (i2 & LineageHardwareManager.FEATURE_VIBRATOR) != 0 ? ColorLightTokens.OnSecondaryFixed : j38, (i2 & LineageHardwareManager.FEATURE_TOUCH_HOVERING) != 0 ? ColorLightTokens.OnSecondaryFixedVariant : j39, (i2 & LineageHardwareManager.FEATURE_AUTO_CONTRAST) != 0 ? ColorLightTokens.TertiaryFixed : j40, (i2 & LineageHardwareManager.FEATURE_DISPLAY_MODES) != 0 ? ColorLightTokens.TertiaryFixedDim : j41, (i2 & LineageHardwareManager.FEATURE_READING_ENHANCEMENT) != 0 ? ColorLightTokens.OnTertiaryFixed : j42, (i2 & 32768) != 0 ? ColorLightTokens.OnTertiaryFixedVariant : j43);
    }

    /* JADX INFO: renamed from: surfaceColorAtElevation-3ABfNKs, reason: not valid java name */
    public static final long m259surfaceColorAtElevation3ABfNKs(ColorScheme colorScheme, float f) {
        long j = colorScheme.surface;
        if (Dp.m740equalsimpl0(f, Dp.m739constructorimpl(0))) {
            return j;
        }
        float fLog = ((((float) Math.log(f + 1)) * 4.5f) + 2.0f) / 100.0f;
        long j2 = colorScheme.surfaceTint;
        return ColorKt.m443compositeOverOWjLjI(ColorKt.Color(Color.m441getRedimpl(j2), Color.m440getGreenimpl(j2), Color.m438getBlueimpl(j2), fLog, Color.m439getColorSpaceimpl(j2)), j);
    }
}
