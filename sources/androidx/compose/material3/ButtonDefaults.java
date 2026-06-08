package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.material3.tokens.BaselineButtonTokens;
import androidx.compose.material3.tokens.ButtonLargeTokens;
import androidx.compose.material3.tokens.ButtonMediumTokens;
import androidx.compose.material3.tokens.ButtonSmallTokens;
import androidx.compose.material3.tokens.ButtonXLargeTokens;
import androidx.compose.material3.tokens.ButtonXSmallTokens;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.FilledButtonTokens;
import androidx.compose.material3.tokens.OutlinedButtonTokens;
import androidx.compose.material3.tokens.TextButtonTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ButtonDefaults {
    public static final float ButtonVerticalPadding;
    public static final PaddingValuesImpl ContentPadding;
    public static final float ExtraLargeContainerHeight;
    public static final float IconSpacing;
    public static final float LargeContainerHeight;
    public static final float MediumContainerHeight;
    public static final float MinHeight;
    public static final float MinWidth;
    public static final float SmallEndPadding;
    public static final float SmallStartPadding;
    public static final PaddingValuesImpl TextButtonContentPadding;

    static {
        float f = BaselineButtonTokens.LeadingSpace;
        float f2 = BaselineButtonTokens.TrailingSpace;
        float f3 = 16;
        float fM739constructorimpl = Dp.m739constructorimpl(f3);
        SmallStartPadding = ButtonSmallTokens.LeadingSpace;
        SmallEndPadding = ButtonSmallTokens.TrailingSpace;
        float fM739constructorimpl2 = Dp.m739constructorimpl(8);
        ButtonVerticalPadding = fM739constructorimpl2;
        ContentPadding = new PaddingValuesImpl(f, fM739constructorimpl2, f2, fM739constructorimpl2);
        PaddingKt.m123PaddingValuesa9UjIt4(fM739constructorimpl, fM739constructorimpl2, f2, fM739constructorimpl2);
        float fM739constructorimpl3 = Dp.m739constructorimpl(12);
        TextButtonContentPadding = new PaddingValuesImpl(fM739constructorimpl3, fM739constructorimpl2, fM739constructorimpl3, fM739constructorimpl2);
        PaddingKt.m123PaddingValuesa9UjIt4(fM739constructorimpl3, fM739constructorimpl2, Dp.m739constructorimpl(f3), fM739constructorimpl2);
        MinWidth = Dp.m739constructorimpl(58);
        MinHeight = ButtonSmallTokens.ContainerHeight;
        float f4 = ButtonXSmallTokens.ContainerHeight;
        MediumContainerHeight = ButtonMediumTokens.ContainerHeight;
        LargeContainerHeight = ButtonLargeTokens.ContainerHeight;
        ExtraLargeContainerHeight = ButtonXLargeTokens.ContainerHeight;
        Dp.m739constructorimpl(18);
        IconSpacing = ButtonSmallTokens.IconLabelSpace;
        Dp.m739constructorimpl(4);
    }

    /* JADX INFO: renamed from: buttonColors-ro_MJ88, reason: not valid java name */
    public static ButtonColors m249buttonColorsro_MJ88(long j, long j2, Composer composer, int i) {
        if ((i & 1) != 0) {
            j = Color.Unspecified;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = Color.Unspecified;
        }
        long j4 = j2;
        long j5 = Color.Unspecified;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.ButtonDefaults.buttonColors (Button.kt:1208)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
        }
        ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ButtonColors buttonColorsM248copyjRlVdoo = getDefaultButtonColors$material3(colorScheme).m248copyjRlVdoo(j3, j4, j5, j5);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonColorsM248copyjRlVdoo;
    }

    /* JADX INFO: renamed from: buttonElevation-R_JCAzs, reason: not valid java name */
    public static ButtonElevation m250buttonElevationR_JCAzs() {
        float f = FilledButtonTokens.ContainerElevation;
        float f2 = FilledButtonTokens.PressedContainerElevation;
        float f3 = FilledButtonTokens.FocusedContainerElevation;
        float f4 = FilledButtonTokens.HoveredContainerElevation;
        float f5 = FilledButtonTokens.DisabledContainerElevation;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.ButtonDefaults.buttonElevation (Button.kt:1429)");
        }
        ButtonElevation buttonElevation = new ButtonElevation();
        buttonElevation.defaultElevation = f;
        buttonElevation.pressedElevation = f2;
        buttonElevation.focusedElevation = f3;
        buttonElevation.hoveredElevation = f4;
        buttonElevation.disabledElevation = f5;
        VarHandle.storeStoreFence();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonElevation;
    }

    public static ButtonColors getDefaultButtonColors$material3(ColorScheme colorScheme) {
        ButtonColors buttonColors = colorScheme.defaultButtonColorsCached;
        if (buttonColors != null) {
            return buttonColors;
        }
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, FilledButtonTokens.ContainerColor);
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, FilledButtonTokens.LabelTextColor);
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, FilledButtonTokens.DisabledContainerColor);
        long jColor = ColorKt.Color(Color.m441getRedimpl(jFromToken3), Color.m440getGreenimpl(jFromToken3), Color.m438getBlueimpl(jFromToken3), FilledButtonTokens.DisabledContainerOpacity, Color.m439getColorSpaceimpl(jFromToken3));
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, FilledButtonTokens.DisabledLabelTextColor);
        ButtonColors buttonColors2 = new ButtonColors(jFromToken, jFromToken2, jColor, ColorKt.Color(Color.m441getRedimpl(jFromToken4), Color.m440getGreenimpl(jFromToken4), Color.m438getBlueimpl(jFromToken4), FilledButtonTokens.DisabledLabelTextOpacity, Color.m439getColorSpaceimpl(jFromToken4)));
        colorScheme.defaultButtonColorsCached = buttonColors2;
        return buttonColors2;
    }

    public static ButtonColors getDefaultTextButtonColors$material3(ColorScheme colorScheme) {
        ButtonColors buttonColors = colorScheme.defaultTextButtonColorsCached;
        if (buttonColors != null) {
            return buttonColors;
        }
        long j = Color.Transparent;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, ColorSchemeKeyTokens.Primary);
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, TextButtonTokens.DisabledLabelColor);
        ButtonColors buttonColors2 = new ButtonColors(j, jFromToken, j, ColorKt.Color(Color.m441getRedimpl(jFromToken2), Color.m440getGreenimpl(jFromToken2), Color.m438getBlueimpl(jFromToken2), TextButtonTokens.DisabledLabelOpacity, Color.m439getColorSpaceimpl(jFromToken2)));
        colorScheme.defaultTextButtonColorsCached = buttonColors2;
        return buttonColors2;
    }

    public static Shape getShape(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.ButtonDefaults.<get-shape> (Button.kt:1137)");
        }
        Shape value = ShapesKt.getValue(ButtonSmallTokens.ContainerShapeRound, composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* JADX INFO: renamed from: outlinedButtonColors-ro_MJ88, reason: not valid java name */
    public static ButtonColors m251outlinedButtonColorsro_MJ88(long j, Composer composer) {
        long j2 = Color.Unspecified;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.ButtonDefaults.outlinedButtonColors (Button.kt:1345)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
        }
        ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ButtonColors buttonColors = colorScheme.defaultOutlinedButtonColorsCached;
        if (buttonColors == null) {
            long j3 = Color.Transparent;
            long jFromToken = ColorSchemeKt.fromToken(colorScheme, OutlinedButtonTokens.LabelTextColor);
            long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, OutlinedButtonTokens.DisabledLabelTextColor);
            ButtonColors buttonColors2 = new ButtonColors(j3, jFromToken, j3, ColorKt.Color(Color.m441getRedimpl(jFromToken2), Color.m440getGreenimpl(jFromToken2), Color.m438getBlueimpl(jFromToken2), OutlinedButtonTokens.DisabledLabelTextOpacity, Color.m439getColorSpaceimpl(jFromToken2)));
            colorScheme.defaultOutlinedButtonColorsCached = buttonColors2;
            buttonColors = buttonColors2;
        }
        ButtonColors buttonColorsM248copyjRlVdoo = buttonColors.m248copyjRlVdoo(j2, j, j2, j2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonColorsM248copyjRlVdoo;
    }

    /* JADX INFO: renamed from: textButtonColors-ro_MJ88, reason: not valid java name */
    public static ButtonColors m252textButtonColorsro_MJ88(long j, long j2, Composer composer, int i) {
        if ((i & 1) != 0) {
            j = Color.Unspecified;
        }
        long j3 = j;
        long j4 = Color.Unspecified;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.ButtonDefaults.textButtonColors (Button.kt:1388)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
        }
        ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ButtonColors buttonColorsM248copyjRlVdoo = getDefaultTextButtonColors$material3(colorScheme).m248copyjRlVdoo(j3, j2, j4, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonColorsM248copyjRlVdoo;
    }
}
