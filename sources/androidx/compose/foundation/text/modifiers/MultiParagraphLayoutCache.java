package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.AutoSizeStepBased;
import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.foundation.text.modifiers.MinLinesConstrainer;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.MultiParagraphIntrinsics;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnit;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MultiParagraphLayoutCache {
    public TextAutoSizeLayoutScopeImpl _textAutoSizeLayoutScope;
    public AutoSizeStepBased autoSize;
    public Density density;
    public FontFamilyResolverImpl fontFamilyResolver;
    public long historyFlag;
    public LayoutDirection intrinsicsLayoutDirection;
    public TextLayoutResult layoutCache;
    public MinLinesConstrainer mMinLinesConstrainer;
    public int maxLines;
    public int minLines;
    public int overflow;
    public MultiParagraphIntrinsics paragraphIntrinsics;
    public List placeholders;
    public boolean softWrap;
    public TextStyle style;
    public AnnotatedString text;
    public long lastDensity = InlineDensity.Unspecified;
    public int cachedIntrinsicHeightInputWidth = -1;
    public int cachedIntrinsicHeight = -1;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TextAutoSizeLayoutScopeImpl implements Density {
        public TextLayoutResult lastLayoutResult;
        public /* synthetic */ MultiParagraphLayoutCache this$0;

        @Override // androidx.compose.ui.unit.Density
        public final float getDensity() {
            Density density = this.this$0.density;
            density.getClass();
            return density.getDensity();
        }

        @Override // androidx.compose.ui.unit.Density
        public final float getFontScale() {
            Density density = this.this$0.density;
            density.getClass();
            return density.getFontScale();
        }

        /* JADX INFO: renamed from: performLayout-5ZSfY2I, reason: not valid java name */
        public final TextLayoutResult m223performLayout5ZSfY2I(long j, long j2) {
            long jM222useMinLinesConstrainerOh53vG4;
            MultiParagraphLayoutCache multiParagraphLayoutCache = this.this$0;
            TextStyle textStyle = multiParagraphLayoutCache.style;
            long jM224access$timesNB67dxo = TextUnit.m769isEmimpl(j2) ? MultiParagraphLayoutCacheKt.m224access$timesNB67dxo(multiParagraphLayoutCache.style.spanStyle.fontSize, j2) : j2;
            if (!TextUnit.m766equalsimpl0(jM224access$timesNB67dxo, multiParagraphLayoutCache.style.spanStyle.fontSize)) {
                multiParagraphLayoutCache.setStyle(TextStyle.m683copyp1EtxEg$default(multiParagraphLayoutCache.style, 0L, jM224access$timesNB67dxo, null, null, 0L, 0L, null, 16777213));
            }
            if (multiParagraphLayoutCache.minLines > 1) {
                LayoutDirection layoutDirection = multiParagraphLayoutCache.intrinsicsLayoutDirection;
                layoutDirection.getClass();
                jM222useMinLinesConstrainerOh53vG4 = multiParagraphLayoutCache.m222useMinLinesConstrainerOh53vG4(j, layoutDirection);
            } else {
                jM222useMinLinesConstrainerOh53vG4 = j;
            }
            LayoutDirection layoutDirection2 = multiParagraphLayoutCache.intrinsicsLayoutDirection;
            layoutDirection2.getClass();
            MultiParagraph multiParagraphM219layoutTextK40F9xA = multiParagraphLayoutCache.m219layoutTextK40F9xA(jM222useMinLinesConstrainerOh53vG4, layoutDirection2);
            LayoutDirection layoutDirection3 = multiParagraphLayoutCache.intrinsicsLayoutDirection;
            layoutDirection3.getClass();
            TextLayoutResult textLayoutResultM221textLayoutResultVKLhPVY = multiParagraphLayoutCache.m221textLayoutResultVKLhPVY(layoutDirection3, jM222useMinLinesConstrainerOh53vG4, multiParagraphM219layoutTextK40F9xA);
            this.lastLayoutResult = textLayoutResultM221textLayoutResultVKLhPVY;
            multiParagraphLayoutCache.setStyle(textStyle);
            return textLayoutResultM221textLayoutResultVKLhPVY;
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: toPx--R2X_6o */
        public final float mo57toPxR2X_6o(long j) {
            MultiParagraphLayoutCache multiParagraphLayoutCache = this.this$0;
            if (!TextUnit.m769isEmimpl(j)) {
                return getDensity() * mo53toDpGaN1DYA(j);
            }
            if (TextUnit.m769isEmimpl(multiParagraphLayoutCache.style.spanStyle.fontSize)) {
                throw new IllegalStateException("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is Em\nDeclare the composable's style.fontSize with Sp units instead.");
            }
            if (TextUnit.m766equalsimpl0(multiParagraphLayoutCache.style.spanStyle.fontSize, TextUnit.Unspecified)) {
                throw new IllegalStateException("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is not set. Please specify a font size.");
            }
            return TextUnit.m768getValueimpl(j) * mo57toPxR2X_6o(multiParagraphLayoutCache.style.spanStyle.fontSize);
        }
    }

    public MultiParagraphLayoutCache(AnnotatedString annotatedString, TextStyle textStyle, FontFamilyResolverImpl fontFamilyResolverImpl, int i, boolean z, int i2, int i3, List list, AutoSizeStepBased autoSizeStepBased) {
        this.text = annotatedString;
        this.fontFamilyResolver = fontFamilyResolverImpl;
        this.overflow = i;
        this.softWrap = z;
        this.maxLines = i2;
        this.minLines = i3;
        this.placeholders = list;
        this.autoSize = autoSizeStepBased;
        this.style = textStyle;
    }

    public final int intrinsicHeight(int i, LayoutDirection layoutDirection) {
        int i2 = this.cachedIntrinsicHeightInputWidth;
        int i3 = this.cachedIntrinsicHeight;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long jConstraints = ConstraintsKt.Constraints(0, i, 0, Integer.MAX_VALUE);
        if (this.minLines > 1) {
            jConstraints = m222useMinLinesConstrainerOh53vG4(jConstraints, layoutDirection);
        }
        int iCeilToIntPx = TextDelegateKt.ceilToIntPx(m219layoutTextK40F9xA(jConstraints, layoutDirection).height);
        int iM727getMinHeightimpl = Constraints.m727getMinHeightimpl(jConstraints);
        if (iCeilToIntPx < iM727getMinHeightimpl) {
            iCeilToIntPx = iM727getMinHeightimpl;
        }
        this.cachedIntrinsicHeightInputWidth = i;
        this.cachedIntrinsicHeight = iCeilToIntPx;
        return iCeilToIntPx;
    }

    /* JADX INFO: renamed from: layoutText-K40F9xA, reason: not valid java name */
    public final MultiParagraph m219layoutTextK40F9xA(long j, LayoutDirection layoutDirection) {
        MultiParagraphIntrinsics layoutDirection2 = setLayoutDirection(layoutDirection);
        long jM217finalConstraintstfFHcEY = LayoutUtilsKt.m217finalConstraintstfFHcEY(j, this.softWrap, this.overflow, layoutDirection2.getMaxIntrinsicWidth());
        boolean z = this.softWrap;
        int i = this.overflow;
        int i2 = this.maxLines;
        return new MultiParagraph(layoutDirection2, jM217finalConstraintstfFHcEY, ((z || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i);
    }

    /* JADX INFO: renamed from: layoutWithConstraints-K40F9xA, reason: not valid java name */
    public final boolean m220layoutWithConstraintsK40F9xA(long j, LayoutDirection layoutDirection) {
        boolean z;
        this.historyFlag = (this.historyFlag << 2) | 3;
        boolean z2 = true;
        long jM222useMinLinesConstrainerOh53vG4 = this.minLines > 1 ? m222useMinLinesConstrainerOh53vG4(j, layoutDirection) : j;
        TextLayoutResult textLayoutResult = this.layoutCache;
        if (textLayoutResult != null) {
            MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
            TextLayoutInput textLayoutInput = textLayoutResult.layoutInput;
            if (!multiParagraph.intrinsics.getHasStaleResolvedFonts()) {
                LayoutDirection layoutDirection2 = textLayoutInput.layoutDirection;
                long j2 = textLayoutInput.constraints;
                if (layoutDirection == layoutDirection2 && (Constraints.m720equalsimpl0(jM222useMinLinesConstrainerOh53vG4, j2) || (Constraints.m726getMaxWidthimpl(jM222useMinLinesConstrainerOh53vG4) == Constraints.m726getMaxWidthimpl(j2) && Constraints.m728getMinWidthimpl(jM222useMinLinesConstrainerOh53vG4) == Constraints.m728getMinWidthimpl(j2) && Constraints.m725getMaxHeightimpl(jM222useMinLinesConstrainerOh53vG4) >= multiParagraph.height && !multiParagraph.didExceedMaxLines))) {
                    TextLayoutResult textLayoutResult2 = this.layoutCache;
                    textLayoutResult2.getClass();
                    if (Constraints.m720equalsimpl0(jM222useMinLinesConstrainerOh53vG4, textLayoutResult2.layoutInput.constraints)) {
                        return false;
                    }
                    TextLayoutResult textLayoutResult3 = this.layoutCache;
                    textLayoutResult3.getClass();
                    this.layoutCache = m221textLayoutResultVKLhPVY(layoutDirection, jM222useMinLinesConstrainerOh53vG4, textLayoutResult3.multiParagraph);
                    return true;
                }
            }
        }
        AutoSizeStepBased autoSizeStepBased = this.autoSize;
        if (autoSizeStepBased != null) {
            this.intrinsicsLayoutDirection = layoutDirection;
            long j3 = this.style.spanStyle.fontSize;
            if (this._textAutoSizeLayoutScope == null) {
                TextAutoSizeLayoutScopeImpl textAutoSizeLayoutScopeImpl = new TextAutoSizeLayoutScopeImpl();
                textAutoSizeLayoutScopeImpl.this$0 = this;
                VarHandle.storeStoreFence();
                this._textAutoSizeLayoutScope = textAutoSizeLayoutScopeImpl;
            }
            TextAutoSizeLayoutScopeImpl textAutoSizeLayoutScopeImpl2 = this._textAutoSizeLayoutScope;
            textAutoSizeLayoutScopeImpl2.getClass();
            float fMo57toPxR2X_6o = textAutoSizeLayoutScopeImpl2.mo57toPxR2X_6o(autoSizeStepBased.stepSize);
            float fMo57toPxR2X_6o2 = textAutoSizeLayoutScopeImpl2.mo57toPxR2X_6o(autoSizeStepBased.minFontSize);
            float fMo57toPxR2X_6o3 = textAutoSizeLayoutScopeImpl2.mo57toPxR2X_6o(autoSizeStepBased.maxFontSize);
            float f = 2;
            float f2 = (fMo57toPxR2X_6o2 + fMo57toPxR2X_6o3) / f;
            float f3 = fMo57toPxR2X_6o3;
            float f4 = fMo57toPxR2X_6o2;
            while (f3 - f4 >= fMo57toPxR2X_6o) {
                boolean z3 = z2;
                float f5 = f;
                if (AutoSizeStepBased.didOverflow(textAutoSizeLayoutScopeImpl2.m223performLayout5ZSfY2I(j, textAutoSizeLayoutScopeImpl2.mo61toSpkPz2Gy4(f2)))) {
                    f3 = f2;
                } else {
                    f4 = f2;
                }
                f2 = (f4 + f3) / f5;
                z2 = z3;
                f = f5;
            }
            z = z2;
            float fFloor = (((float) Math.floor((f4 - fMo57toPxR2X_6o2) / fMo57toPxR2X_6o)) * fMo57toPxR2X_6o) + fMo57toPxR2X_6o2;
            float f6 = fMo57toPxR2X_6o + fFloor;
            if (f6 <= fMo57toPxR2X_6o3 && !AutoSizeStepBased.didOverflow(textAutoSizeLayoutScopeImpl2.m223performLayout5ZSfY2I(j, textAutoSizeLayoutScopeImpl2.mo61toSpkPz2Gy4(f6)))) {
                fFloor = f6;
            }
            long jMo61toSpkPz2Gy4 = textAutoSizeLayoutScopeImpl2.mo61toSpkPz2Gy4(fFloor);
            if (TextUnit.m769isEmimpl(jMo61toSpkPz2Gy4)) {
                jMo61toSpkPz2Gy4 = MultiParagraphLayoutCacheKt.m224access$timesNB67dxo(j3, jMo61toSpkPz2Gy4);
            }
            if (this._textAutoSizeLayoutScope == null) {
                TextAutoSizeLayoutScopeImpl textAutoSizeLayoutScopeImpl3 = new TextAutoSizeLayoutScopeImpl();
                textAutoSizeLayoutScopeImpl3.this$0 = this;
                VarHandle.storeStoreFence();
                this._textAutoSizeLayoutScope = textAutoSizeLayoutScopeImpl3;
            }
            TextAutoSizeLayoutScopeImpl textAutoSizeLayoutScopeImpl4 = this._textAutoSizeLayoutScope;
            textAutoSizeLayoutScopeImpl4.getClass();
            TextLayoutResult textLayoutResult4 = textAutoSizeLayoutScopeImpl4.lastLayoutResult;
            if (textLayoutResult4 != null) {
                TextLayoutInput textLayoutInput2 = textLayoutResult4.layoutInput;
                if (TextUnit.m766equalsimpl0(jMo61toSpkPz2Gy4, textLayoutInput2.style.spanStyle.fontSize) && textLayoutInput2.overflow == this.overflow) {
                    this.layoutCache = textLayoutResult4;
                    return z;
                }
            }
            setStyle(TextStyle.m683copyp1EtxEg$default(this.style, 0L, jMo61toSpkPz2Gy4, null, null, 0L, 0L, null, 16777213));
        } else {
            z = true;
        }
        this.layoutCache = m221textLayoutResultVKLhPVY(layoutDirection, jM222useMinLinesConstrainerOh53vG4, m219layoutTextK40F9xA(jM222useMinLinesConstrainerOh53vG4, layoutDirection));
        return z;
    }

    public final void setDensity$foundation(Density density) {
        long jM215constructorimpl;
        Density density2 = this.density;
        if (density != null) {
            int i = InlineDensity.$r8$clinit;
            jM215constructorimpl = InlineDensity.m215constructorimpl(density.getDensity(), density.getFontScale());
        } else {
            jM215constructorimpl = InlineDensity.Unspecified;
        }
        if (density2 == null) {
            this.density = density;
            this.lastDensity = jM215constructorimpl;
            return;
        }
        if (density == null || this.lastDensity != jM215constructorimpl) {
            this.density = density;
            this.lastDensity = jM215constructorimpl;
            this.historyFlag = (this.historyFlag << 2) | 1;
            this.paragraphIntrinsics = null;
            this.layoutCache = null;
            this.cachedIntrinsicHeight = -1;
            this.cachedIntrinsicHeightInputWidth = -1;
            this._textAutoSizeLayoutScope = null;
        }
    }

    public final MultiParagraphIntrinsics setLayoutDirection(LayoutDirection layoutDirection) {
        MultiParagraphIntrinsics multiParagraphIntrinsics = this.paragraphIntrinsics;
        if (multiParagraphIntrinsics == null || layoutDirection != this.intrinsicsLayoutDirection || multiParagraphIntrinsics.getHasStaleResolvedFonts()) {
            this.intrinsicsLayoutDirection = layoutDirection;
            AnnotatedString annotatedString = this.text;
            TextStyle textStyleResolveDefaults = TextStyleKt.resolveDefaults(this.style, layoutDirection);
            Density density = this.density;
            density.getClass();
            FontFamilyResolverImpl fontFamilyResolverImpl = this.fontFamilyResolver;
            List list = this.placeholders;
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            multiParagraphIntrinsics = new MultiParagraphIntrinsics(annotatedString, textStyleResolveDefaults, list, density, fontFamilyResolverImpl);
        }
        this.paragraphIntrinsics = multiParagraphIntrinsics;
        return multiParagraphIntrinsics;
    }

    public final void setStyle(TextStyle textStyle) {
        boolean zHasSameLayoutAffectingAttributes = textStyle.hasSameLayoutAffectingAttributes(this.style);
        this.style = textStyle;
        if (zHasSameLayoutAffectingAttributes) {
            return;
        }
        this.historyFlag <<= 2;
        this.paragraphIntrinsics = null;
        this.layoutCache = null;
        this.cachedIntrinsicHeight = -1;
        this.cachedIntrinsicHeightInputWidth = -1;
    }

    /* JADX INFO: renamed from: textLayoutResult-VKLhPVY, reason: not valid java name */
    public final TextLayoutResult m221textLayoutResultVKLhPVY(LayoutDirection layoutDirection, long j, MultiParagraph multiParagraph) {
        float fMin = Math.min(multiParagraph.intrinsics.getMaxIntrinsicWidth(), multiParagraph.width);
        AnnotatedString annotatedString = this.text;
        TextStyle textStyle = this.style;
        List list = this.placeholders;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        int i = this.maxLines;
        boolean z = this.softWrap;
        int i2 = this.overflow;
        Density density = this.density;
        density.getClass();
        return new TextLayoutResult(new TextLayoutInput(annotatedString, textStyle, list, i, z, i2, density, layoutDirection, this.fontFamilyResolver, j), multiParagraph, ConstraintsKt.m732constrain4WqzIAM(j, (((long) TextDelegateKt.ceilToIntPx(fMin)) << 32) | (((long) TextDelegateKt.ceilToIntPx(multiParagraph.height)) & 4294967295L)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MultiParagraphLayoutCache(textLayoutResult=");
        sb.append(this.layoutCache != null ? "<TextLayoutResult>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) InlineDensity.m216toStringimpl(this.lastDensity));
        sb.append(", history=");
        sb.append(this.historyFlag);
        sb.append(", constraints=");
        TextLayoutResult textLayoutResult = this.layoutCache;
        sb.append(textLayoutResult != null ? Constraints.m717boximpl(textLayoutResult.layoutInput.constraints) : "null");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: useMinLinesConstrainer-Oh53vG4, reason: not valid java name */
    public final long m222useMinLinesConstrainerOh53vG4(long j, LayoutDirection layoutDirection) {
        MinLinesConstrainer minLinesConstrainer = this.mMinLinesConstrainer;
        TextStyle textStyle = this.style;
        Density density = this.density;
        density.getClass();
        MinLinesConstrainer minLinesConstrainerFrom = MinLinesConstrainer.Companion.from(minLinesConstrainer, layoutDirection, textStyle, density, this.fontFamilyResolver);
        this.mMinLinesConstrainer = minLinesConstrainerFrom;
        return minLinesConstrainerFrom.m218coerceMinLinesOh53vG4$foundation(this.minLines, j);
    }
}
