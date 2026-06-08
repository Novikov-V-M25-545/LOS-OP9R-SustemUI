package androidx.compose.ui.text;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CacheTextLayoutInput {
    public final TextLayoutInput textLayoutInput;

    public CacheTextLayoutInput(TextLayoutInput textLayoutInput) {
        this.textLayoutInput = textLayoutInput;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CacheTextLayoutInput)) {
            return false;
        }
        TextLayoutInput textLayoutInput = this.textLayoutInput;
        AnnotatedString annotatedString = textLayoutInput.text;
        TextLayoutInput textLayoutInput2 = ((CacheTextLayoutInput) obj).textLayoutInput;
        return Intrinsics.areEqual(annotatedString, textLayoutInput2.text) && textLayoutInput.style.hasSameLayoutAffectingAttributes(textLayoutInput2.style) && Intrinsics.areEqual(textLayoutInput.placeholders, textLayoutInput2.placeholders) && textLayoutInput.maxLines == textLayoutInput2.maxLines && textLayoutInput.softWrap == textLayoutInput2.softWrap && textLayoutInput.overflow == textLayoutInput2.overflow && Intrinsics.areEqual(textLayoutInput.density, textLayoutInput2.density) && textLayoutInput.layoutDirection == textLayoutInput2.layoutDirection && textLayoutInput.fontFamilyResolver == textLayoutInput2.fontFamilyResolver && Constraints.m720equalsimpl0(textLayoutInput.constraints, textLayoutInput2.constraints);
    }

    public final int hashCode() {
        TextLayoutInput textLayoutInput = this.textLayoutInput;
        int iHashCode = textLayoutInput.text.hashCode() * 31;
        TextStyle textStyle = textLayoutInput.style;
        SpanStyle spanStyle = textStyle.spanStyle;
        long j = spanStyle.fontSize;
        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
        int iHashCode2 = Long.hashCode(j) * 31;
        FontWeight fontWeight = spanStyle.fontWeight;
        int i = (iHashCode2 + (fontWeight != null ? fontWeight.weight : 0)) * 31;
        FontStyle fontStyle = spanStyle.fontStyle;
        int iHashCode3 = (i + (fontStyle != null ? Integer.hashCode(fontStyle.value) : 0)) * 31;
        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
        int iHashCode4 = (iHashCode3 + (fontSynthesis != null ? Integer.hashCode(fontSynthesis.value) : 0)) * 31;
        FontFamily fontFamily = spanStyle.fontFamily;
        int iHashCode5 = (iHashCode4 + (fontFamily != null ? fontFamily.hashCode() : 0)) * 31;
        String str = spanStyle.fontFeatureSettings;
        int iM = Scale$$ExternalSyntheticOutline0.m((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, spanStyle.letterSpacing);
        BaselineShift baselineShift = spanStyle.baselineShift;
        int iHashCode6 = (iM + (baselineShift != null ? Float.hashCode(baselineShift.multiplier) : 0)) * 31;
        TextGeometricTransform textGeometricTransform = spanStyle.textGeometricTransform;
        int iHashCode7 = (iHashCode6 + (textGeometricTransform != null ? textGeometricTransform.hashCode() : 0)) * 31;
        LocaleList localeList = spanStyle.localeList;
        int iHashCode8 = (iHashCode7 + (localeList != null ? localeList.localeList.hashCode() : 0)) * 31;
        long j2 = spanStyle.background;
        int i2 = Color.$r8$clinit;
        int iM2 = Scale$$ExternalSyntheticOutline0.m(iHashCode8, 31, j2);
        PlatformSpanStyle platformSpanStyle = spanStyle.platformStyle;
        int iHashCode9 = (textStyle.paragraphStyle.hashCode() + ((iM2 + (platformSpanStyle != null ? platformSpanStyle.hashCode() : 0)) * 31)) * 31;
        PlatformTextStyle platformTextStyle = textStyle.platformStyle;
        return Long.hashCode(textLayoutInput.constraints) + ((textLayoutInput.fontFamilyResolver.hashCode() + ((textLayoutInput.layoutDirection.hashCode() + ((textLayoutInput.density.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(textLayoutInput.overflow, TransitionData$$ExternalSyntheticOutline0.m((PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(textLayoutInput.placeholders, (iHashCode9 + (platformTextStyle != null ? platformTextStyle.hashCode() : 0) + iHashCode) * 31, 31) + textLayoutInput.maxLines) * 31, 31, textLayoutInput.softWrap), 31)) * 31)) * 31)) * 31);
    }
}
