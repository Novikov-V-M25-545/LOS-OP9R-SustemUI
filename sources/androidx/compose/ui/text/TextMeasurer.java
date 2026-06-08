package androidx.compose.ui.text;

import androidx.collection.LruCache;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextMeasurer {
    public final Density defaultDensity;
    public final FontFamilyResolverImpl defaultFontFamilyResolver;
    public final LayoutDirection defaultLayoutDirection;
    public final TextLayoutCache textLayoutCache;

    public TextMeasurer(FontFamilyResolverImpl fontFamilyResolverImpl, Density density, LayoutDirection layoutDirection, int i) {
        this.defaultFontFamilyResolver = fontFamilyResolverImpl;
        this.defaultDensity = density;
        this.defaultLayoutDirection = layoutDirection;
        TextLayoutCache textLayoutCache = null;
        if (i > 0) {
            TextLayoutCache textLayoutCache2 = new TextLayoutCache();
            textLayoutCache2.cache = i != 1 ? new LruCache(i) : null;
            VarHandle.storeStoreFence();
            textLayoutCache = textLayoutCache2;
        }
        this.textLayoutCache = textLayoutCache;
    }

    /* JADX INFO: renamed from: measure-wNUYSr0$default, reason: not valid java name */
    public static TextLayoutResult m671measurewNUYSr0$default(TextMeasurer textMeasurer, String str, TextStyle textStyle, int i) {
        TextLayoutResult textLayoutResult;
        boolean z = (i & 8) != 0;
        long jConstraints$default = ConstraintsKt.Constraints$default(0, 0, 0, 0, 15);
        LayoutDirection layoutDirection = textMeasurer.defaultLayoutDirection;
        Density density = textMeasurer.defaultDensity;
        FontFamilyResolverImpl fontFamilyResolverImpl = textMeasurer.defaultFontFamilyResolver;
        textMeasurer.getClass();
        AnnotatedString annotatedString = new AnnotatedString(str);
        EmptyList emptyList = EmptyList.INSTANCE;
        TextLayoutCache textLayoutCache = textMeasurer.textLayoutCache;
        TextLayoutInput textLayoutInput = new TextLayoutInput(annotatedString, textStyle, emptyList, Integer.MAX_VALUE, z, 1, density, layoutDirection, fontFamilyResolverImpl, jConstraints$default);
        TextLayoutResult textLayoutResult2 = null;
        if (textLayoutCache != null) {
            CacheTextLayoutInput cacheTextLayoutInput = new CacheTextLayoutInput(textLayoutInput);
            LruCache lruCache = textLayoutCache.cache;
            if (lruCache != null) {
                textLayoutResult = (TextLayoutResult) lruCache.get(cacheTextLayoutInput);
            } else if (Intrinsics.areEqual(textLayoutCache.singleSizeCacheInput, cacheTextLayoutInput)) {
                textLayoutResult = textLayoutCache.singleSizeCacheResult;
            }
            if (textLayoutResult != null && !textLayoutResult.multiParagraph.intrinsics.getHasStaleResolvedFonts()) {
                textLayoutResult2 = textLayoutResult;
            }
        }
        if (textLayoutResult2 != null) {
            return new TextLayoutResult(textLayoutInput, textLayoutResult2.multiParagraph, ConstraintsKt.m732constrain4WqzIAM(jConstraints$default, (((long) ((int) Math.ceil(r0.height))) & 4294967295L) | (((long) ((int) Math.ceil(r0.width))) << 32)));
        }
        MultiParagraphIntrinsics multiParagraphIntrinsics = new MultiParagraphIntrinsics(annotatedString, TextStyleKt.resolveDefaults(textStyle, layoutDirection), emptyList, density, fontFamilyResolverImpl);
        int iM728getMinWidthimpl = Constraints.m728getMinWidthimpl(jConstraints$default);
        int iM726getMaxWidthimpl = (z && Constraints.m722getHasBoundedWidthimpl(jConstraints$default)) ? Constraints.m726getMaxWidthimpl(jConstraints$default) : Integer.MAX_VALUE;
        if (iM728getMinWidthimpl != iM726getMaxWidthimpl) {
            iM726getMaxWidthimpl = RangesKt.coerceIn((int) Math.ceil(multiParagraphIntrinsics.getMaxIntrinsicWidth()), iM728getMinWidthimpl, iM726getMaxWidthimpl);
        }
        TextLayoutResult textLayoutResult3 = new TextLayoutResult(textLayoutInput, new MultiParagraph(multiParagraphIntrinsics, Constraints.Companion.m731fitPrioritizingWidthZbe2FdA(0, iM726getMaxWidthimpl, 0, Constraints.m725getMaxHeightimpl(jConstraints$default)), Integer.MAX_VALUE, 1), ConstraintsKt.m732constrain4WqzIAM(jConstraints$default, (((long) ((int) Math.ceil(r16.height))) & 4294967295L) | (((long) ((int) Math.ceil(r16.width))) << 32)));
        if (textLayoutCache == null) {
            return textLayoutResult3;
        }
        LruCache lruCache2 = textLayoutCache.cache;
        if (lruCache2 != null) {
            lruCache2.put(new CacheTextLayoutInput(textLayoutInput), textLayoutResult3);
            return textLayoutResult3;
        }
        textLayoutCache.singleSizeCacheInput = new CacheTextLayoutInput(textLayoutInput);
        textLayoutCache.singleSizeCacheResult = textLayoutResult3;
        return textLayoutResult3;
    }
}
