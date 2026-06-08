package androidx.compose.foundation.text.modifiers;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.foundation.text.modifiers.MinLinesConstrainer;
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.ParagraphIntrinsics;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ParagraphLayoutCache {
    public Density density;
    public boolean didOverflow;
    public FontFamilyResolverImpl fontFamilyResolver;
    public long historyFlag;
    public LayoutDirection intrinsicsLayoutDirection;
    public long layoutSize;
    public MinLinesConstrainer mMinLinesConstrainer;
    public int maxLines;
    public int minLines;
    public int overflow;
    public AndroidParagraph paragraph;
    public ParagraphIntrinsics paragraphIntrinsics;
    public boolean softWrap;
    public TextStyle style;
    public String text;
    public long lastDensity = InlineDensity.Unspecified;
    public long prevConstraints = ConstraintsKt.createConstraints(0, 0, 0, 0);
    public int cachedIntrinsicHeightInputWidth = -1;
    public int cachedIntrinsicHeight = -1;

    public ParagraphLayoutCache(String str, TextStyle textStyle, FontFamilyResolverImpl fontFamilyResolverImpl, int i, boolean z, int i2, int i3) {
        this.text = str;
        this.style = textStyle;
        this.fontFamilyResolver = fontFamilyResolverImpl;
        this.overflow = i;
        this.softWrap = z;
        this.maxLines = i2;
        this.minLines = i3;
        long j = 0;
        this.layoutSize = (j & 4294967295L) | (j << 32);
    }

    /* JADX INFO: renamed from: useMinLinesConstrainer-euUD3Qg$default, reason: not valid java name */
    public static long m225useMinLinesConstrainereuUD3Qg$default(ParagraphLayoutCache paragraphLayoutCache, long j, LayoutDirection layoutDirection) {
        TextStyle textStyle = paragraphLayoutCache.style;
        MinLinesConstrainer minLinesConstrainer = paragraphLayoutCache.mMinLinesConstrainer;
        Density density = paragraphLayoutCache.density;
        density.getClass();
        MinLinesConstrainer minLinesConstrainerFrom = MinLinesConstrainer.Companion.from(minLinesConstrainer, layoutDirection, textStyle, density, paragraphLayoutCache.fontFamilyResolver);
        paragraphLayoutCache.mMinLinesConstrainer = minLinesConstrainerFrom;
        return minLinesConstrainerFrom.m218coerceMinLinesOh53vG4$foundation(paragraphLayoutCache.minLines, j);
    }

    public final int intrinsicHeight(int i, LayoutDirection layoutDirection) {
        int i2 = this.cachedIntrinsicHeightInputWidth;
        int i3 = this.cachedIntrinsicHeight;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long jConstraints = ConstraintsKt.Constraints(0, i, 0, Integer.MAX_VALUE);
        if (this.minLines > 1) {
            jConstraints = m225useMinLinesConstrainereuUD3Qg$default(this, jConstraints, layoutDirection);
        }
        ParagraphIntrinsics layoutDirection2 = setLayoutDirection(layoutDirection);
        long jM217finalConstraintstfFHcEY = LayoutUtilsKt.m217finalConstraintstfFHcEY(jConstraints, this.softWrap, this.overflow, layoutDirection2.getMaxIntrinsicWidth());
        boolean z = this.softWrap;
        int i4 = this.overflow;
        int i5 = this.maxLines;
        int iCeilToIntPx = TextDelegateKt.ceilToIntPx(new AndroidParagraph((AndroidParagraphIntrinsics) layoutDirection2, ((z || !(i4 == 2 || i4 == 4 || i4 == 5)) && i5 >= 1) ? i5 : 1, i4, jM217finalConstraintstfFHcEY).getHeight());
        int iM727getMinHeightimpl = Constraints.m727getMinHeightimpl(jConstraints);
        if (iCeilToIntPx < iM727getMinHeightimpl) {
            iCeilToIntPx = iM727getMinHeightimpl;
        }
        this.cachedIntrinsicHeightInputWidth = i;
        this.cachedIntrinsicHeight = iCeilToIntPx;
        return iCeilToIntPx;
    }

    /* JADX INFO: renamed from: layoutWithConstraints-K40F9xA, reason: not valid java name */
    public final boolean m226layoutWithConstraintsK40F9xA(long j, LayoutDirection layoutDirection) {
        ParagraphIntrinsics paragraphIntrinsics;
        this.historyFlag = (this.historyFlag << 2) | 3;
        boolean z = true;
        long jM225useMinLinesConstrainereuUD3Qg$default = this.minLines > 1 ? m225useMinLinesConstrainereuUD3Qg$default(this, j, layoutDirection) : j;
        AndroidParagraph androidParagraph = this.paragraph;
        boolean z2 = false;
        if (androidParagraph != null && (paragraphIntrinsics = this.paragraphIntrinsics) != null && !paragraphIntrinsics.getHasStaleResolvedFonts() && layoutDirection == this.intrinsicsLayoutDirection && (Constraints.m720equalsimpl0(jM225useMinLinesConstrainereuUD3Qg$default, this.prevConstraints) || (Constraints.m726getMaxWidthimpl(jM225useMinLinesConstrainereuUD3Qg$default) == Constraints.m726getMaxWidthimpl(this.prevConstraints) && Constraints.m728getMinWidthimpl(jM225useMinLinesConstrainereuUD3Qg$default) == Constraints.m728getMinWidthimpl(this.prevConstraints) && Constraints.m725getMaxHeightimpl(jM225useMinLinesConstrainereuUD3Qg$default) >= androidParagraph.getHeight() && !androidParagraph.layout.didExceedMaxLines))) {
            if (!Constraints.m720equalsimpl0(jM225useMinLinesConstrainereuUD3Qg$default, this.prevConstraints)) {
                AndroidParagraph androidParagraph2 = this.paragraph;
                androidParagraph2.getClass();
                this.layoutSize = ConstraintsKt.m732constrain4WqzIAM(jM225useMinLinesConstrainereuUD3Qg$default, (((long) TextDelegateKt.ceilToIntPx(Math.min(androidParagraph2.paragraphIntrinsics.layoutIntrinsics.getMaxIntrinsicWidth(), androidParagraph2.getWidth()))) << 32) | (((long) TextDelegateKt.ceilToIntPx(androidParagraph2.getHeight())) & 4294967295L));
                if (this.overflow == 3 || (((int) (r12 >> 32)) >= androidParagraph2.getWidth() && ((int) (4294967295L & r12)) >= androidParagraph2.getHeight())) {
                    z = false;
                }
                this.didOverflow = z;
                this.prevConstraints = jM225useMinLinesConstrainereuUD3Qg$default;
            }
            return false;
        }
        ParagraphIntrinsics layoutDirection2 = setLayoutDirection(layoutDirection);
        long jM217finalConstraintstfFHcEY = LayoutUtilsKt.m217finalConstraintstfFHcEY(jM225useMinLinesConstrainereuUD3Qg$default, this.softWrap, this.overflow, layoutDirection2.getMaxIntrinsicWidth());
        boolean z3 = this.softWrap;
        int i = this.overflow;
        int i2 = this.maxLines;
        AndroidParagraph androidParagraph3 = new AndroidParagraph((AndroidParagraphIntrinsics) layoutDirection2, ((z3 || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i, jM217finalConstraintstfFHcEY);
        this.prevConstraints = jM225useMinLinesConstrainereuUD3Qg$default;
        this.layoutSize = ConstraintsKt.m732constrain4WqzIAM(jM225useMinLinesConstrainereuUD3Qg$default, (((long) TextDelegateKt.ceilToIntPx(androidParagraph3.getHeight())) & 4294967295L) | (((long) TextDelegateKt.ceilToIntPx(androidParagraph3.getWidth())) << 32));
        if (this.overflow != 3 && (((int) (r1 >> 32)) < androidParagraph3.getWidth() || ((int) (r1 & 4294967295L)) < androidParagraph3.getHeight())) {
            z2 = true;
        }
        this.didOverflow = z2;
        this.paragraph = androidParagraph3;
        return true;
    }

    public final void markDirty() {
        this.paragraph = null;
        this.paragraphIntrinsics = null;
        this.intrinsicsLayoutDirection = null;
        this.cachedIntrinsicHeightInputWidth = -1;
        this.cachedIntrinsicHeight = -1;
        this.prevConstraints = ConstraintsKt.createConstraints(0, 0, 0, 0);
        long j = 0;
        this.layoutSize = (j & 4294967295L) | (j << 32);
        this.didOverflow = false;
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
        } else if (density == null || this.lastDensity != jM215constructorimpl) {
            this.density = density;
            this.lastDensity = jM215constructorimpl;
            this.historyFlag = (this.historyFlag << 2) | 1;
            markDirty();
        }
    }

    public final ParagraphIntrinsics setLayoutDirection(LayoutDirection layoutDirection) {
        ParagraphIntrinsics androidParagraphIntrinsics = this.paragraphIntrinsics;
        if (androidParagraphIntrinsics == null || layoutDirection != this.intrinsicsLayoutDirection || androidParagraphIntrinsics.getHasStaleResolvedFonts()) {
            this.intrinsicsLayoutDirection = layoutDirection;
            String str = this.text;
            TextStyle textStyleResolveDefaults = TextStyleKt.resolveDefaults(this.style, layoutDirection);
            EmptyList emptyList = EmptyList.INSTANCE;
            Density density = this.density;
            density.getClass();
            androidParagraphIntrinsics = new AndroidParagraphIntrinsics(str, textStyleResolveDefaults, emptyList, emptyList, this.fontFamilyResolver, density);
        }
        this.paragraphIntrinsics = androidParagraphIntrinsics;
        return androidParagraphIntrinsics;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.paragraph != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) InlineDensity.m216toStringimpl(this.lastDensity));
        sb.append(", history=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.historyFlag, ", constraints=$)", sb);
    }
}
