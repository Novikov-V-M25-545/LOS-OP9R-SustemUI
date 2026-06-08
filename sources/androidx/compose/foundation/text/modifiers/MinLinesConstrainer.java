package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.text.ParagraphKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityImpl;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MinLinesConstrainer {
    public static MinLinesConstrainer last;
    public DensityImpl density;
    public FontFamilyResolverImpl fontFamilyResolver;
    public TextStyle inputTextStyle;
    public LayoutDirection layoutDirection;
    public float lineHeightCache;
    public float oneLineHeightCache;
    public TextStyle resolvedStyle;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static MinLinesConstrainer from(MinLinesConstrainer minLinesConstrainer, LayoutDirection layoutDirection, TextStyle textStyle, Density density, FontFamilyResolverImpl fontFamilyResolverImpl) {
            if (minLinesConstrainer != null && layoutDirection == minLinesConstrainer.layoutDirection && TextStyleKt.resolveDefaults(textStyle, layoutDirection).equals(minLinesConstrainer.inputTextStyle) && density.getDensity() == minLinesConstrainer.density.density && fontFamilyResolverImpl == minLinesConstrainer.fontFamilyResolver) {
                return minLinesConstrainer;
            }
            MinLinesConstrainer minLinesConstrainer2 = MinLinesConstrainer.last;
            if (minLinesConstrainer2 != null && layoutDirection == minLinesConstrainer2.layoutDirection && TextStyleKt.resolveDefaults(textStyle, layoutDirection).equals(minLinesConstrainer2.inputTextStyle) && density.getDensity() == minLinesConstrainer2.density.density && fontFamilyResolverImpl == minLinesConstrainer2.fontFamilyResolver) {
                return minLinesConstrainer2;
            }
            TextStyle textStyleResolveDefaults = TextStyleKt.resolveDefaults(textStyle, layoutDirection);
            DensityImpl densityImplDensity = DensityKt.Density(density.getDensity(), density.getFontScale());
            MinLinesConstrainer minLinesConstrainer3 = new MinLinesConstrainer();
            minLinesConstrainer3.layoutDirection = layoutDirection;
            minLinesConstrainer3.inputTextStyle = textStyleResolveDefaults;
            minLinesConstrainer3.density = densityImplDensity;
            minLinesConstrainer3.fontFamilyResolver = fontFamilyResolverImpl;
            minLinesConstrainer3.resolvedStyle = TextStyleKt.resolveDefaults(textStyleResolveDefaults, layoutDirection);
            minLinesConstrainer3.lineHeightCache = Float.NaN;
            minLinesConstrainer3.oneLineHeightCache = Float.NaN;
            VarHandle.storeStoreFence();
            MinLinesConstrainer.last = minLinesConstrainer3;
            return minLinesConstrainer3;
        }
    }

    /* JADX INFO: renamed from: coerceMinLines-Oh53vG4$foundation, reason: not valid java name */
    public final long m218coerceMinLinesOh53vG4$foundation(int i, long j) {
        int iM727getMinHeightimpl;
        DensityImpl densityImpl = this.density;
        TextStyle textStyle = this.resolvedStyle;
        float f = this.oneLineHeightCache;
        float height = this.lineHeightCache;
        if (Float.isNaN(f) || Float.isNaN(height)) {
            float height2 = ParagraphKt.m666ParagraphUl8oQg4$default(MinLinesConstrainerKt.EmptyTextReplacement, textStyle, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15), densityImpl, this.fontFamilyResolver, null, 1, 96).getHeight();
            height = ParagraphKt.m666ParagraphUl8oQg4$default(MinLinesConstrainerKt.TwoLineTextReplacement, textStyle, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15), densityImpl, this.fontFamilyResolver, null, 2, 96).getHeight() - height2;
            this.oneLineHeightCache = height2;
            this.lineHeightCache = height;
            f = height2;
        }
        if (i != 1) {
            int iRound = Math.round((height * (i - 1)) + f);
            iM727getMinHeightimpl = iRound >= 0 ? iRound : 0;
            int iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j);
            if (iM727getMinHeightimpl > iM725getMaxHeightimpl) {
                iM727getMinHeightimpl = iM725getMaxHeightimpl;
            }
        } else {
            iM727getMinHeightimpl = Constraints.m727getMinHeightimpl(j);
        }
        return ConstraintsKt.Constraints(Constraints.m728getMinWidthimpl(j), Constraints.m726getMaxWidthimpl(j), iM727getMinHeightimpl, Constraints.m725getMaxHeightimpl(j));
    }
}
