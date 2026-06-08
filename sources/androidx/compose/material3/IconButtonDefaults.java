package androidx.compose.material3;

import androidx.compose.material3.tokens.LargeIconButtonTokens;
import androidx.compose.material3.tokens.MediumIconButtonTokens;
import androidx.compose.material3.tokens.SmallIconButtonTokens;
import androidx.compose.material3.tokens.StandardIconButtonTokens;
import androidx.compose.material3.tokens.XLargeIconButtonTokens;
import androidx.compose.material3.tokens.XSmallIconButtonTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IconButtonDefaults {
    public static final IconButtonDefaults INSTANCE = null;

    static {
        int i = XSmallIconButtonTokens.$r8$clinit;
        float f = SmallIconButtonTokens.ContainerHeight;
        int i2 = MediumIconButtonTokens.$r8$clinit;
        int i3 = LargeIconButtonTokens.$r8$clinit;
        int i4 = XLargeIconButtonTokens.$r8$clinit;
    }

    /* JADX INFO: renamed from: defaultIconButtonColors-4WTKRHQ$material3, reason: not valid java name */
    public static IconButtonColors m265defaultIconButtonColors4WTKRHQ$material3(ColorScheme colorScheme, long j) {
        IconButtonColors iconButtonColors = colorScheme.defaultIconButtonColorsCached;
        if (iconButtonColors != null) {
            return iconButtonColors;
        }
        long j2 = Color.Transparent;
        IconButtonColors iconButtonColors2 = new IconButtonColors(j2, j, j2, ColorKt.Color(Color.m441getRedimpl(j), Color.m440getGreenimpl(j), Color.m438getBlueimpl(j), StandardIconButtonTokens.DisabledOpacity, Color.m439getColorSpaceimpl(j)));
        colorScheme.defaultIconButtonColorsCached = iconButtonColors2;
        return iconButtonColors2;
    }

    public static Shape getStandardShape(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.IconButtonDefaults.<get-standardShape> (IconButtonDefaults.kt:855)");
        }
        Shape value = ShapesKt.getValue(SmallIconButtonTokens.ContainerShapeRound, composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public static IconButtonColors iconButtonColors(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.IconButtonDefaults.iconButtonColors (IconButtonDefaults.kt:48)");
        }
        long j = ((Color) composer.consume(ContentColorKt.LocalContentColor)).value;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
        }
        ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        IconButtonColors iconButtonColorsM265defaultIconButtonColors4WTKRHQ$material3 = m265defaultIconButtonColors4WTKRHQ$material3(colorScheme, j);
        if (!ULong.m2651equalsimpl0(iconButtonColorsM265defaultIconButtonColors4WTKRHQ$material3.contentColor, j)) {
            iconButtonColorsM265defaultIconButtonColors4WTKRHQ$material3 = iconButtonColorsM265defaultIconButtonColors4WTKRHQ$material3.m264copyjRlVdoo(iconButtonColorsM265defaultIconButtonColors4WTKRHQ$material3.containerColor, j, iconButtonColorsM265defaultIconButtonColors4WTKRHQ$material3.disabledContainerColor, ColorKt.Color(Color.m441getRedimpl(j), Color.m440getGreenimpl(j), Color.m438getBlueimpl(j), StandardIconButtonTokens.DisabledOpacity, Color.m439getColorSpaceimpl(j)));
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconButtonColorsM265defaultIconButtonColors4WTKRHQ$material3;
    }

    /* JADX INFO: renamed from: iconButtonColors-ro_MJ88, reason: not valid java name */
    public static IconButtonColors m266iconButtonColorsro_MJ88(long j, long j2, Composer composer, int i) {
        if ((i & 1) != 0) {
            j = Color.Unspecified;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = ((Color) composer.consume(ContentColorKt.LocalContentColor)).value;
        }
        long j4 = j2;
        long j5 = Color.Unspecified;
        long jColor = ColorKt.Color(Color.m441getRedimpl(j4), Color.m440getGreenimpl(j4), Color.m438getBlueimpl(j4), StandardIconButtonTokens.DisabledOpacity, Color.m439getColorSpaceimpl(j4));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.IconButtonDefaults.iconButtonColors (IconButtonDefaults.kt:84)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
        }
        ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        IconButtonColors iconButtonColorsM264copyjRlVdoo = m265defaultIconButtonColors4WTKRHQ$material3(colorScheme, ((Color) composer.consume(ContentColorKt.LocalContentColor)).value).m264copyjRlVdoo(j3, j4, j5, jColor);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconButtonColorsM264copyjRlVdoo;
    }

    /* JADX INFO: renamed from: smallContainerSize-N-wlBFI$default, reason: not valid java name */
    public static long m267smallContainerSizeNwlBFI$default() {
        float f = SmallIconButtonTokens.DefaultLeadingSpace;
        return DpKt.m742DpSizeYgX7TsA(Dp.m739constructorimpl(SmallIconButtonTokens.IconSize + Dp.m739constructorimpl(f + f)), SmallIconButtonTokens.ContainerHeight);
    }
}
