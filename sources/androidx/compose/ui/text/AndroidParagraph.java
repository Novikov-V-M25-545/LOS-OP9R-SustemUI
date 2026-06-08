package androidx.compose.ui.text;

import android.graphics.RectF;
import android.text.GraphemeClusterSegmentFinder;
import android.text.Layout;
import android.text.SegmentFinder;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.android.AndroidLayoutApi34$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.android.TextAndroidCanvas;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.android.TextLayout_androidKt;
import androidx.compose.ui.text.android.selection.WordIterator;
import androidx.compose.ui.text.android.selection.WordSegmentFinder;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.text.platform.AndroidTextPaint;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidParagraph {
    public final CharSequence charSequence;
    public final long constraints;
    public final TextLayout layout;
    public final int maxLines;
    public final AndroidParagraphIntrinsics paragraphIntrinsics;
    public final List placeholderRects;

    /* JADX WARN: Removed duplicated region for block: B:116:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AndroidParagraph(androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r18, int r19, int r20, long r21) {
        /*
            Method dump skipped, instruction units count: 842
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.AndroidParagraph.<init>(androidx.compose.ui.text.platform.AndroidParagraphIntrinsics, int, int, long):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0198  */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [android.graphics.Paint$FontMetricsInt] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.compose.ui.text.android.TextLayout constructTextLayout$default(androidx.compose.ui.text.AndroidParagraph r31, int r32, int r33, android.text.TextUtils.TruncateAt r34, int r35, int r36, int r37, int r38, int r39) {
        /*
            Method dump skipped, instruction units count: 783
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.AndroidParagraph.constructTextLayout$default(androidx.compose.ui.text.AndroidParagraph, int, int, android.text.TextUtils$TruncateAt, int, int, int, int, int):androidx.compose.ui.text.android.TextLayout");
    }

    public final float getHeight() {
        return this.layout.getHeight();
    }

    /* JADX INFO: renamed from: getRangeForRect-8-6BmAI, reason: not valid java name */
    public final long m655getRangeForRect86BmAI(Rect rect, int i, TextInclusionStrategy$Companion$$ExternalSyntheticLambda0 textInclusionStrategy$Companion$$ExternalSyntheticLambda0) {
        SegmentFinder graphemeClusterSegmentFinder;
        RectF androidRectF = RectHelper_androidKt.toAndroidRectF(rect);
        boolean z = i != 0 && i == 1;
        AndroidParagraph$$ExternalSyntheticLambda0 androidParagraph$$ExternalSyntheticLambda0 = new AndroidParagraph$$ExternalSyntheticLambda0();
        androidParagraph$$ExternalSyntheticLambda0.f$0 = textInclusionStrategy$Companion$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        TextLayout textLayout = this.layout;
        if (z) {
            CharSequence text = textLayout.layout.getText();
            WordIterator wordIterator = textLayout.getWordIterator();
            final WordSegmentFinder wordSegmentFinder = new WordSegmentFinder();
            wordSegmentFinder.text = text;
            wordSegmentFinder.wordIterator = wordIterator;
            VarHandle.storeStoreFence();
            graphemeClusterSegmentFinder = new SegmentFinder() { // from class: androidx.compose.ui.text.android.selection.Api34SegmentFinder$toAndroidSegmentFinder$1
                @Override // android.text.SegmentFinder
                public final int nextEndBoundary(int i2) {
                    WordSegmentFinder wordSegmentFinder2 = wordSegmentFinder;
                    do {
                        i2 = wordSegmentFinder2.wordIterator.nextBoundary(i2);
                        if (i2 == -1) {
                            return -1;
                        }
                    } while (Character.isWhitespace(wordSegmentFinder2.text.charAt(i2 - 1)));
                    return i2;
                }

                @Override // android.text.SegmentFinder
                public final int nextStartBoundary(int i2) {
                    WordSegmentFinder wordSegmentFinder2 = wordSegmentFinder;
                    do {
                        i2 = wordSegmentFinder2.wordIterator.nextBoundary(i2);
                        if (i2 == -1 || i2 == wordSegmentFinder2.text.length()) {
                            return -1;
                        }
                    } while (Character.isWhitespace(wordSegmentFinder2.text.charAt(i2)));
                    return i2;
                }

                @Override // android.text.SegmentFinder
                public final int previousEndBoundary(int i2) {
                    WordSegmentFinder wordSegmentFinder2 = wordSegmentFinder;
                    do {
                        i2 = wordSegmentFinder2.wordIterator.prevBoundary(i2);
                        if (i2 == -1 || i2 == 0) {
                            return -1;
                        }
                    } while (Character.isWhitespace(wordSegmentFinder2.text.charAt(i2 - 1)));
                    return i2;
                }

                @Override // android.text.SegmentFinder
                public final int previousStartBoundary(int i2) {
                    WordSegmentFinder wordSegmentFinder2 = wordSegmentFinder;
                    do {
                        i2 = wordSegmentFinder2.wordIterator.prevBoundary(i2);
                        if (i2 == -1) {
                            return -1;
                        }
                    } while (Character.isWhitespace(wordSegmentFinder2.text.charAt(i2)));
                    return i2;
                }
            };
        } else {
            textLayout.getClass();
            graphemeClusterSegmentFinder = new GraphemeClusterSegmentFinder(textLayout.layout.getText(), textLayout.textPaint);
        }
        Layout layout = textLayout.layout;
        AndroidLayoutApi34$$ExternalSyntheticLambda0 androidLayoutApi34$$ExternalSyntheticLambda0 = new AndroidLayoutApi34$$ExternalSyntheticLambda0();
        androidLayoutApi34$$ExternalSyntheticLambda0.f$0 = androidParagraph$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        int[] rangeForRect = layout.getRangeForRect(androidRectF, graphemeClusterSegmentFinder, androidLayoutApi34$$ExternalSyntheticLambda0);
        return rangeForRect == null ? TextRange.Zero : TextRangeKt.TextRange(rangeForRect[0], rangeForRect[1]);
    }

    public final float getWidth() {
        return Constraints.m726getMaxWidthimpl(this.constraints);
    }

    public final void paint(Canvas canvas) {
        android.graphics.Canvas canvas2 = AndroidCanvas_androidKt.EmptyCanvas;
        android.graphics.Canvas canvas3 = ((AndroidCanvas) canvas).internalCanvas;
        TextLayout textLayout = this.layout;
        if (textLayout.didExceedMaxLines) {
            canvas3.save();
            canvas3.clipRect(0.0f, 0.0f, getWidth(), getHeight());
        }
        int i = textLayout.topPadding;
        if (canvas3.getClipBounds(textLayout.rect)) {
            if (i != 0) {
                canvas3.translate(0.0f, i);
            }
            TextAndroidCanvas textAndroidCanvas = TextLayout_androidKt.SharedTextAndroidCanvas;
            textAndroidCanvas.nativeCanvas = canvas3;
            textLayout.layout.draw(textAndroidCanvas);
            if (i != 0) {
                canvas3.translate(0.0f, (-1) * i);
            }
        }
        if (textLayout.didExceedMaxLines) {
            canvas3.restore();
        }
    }

    /* JADX INFO: renamed from: paint-LG529CI, reason: not valid java name */
    public final void m656paintLG529CI(Canvas canvas, long j, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle) {
        AndroidTextPaint androidTextPaint = this.paragraphIntrinsics.textPaint;
        int i = androidTextPaint.backingBlendMode;
        androidTextPaint.m703setColor8_81llA(j);
        androidTextPaint.setShadow(shadow);
        androidTextPaint.setTextDecoration(textDecoration);
        androidTextPaint.setDrawStyle(drawStyle);
        androidTextPaint.m701setBlendModes9anfk8(3);
        paint(canvas);
        androidTextPaint.m701setBlendModes9anfk8(i);
    }

    /* JADX INFO: renamed from: paint-hn5TExg, reason: not valid java name */
    public final void m657painthn5TExg(Canvas canvas, Brush brush, float f, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle) {
        AndroidTextPaint androidTextPaint = this.paragraphIntrinsics.textPaint;
        int i = androidTextPaint.backingBlendMode;
        float width = getWidth();
        androidTextPaint.m702setBrush12SF9DM(brush, (((long) Float.floatToRawIntBits(getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32), f);
        androidTextPaint.setShadow(shadow);
        androidTextPaint.setTextDecoration(textDecoration);
        androidTextPaint.setDrawStyle(drawStyle);
        androidTextPaint.m701setBlendModes9anfk8(3);
        paint(canvas);
        androidTextPaint.m701setBlendModes9anfk8(i);
    }
}
