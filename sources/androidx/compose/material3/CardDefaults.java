package androidx.compose.material3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.FilledCardTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CardDefaults {
    /* JADX INFO: renamed from: cardColors-ro_MJ88, reason: not valid java name */
    public static CardColors m253cardColorsro_MJ88(long j, long j2, Composer composer) {
        long j3 = j2;
        long j4 = Color.Unspecified;
        long jColor = ColorKt.Color(Color.m441getRedimpl(j3), Color.m440getGreenimpl(j3), Color.m438getBlueimpl(j3), 0.38f, Color.m439getColorSpaceimpl(j3));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.CardDefaults.cardColors (Card.kt:490)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
        }
        ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        CardColors defaultCardColors$material3 = getDefaultCardColors$material3(colorScheme);
        long j5 = j != 16 ? j : defaultCardColors$material3.containerColor;
        if (j3 == 16) {
            j3 = defaultCardColors$material3.contentColor;
        }
        long j6 = j3;
        if (j4 == 16) {
            j4 = defaultCardColors$material3.disabledContainerColor;
        }
        long j7 = j4;
        if (jColor == 16) {
            jColor = defaultCardColors$material3.disabledContentColor;
        }
        CardColors cardColors = new CardColors(j5, j6, j7, jColor);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return cardColors;
    }

    public static CardColors getDefaultCardColors$material3(ColorScheme colorScheme) {
        CardColors cardColors = colorScheme.defaultCardColorsCached;
        if (cardColors != null) {
            return cardColors;
        }
        ColorSchemeKeyTokens colorSchemeKeyTokens = FilledCardTokens.ContainerColor;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, colorSchemeKeyTokens);
        long jM256contentColorFor4WTKRHQ = ColorSchemeKt.m256contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, colorSchemeKeyTokens));
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, FilledCardTokens.DisabledContainerColor);
        long jM443compositeOverOWjLjI = ColorKt.m443compositeOverOWjLjI(ColorKt.Color(Color.m441getRedimpl(jFromToken2), Color.m440getGreenimpl(jFromToken2), Color.m438getBlueimpl(jFromToken2), FilledCardTokens.DisabledContainerOpacity, Color.m439getColorSpaceimpl(jFromToken2)), ColorSchemeKt.fromToken(colorScheme, colorSchemeKeyTokens));
        long jM256contentColorFor4WTKRHQ2 = ColorSchemeKt.m256contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, colorSchemeKeyTokens));
        CardColors cardColors2 = new CardColors(jFromToken, jM256contentColorFor4WTKRHQ, jM443compositeOverOWjLjI, ColorKt.Color(Color.m441getRedimpl(jM256contentColorFor4WTKRHQ2), Color.m440getGreenimpl(jM256contentColorFor4WTKRHQ2), Color.m438getBlueimpl(jM256contentColorFor4WTKRHQ2), 0.38f, Color.m439getColorSpaceimpl(jM256contentColorFor4WTKRHQ2)));
        colorScheme.defaultCardColorsCached = cardColors2;
        return cardColors2;
    }
}
