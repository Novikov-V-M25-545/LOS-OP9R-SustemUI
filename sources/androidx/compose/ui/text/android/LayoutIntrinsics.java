package androidx.compose.ui.text.android;

import android.text.BoringLayout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;
import kotlin.jvm.internal.ArrayIterator;
import kotlin.jvm.internal.ArrayIteratorKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutIntrinsics {
    public BoringLayout.Metrics _boringMetrics;
    public CharSequence _charSequenceForIntrinsicWidth;
    public float _maxIntrinsicWidth;
    public float _minIntrinsicWidth;
    public boolean boringMetricsIsInit;
    public CharSequence charSequence;
    public int textDirectionHeuristic;
    public TextPaint textPaint;

    public final CharSequence getCharSequenceForIntrinsicWidth() {
        CharacterStyle[] characterStyleArr;
        CharSequence charSequence = this._charSequenceForIntrinsicWidth;
        if (charSequence == null) {
            charSequence = this.charSequence;
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (SpannedExtensions_androidKt.hasSpan(spanned, CharacterStyle.class) && (characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, charSequence.length(), CharacterStyle.class)) != null && characterStyleArr.length != 0) {
                    ArrayIterator it = ArrayIteratorKt.iterator(characterStyleArr);
                    SpannableString spannableString = null;
                    while (it.hasNext()) {
                        CharacterStyle characterStyle = (CharacterStyle) it.next();
                        if (!(characterStyle instanceof MetricAffectingSpan)) {
                            if (spannableString == null) {
                                spannableString = new SpannableString(charSequence);
                            }
                            spannableString.removeSpan(characterStyle);
                        }
                    }
                    if (spannableString != null) {
                        charSequence = spannableString;
                    }
                }
            }
            this._charSequenceForIntrinsicWidth = charSequence;
        }
        return charSequence;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float getMaxIntrinsicWidth() {
        /*
            r5 = this;
            float r0 = r5._maxIntrinsicWidth
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Lb
            float r5 = r5._maxIntrinsicWidth
            return r5
        Lb:
            boolean r0 = r5.boringMetricsIsInit
            if (r0 != 0) goto L23
            int r0 = r5.textDirectionHeuristic
            android.text.TextDirectionHeuristic r0 = androidx.compose.ui.text.android.TextLayout_androidKt.getTextDirectionHeuristic(r0)
            java.lang.CharSequence r1 = r5.charSequence
            android.text.TextPaint r2 = r5.textPaint
            r3 = 0
            r4 = 1
            android.text.BoringLayout$Metrics r0 = android.text.BoringLayout.isBoring(r1, r2, r0, r4, r3)
            r5._boringMetrics = r0
            r5.boringMetricsIsInit = r4
        L23:
            android.text.BoringLayout$Metrics r0 = r5._boringMetrics
            if (r0 == 0) goto L2a
            int r0 = r0.width
            goto L2b
        L2a:
            r0 = -1
        L2b:
            float r0 = (float) r0
            r1 = 0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 >= 0) goto L4a
            java.lang.CharSequence r0 = r5.getCharSequenceForIntrinsicWidth()
            int r0 = r0.length()
            java.lang.CharSequence r2 = r5.getCharSequenceForIntrinsicWidth()
            android.text.TextPaint r3 = r5.textPaint
            r4 = 0
            float r0 = android.text.Layout.getDesiredWidth(r2, r4, r0, r3)
            double r2 = (double) r0
            double r2 = java.lang.Math.ceil(r2)
            float r0 = (float) r2
        L4a:
            java.lang.CharSequence r2 = r5.charSequence
            android.text.TextPaint r3 = r5.textPaint
            int r4 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r4 != 0) goto L53
            goto L75
        L53:
            boolean r4 = r2 instanceof android.text.Spanned
            if (r4 == 0) goto L69
            android.text.Spanned r2 = (android.text.Spanned) r2
            java.lang.Class<androidx.compose.ui.text.android.style.LetterSpacingSpanPx> r4 = androidx.compose.ui.text.android.style.LetterSpacingSpanPx.class
            boolean r4 = androidx.compose.ui.text.android.SpannedExtensions_androidKt.hasSpan(r2, r4)
            if (r4 != 0) goto L72
            java.lang.Class<androidx.compose.ui.text.android.style.LetterSpacingSpanEm> r4 = androidx.compose.ui.text.android.style.LetterSpacingSpanEm.class
            boolean r2 = androidx.compose.ui.text.android.SpannedExtensions_androidKt.hasSpan(r2, r4)
            if (r2 != 0) goto L72
        L69:
            float r2 = r3.getLetterSpacing()
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 != 0) goto L72
            goto L75
        L72:
            r1 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 + r1
        L75:
            r5._maxIntrinsicWidth = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.android.LayoutIntrinsics.getMaxIntrinsicWidth():float");
    }
}
