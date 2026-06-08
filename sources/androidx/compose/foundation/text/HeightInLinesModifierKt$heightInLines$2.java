package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HeightInLinesModifierKt$heightInLines$2 implements Function3 {
    public /* synthetic */ int $maxLines;
    public /* synthetic */ int $minLines;
    public /* synthetic */ TextStyle $textStyle;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j;
        Composer composer = (Composer) obj2;
        ((Number) obj3).intValue();
        int i = this.$maxLines;
        int i2 = this.$minLines;
        TextStyle textStyle = this.$textStyle;
        composer.startReplaceGroup(408240218);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.foundation.text.heightInLines.<anonymous> (HeightInLinesModifier.kt:62)");
        }
        HeightInLinesModifierKt.validateMinMaxLines(i2, i);
        if (i2 == 1 && i == Integer.MAX_VALUE) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return companion;
        }
        Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
        FontFamilyResolverImpl fontFamilyResolverImpl = (FontFamilyResolverImpl) composer.consume(CompositionLocalsKt.LocalFontFamilyResolver);
        LayoutDirection layoutDirection = (LayoutDirection) composer.consume(CompositionLocalsKt.LocalLayoutDirection);
        boolean zChanged = composer.changed(textStyle) | composer.changed(layoutDirection.ordinal());
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = TextStyleKt.resolveDefaults(textStyle, layoutDirection);
            composer.updateRememberedValue(objRememberedValue);
        }
        TextStyle textStyle2 = (TextStyle) objRememberedValue;
        boolean zChanged2 = composer.changed(fontFamilyResolverImpl) | composer.changed(textStyle2);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            SpanStyle spanStyle = textStyle2.spanStyle;
            FontFamily fontFamily = spanStyle.fontFamily;
            FontWeight fontWeight = spanStyle.fontWeight;
            if (fontWeight == null) {
                fontWeight = FontWeight.Normal;
            }
            FontStyle fontStyle = spanStyle.fontStyle;
            int i3 = fontStyle != null ? fontStyle.value : 0;
            FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
            objRememberedValue2 = fontFamilyResolverImpl.m689resolveDPcqOEQ(fontFamily, fontWeight, i3, fontSynthesis != null ? fontSynthesis.value : 65535);
            composer.updateRememberedValue(objRememberedValue2);
        }
        State state = (State) objRememberedValue2;
        boolean zChanged3 = composer.changed(state.getValue()) | composer.changed(density) | composer.changed(fontFamilyResolverImpl) | composer.changed(textStyle) | composer.changed(layoutDirection.ordinal());
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
            j = 4294967295L;
            objRememberedValue3 = Integer.valueOf((int) (TextFieldDelegateKt.computeSizeForDefaultText(textStyle2, density, fontFamilyResolverImpl, TextFieldDelegateKt.EmptyTextReplacement, 1) & 4294967295L));
            composer.updateRememberedValue(objRememberedValue3);
        } else {
            j = 4294967295L;
        }
        int iIntValue = ((Number) objRememberedValue3).intValue();
        boolean zChanged4 = composer.changed(textStyle) | composer.changed(density) | composer.changed(fontFamilyResolverImpl) | composer.changed(layoutDirection.ordinal()) | composer.changed(state.getValue());
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChanged4 || objRememberedValue4 == Composer.Companion.getEmpty()) {
            StringBuilder sb = new StringBuilder();
            String str = TextFieldDelegateKt.EmptyTextReplacement;
            sb.append(str);
            sb.append('\n');
            sb.append(str);
            objRememberedValue4 = Integer.valueOf((int) (TextFieldDelegateKt.computeSizeForDefaultText(textStyle2, density, fontFamilyResolverImpl, sb.toString(), 2) & j));
            composer.updateRememberedValue(objRememberedValue4);
        }
        int iIntValue2 = ((Number) objRememberedValue4).intValue() - iIntValue;
        Integer numValueOf = i2 == 1 ? null : Integer.valueOf(((i2 - 1) * iIntValue2) + iIntValue);
        Integer numValueOf2 = i != Integer.MAX_VALUE ? Integer.valueOf(((i - 1) * iIntValue2) + iIntValue) : null;
        Modifier modifierM132heightInVpY3zN4 = SizeKt.m132heightInVpY3zN4(Modifier.Companion, numValueOf != null ? density.mo55toDpu2uoSUM(numValueOf.intValue()) : Dp.Unspecified, numValueOf2 != null ? density.mo55toDpu2uoSUM(numValueOf2.intValue()) : Dp.Unspecified);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modifierM132heightInVpY3zN4;
    }
}
