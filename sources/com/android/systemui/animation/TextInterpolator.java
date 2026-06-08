package com.android.systemui.animation;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontVariationAxis;
import android.graphics.text.PositionedGlyphs;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextShaper;
import android.util.MathUtils;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.internal.graphics.ColorUtils;
import com.android.systemui.animation.FontInterpolator;
import com.android.systemui.customization.clocks.TypefaceCache$getVariantCache$1;
import com.android.systemui.shared.clocks.AnimatableClockView$$ExternalSyntheticLambda0;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextInterpolator {
    public TextPaint basePaint;
    public FontInterpolator fontInterpolator;
    public final AnimatableClockView$$ExternalSyntheticLambda0 glyphFilter;
    public Layout layout;
    public float linearProgress;
    public List lines;
    public TextAnimatorListener listener;
    public float progress;
    public String shapedText;
    public TextPaint targetPaint;
    public Lazy tmpGlyph$delegate;
    public TextPaint tmpPaint;
    public Lazy tmpPaintForGlyph$delegate;
    public float[] tmpPositionArray;
    public TypefaceCache$getVariantCache$1 typefaceCache;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FontRun {
        public Font baseFont;
        public final int end;
        public final int start;
        public Font targetFont;

        public FontRun(int i, int i2, Font font, Font font2) {
            this.start = i;
            this.end = i2;
            this.baseFont = font;
            this.targetFont = font2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FontRun)) {
                return false;
            }
            FontRun fontRun = (FontRun) obj;
            return this.start == fontRun.start && this.end == fontRun.end && Intrinsics.areEqual(this.baseFont, fontRun.baseFont) && Intrinsics.areEqual(this.targetFont, fontRun.targetFont);
        }

        public final int hashCode() {
            return this.targetFont.hashCode() + ((this.baseFont.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.end, Integer.hashCode(this.start) * 31, 31)) * 31);
        }

        public final String toString() {
            Font font = this.baseFont;
            Font font2 = this.targetFont;
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.start, this.end, "FontRun(start=", ", end=", ", baseFont=");
            sbM.append(font);
            sbM.append(", targetFont=");
            sbM.append(font2);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Line {
        public List runs;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MutablePositionedGlyph {
        public int color;
        public float textSize;
        public float x;
        public float y;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Run {
        public float baseOffset;
        public float[] baseX;
        public float[] baseY;
        public List fontRuns;
        public int[] glyphIds;
        public float targetOffset;
        public float[] targetX;
        public float[] targetY;
    }

    /* JADX INFO: renamed from: com.android.systemui.animation.TextInterpolator$shapeText$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements TextShaper.GlyphsConsumer {
        public /* synthetic */ Layout $layout;
        public /* synthetic */ List $runs;

        @Override // android.text.TextShaper.GlyphsConsumer
        public final void accept(int i, int i2, PositionedGlyphs positionedGlyphs, TextPaint textPaint) {
            List list = this.$runs;
            String string = this.$layout.getText().subSequence(i, i2 + i).toString();
            ShapingRun shapingRun = new ShapingRun();
            shapingRun.text = string;
            shapingRun.glyphs = positionedGlyphs;
            VarHandle.storeStoreFence();
            list.add(shapingRun);
        }
    }

    public static void lerp(Paint paint, Paint paint2, float f, Paint paint3) {
        paint3.set(paint);
        paint3.setTextSize(MathUtils.lerp(paint.getTextSize(), paint2.getTextSize(), f));
        paint3.setColor(ColorUtils.blendARGB(paint.getColor(), paint2.getColor(), f));
        paint3.setStrokeWidth(MathUtils.lerp(paint.getStrokeWidth(), paint2.getStrokeWidth(), f));
    }

    public final void drawFontRun(Canvas canvas, Run run, FontRun fontRun, int i, Paint paint) throws IOException {
        float[] fArr = run.targetY;
        float[] fArr2 = run.baseY;
        float[] fArr3 = run.targetX;
        float[] fArr4 = run.baseX;
        int[] iArr = run.glyphIds;
        FontInterpolator fontInterpolator = this.fontInterpolator;
        Font font = fontRun.baseFont;
        int i2 = fontRun.end;
        Font fontLerp = fontInterpolator.lerp(font, fontRun.targetFont, this.progress, this.linearProgress);
        int i3 = 0;
        for (int i4 = fontRun.start; i4 < i2; i4++) {
            int i5 = i3 + 1;
            this.tmpPositionArray[i3] = MathUtils.lerp(fArr4[i4], fArr3[i4], this.progress);
            i3 += 2;
            this.tmpPositionArray[i5] = MathUtils.lerp(fArr2[i4], fArr[i4], this.progress);
        }
        int i6 = fontRun.start;
        canvas.drawGlyphs(iArr, i6, this.tmpPositionArray, 0, i2 - i6, fontLerp, paint);
    }

    public final MutablePositionedGlyph getTmpGlyph() {
        return (MutablePositionedGlyph) this.tmpGlyph$delegate.getValue();
    }

    public final void onTargetPaintModified() {
        updatePositionsAndFonts(shapeText(this.layout, this.targetPaint), false);
        TextAnimatorListener textAnimatorListener = this.listener;
        if (textAnimatorListener != null) {
            textAnimatorListener.onPaintModified();
        }
    }

    public final float populateGlyphPositions(Layout layout, PositionedGlyphs positionedGlyphs, String str, float[] fArr, float[] fArr2) {
        TextAnimatorListener textAnimatorListener = this.listener;
        boolean zIsRtl = layout.getTextDirectionHeuristic().isRtl(str, 0, str.length());
        IntProgression intProgressionUntil = RangesKt.until(0, positionedGlyphs.glyphCount());
        if (zIsRtl) {
            intProgressionUntil = new IntProgression(intProgressionUntil.last, intProgressionUntil.first, -intProgressionUntil.step);
        }
        int i = zIsRtl ? -1 : 1;
        int i2 = intProgressionUntil.first;
        int i3 = intProgressionUntil.last;
        int i4 = intProgressionUntil.step;
        if ((i4 > 0 && i2 <= i3) || (i4 < 0 && i3 <= i2)) {
            while (true) {
                fArr[i2] = (0.0f * i) + positionedGlyphs.getGlyphX(i2);
                fArr2[i2] = positionedGlyphs.getGlyphY(i2);
                if (!intProgressionUntil.isEmpty()) {
                    if (i2 != intProgressionUntil.last) {
                        positionedGlyphs.getFont(i2);
                        int i5 = i2 + 1;
                        if (i5 < positionedGlyphs.glyphCount()) {
                            positionedGlyphs.getGlyphX(i5);
                        } else if (!zIsRtl) {
                            positionedGlyphs.getAdvance();
                        }
                        if (textAnimatorListener != null) {
                            str.charAt(i2);
                        }
                    }
                    if (i2 == i3) {
                        break;
                    }
                    i2 += i4;
                } else {
                    throw new NoSuchElementException("Progression " + intProgressionUntil + " is empty.");
                }
            }
        }
        if (textAnimatorListener != null) {
            positionedGlyphs.getAdvance();
        }
        return positionedGlyphs.getOffsetX();
    }

    public final void rebase() {
        TextAnimatorListener textAnimatorListener = this.listener;
        float f = this.progress;
        if (f == 0.0f) {
            if (textAnimatorListener != null) {
                textAnimatorListener.onRebased();
                return;
            }
            return;
        }
        if (f == 1.0f) {
            this.basePaint.set(this.targetPaint);
        } else {
            lerp(this.basePaint, this.targetPaint, f, this.tmpPaint);
            this.basePaint.set(this.tmpPaint);
        }
        Iterator it = this.lines.iterator();
        while (it.hasNext()) {
            for (Run run : ((Line) it.next()).runs) {
                int length = run.baseX.length;
                for (int i = 0; i < length; i++) {
                    float[] fArr = run.baseX;
                    fArr[i] = MathUtils.lerp(fArr[i], run.targetX[i], this.progress);
                    float[] fArr2 = run.baseY;
                    fArr2[i] = MathUtils.lerp(fArr2[i], run.targetY[i], this.progress);
                    run.baseOffset = MathUtils.lerp(run.baseOffset, run.targetOffset, this.progress);
                }
                for (FontRun fontRun : run.fontRuns) {
                    Font fontLerp = this.fontInterpolator.lerp(fontRun.baseFont, fontRun.targetFont, this.progress, this.linearProgress);
                    fontRun.baseFont = fontLerp;
                    this.basePaint.setTypeface(this.typefaceCache.getTypefaceForVariant(FontVariationAxis.toFontVariationSettings(fontLerp.getAxes())));
                }
            }
        }
        if (textAnimatorListener != null) {
            textAnimatorListener.onRebased();
        }
        this.linearProgress = 0.0f;
        this.progress = 0.0f;
    }

    public final void shapeText(Layout layout) {
        float f;
        float[] fArr;
        float[] fArr2;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        ShapingRun shapingRun;
        TextInterpolator textInterpolator = this;
        ShapingResult shapingResultShapeText = textInterpolator.shapeText(layout, textInterpolator.basePaint);
        ShapingResult shapingResultShapeText2 = textInterpolator.shapeText(layout, textInterpolator.targetPaint);
        if (((ArrayList) shapingResultShapeText.lines).size() != ((ArrayList) shapingResultShapeText2.lines).size()) {
            throw new IllegalArgumentException("The new layout result has different line count.");
        }
        List list = shapingResultShapeText.lines;
        List list2 = shapingResultShapeText2.lines;
        Iterator it2 = list.iterator();
        Iterator it3 = list2.iterator();
        int i = 10;
        ArrayList arrayList3 = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10), CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10)));
        int i2 = 0;
        while (it2.hasNext() && it3.hasNext()) {
            Object next = it2.next();
            List list3 = (List) it3.next();
            List list4 = (List) next;
            Iterator it4 = list4.iterator();
            Iterator it5 = list3.iterator();
            ArrayList arrayList4 = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, i), CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, i)));
            int iMax = i2;
            while (it4.hasNext() && it5.hasNext()) {
                Object next2 = it4.next();
                ShapingRun shapingRun2 = (ShapingRun) it5.next();
                ShapingRun shapingRun3 = (ShapingRun) next2;
                if (shapingRun3.glyphs.glyphCount() != shapingRun2.glyphs.glyphCount()) {
                    throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(textInterpolator.lines.size(), "Inconsistent glyph count at line ").toString());
                }
                int iGlyphCount = shapingRun3.glyphs.glyphCount();
                int[] iArr = new int[iGlyphCount];
                for (int i3 = 0; i3 < iGlyphCount; i3++) {
                    int glyphId = shapingRun3.glyphs.getGlyphId(i3);
                    if (glyphId != shapingRun2.glyphs.getGlyphId(i3)) {
                        throw new IllegalArgumentException(TextFieldBuffer$$ExternalSyntheticOutline0.m("Inconsistent glyph ID at ", i3, textInterpolator.lines.size(), " in line ").toString());
                    }
                    iArr[i3] = glyphId;
                }
                float[] fArr3 = new float[iGlyphCount];
                float[] fArr4 = new float[iGlyphCount];
                ShapingRun shapingRun4 = shapingRun3;
                ShapingResult shapingResult = shapingResultShapeText;
                Iterator it6 = it2;
                ShapingRun shapingRun5 = shapingRun2;
                float fPopulateGlyphPositions = textInterpolator.populateGlyphPositions(shapingResultShapeText.layout, shapingRun3.glyphs, shapingRun3.text, fArr3, fArr4);
                float[] fArr5 = new float[iGlyphCount];
                float[] fArr6 = new float[iGlyphCount];
                Iterator it7 = it3;
                Iterator it8 = it4;
                ShapingResult shapingResult2 = shapingResultShapeText2;
                float fPopulateGlyphPositions2 = populateGlyphPositions(shapingResultShapeText2.layout, shapingRun5.glyphs, shapingRun5.text, fArr5, fArr6);
                ArrayList arrayList5 = new ArrayList();
                if (iGlyphCount != 0) {
                    it = it5;
                    Font font = shapingRun4.glyphs.getFont(0);
                    arrayList = arrayList3;
                    Font font2 = shapingRun5.glyphs.getFont(0);
                    boolean z = FontInterpolator.DEBUG;
                    if (!FontInterpolator.Companion.canInterpolate(font, font2)) {
                        throw new IllegalArgumentException(("Cannot interpolate font at 0 (" + font + " vs " + font2 + ")").toString());
                    }
                    fArr = fArr5;
                    fArr2 = fArr6;
                    int i4 = 1;
                    int i5 = 0;
                    arrayList2 = arrayList4;
                    int i6 = iMax;
                    while (i4 < iGlyphCount) {
                        float f2 = fPopulateGlyphPositions2;
                        Font font3 = shapingRun4.glyphs.getFont(i4);
                        ShapingRun shapingRun6 = shapingRun4;
                        Font font4 = shapingRun5.glyphs.getFont(i4);
                        if (font == font3) {
                            shapingRun = shapingRun5;
                            if (font2 != font4) {
                                throw new IllegalArgumentException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i4, "Base font is unchanged at ", " but target font has changed.").toString());
                            }
                        } else {
                            if (font2 == font4) {
                                throw new IllegalArgumentException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i4, "Base font has changed at ", " but target font is unchanged.").toString());
                            }
                            shapingRun = shapingRun5;
                            arrayList5.add(new FontRun(i5, i4, font, font2));
                            int iMax2 = Math.max(i6, i4 - i5);
                            boolean z2 = FontInterpolator.DEBUG;
                            if (!FontInterpolator.Companion.canInterpolate(font3, font4)) {
                                throw new IllegalArgumentException(("Cannot interpolate font at " + i4 + " (" + font3 + " vs " + font4 + ")").toString());
                            }
                            i6 = iMax2;
                            i5 = i4;
                            font2 = font4;
                            font = font3;
                        }
                        i4++;
                        fPopulateGlyphPositions2 = f2;
                        shapingRun4 = shapingRun6;
                        shapingRun5 = shapingRun;
                    }
                    f = fPopulateGlyphPositions2;
                    arrayList5.add(new FontRun(i5, iGlyphCount, font, font2));
                    iMax = Math.max(i6, iGlyphCount - i5);
                } else {
                    f = fPopulateGlyphPositions2;
                    fArr = fArr5;
                    fArr2 = fArr6;
                    arrayList = arrayList3;
                    it = it5;
                    arrayList2 = arrayList4;
                }
                Run run = new Run();
                run.glyphIds = iArr;
                run.baseOffset = fPopulateGlyphPositions;
                run.baseX = fArr3;
                run.baseY = fArr4;
                run.targetOffset = f;
                run.targetX = fArr;
                run.targetY = fArr2;
                run.fontRuns = arrayList5;
                VarHandle.storeStoreFence();
                ArrayList arrayList6 = arrayList2;
                arrayList6.add(run);
                textInterpolator = this;
                arrayList4 = arrayList6;
                arrayList3 = arrayList;
                shapingResultShapeText = shapingResult;
                it2 = it6;
                it3 = it7;
                it4 = it8;
                shapingResultShapeText2 = shapingResult2;
                it5 = it;
            }
            ArrayList arrayList7 = arrayList3;
            Line line = new Line();
            line.runs = arrayList4;
            VarHandle.storeStoreFence();
            arrayList7.add(line);
            arrayList3 = arrayList7;
            i2 = iMax;
            shapingResultShapeText = shapingResultShapeText;
            it2 = it2;
            it3 = it3;
            shapingResultShapeText2 = shapingResultShapeText2;
            i = 10;
        }
        textInterpolator.lines = arrayList3;
        int i7 = i2 * 2;
        if (textInterpolator.tmpPositionArray.length < i7) {
            textInterpolator.tmpPositionArray = new float[i7];
        }
    }

    public final void updatePositionsAndFonts(ShapingResult shapingResult, boolean z) {
        if (((ArrayList) shapingResult.lines).size() != this.lines.size()) {
            throw new IllegalStateException("The new layout result has different line count.");
        }
        List list = this.lines;
        List list2 = shapingResult.lines;
        Iterator it = list.iterator();
        Iterator it2 = list2.iterator();
        int i = 10;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10), CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            List list3 = (List) it2.next();
            List list4 = ((Line) next).runs;
            Iterator it3 = list4.iterator();
            Iterator it4 = list3.iterator();
            ArrayList arrayList2 = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, i), CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, i)));
            while (it3.hasNext() && it4.hasNext()) {
                Object next2 = it3.next();
                ShapingRun shapingRun = (ShapingRun) it4.next();
                Run run = (Run) next2;
                if (shapingRun.glyphs.glyphCount() != run.glyphIds.length) {
                    throw new IllegalArgumentException("The new layout has different glyph count.");
                }
                Iterator it5 = run.fontRuns.iterator();
                while (it5.hasNext()) {
                    FontRun fontRun = (FontRun) it5.next();
                    PositionedGlyphs positionedGlyphs = shapingRun.glyphs;
                    int i2 = fontRun.start;
                    Font font = positionedGlyphs.getFont(i2);
                    int i3 = fontRun.end;
                    int i4 = i2;
                    while (i4 < i3) {
                        Iterator it6 = it5;
                        if (shapingRun.glyphs.getGlyphId(i2) != run.glyphIds[i2]) {
                            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i2, "The new layout has different glyph ID at ").toString());
                        }
                        if (font != shapingRun.glyphs.getFont(i4)) {
                            throw new IllegalArgumentException(("The new layout has different font run. " + font + " vs " + shapingRun.glyphs.getFont(i4) + " at " + i4).toString());
                        }
                        i4++;
                        it5 = it6;
                    }
                    Iterator it7 = it5;
                    boolean z2 = FontInterpolator.DEBUG;
                    if (!FontInterpolator.Companion.canInterpolate(font, fontRun.baseFont)) {
                        throw new IllegalArgumentException(("New font cannot be interpolated with existing font. " + font + ", " + fontRun.baseFont).toString());
                    }
                    if (z) {
                        fontRun.baseFont = font;
                    } else {
                        fontRun.targetFont = font;
                    }
                    it5 = it7;
                }
                if (z) {
                    run.baseOffset = populateGlyphPositions(shapingResult.layout, shapingRun.glyphs, shapingRun.text, run.baseX, run.baseY);
                } else {
                    run.targetOffset = populateGlyphPositions(shapingResult.layout, shapingRun.glyphs, shapingRun.text, run.targetX, run.targetY);
                }
                arrayList2.add(Unit.INSTANCE);
            }
            arrayList.add(arrayList2);
            i = 10;
        }
    }

    public final ShapingResult shapeText(Layout layout, TextPaint textPaint) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        int lineCount = layout.getLineCount();
        int i = 0;
        while (i < lineCount) {
            int lineStart = layout.getLineStart(i);
            int lineEnd = layout.getLineEnd(i);
            int i2 = lineEnd - lineStart;
            int i3 = (lineStart + i2) - 1;
            if (i3 > lineStart && i3 < layout.getText().length() && layout.getText().charAt(i3) == '\n') {
                i2--;
            }
            int i4 = i2;
            ArrayList arrayList2 = new ArrayList();
            CharSequence text = layout.getText();
            TextDirectionHeuristic textDirectionHeuristic = layout.getTextDirectionHeuristic();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.$runs = arrayList2;
            anonymousClass3.$layout = layout;
            VarHandle.storeStoreFence();
            TextPaint textPaint2 = textPaint;
            TextShaper.shapeText(text, lineStart, i4, textDirectionHeuristic, textPaint2, anonymousClass3);
            arrayList.add(arrayList2);
            if (i > 0) {
                sb.append("\n");
            }
            sb.append(layout.getText().subSequence(lineStart, lineEnd).toString());
            i++;
            textPaint = textPaint2;
        }
        this.shapedText = sb.toString();
        ShapingResult shapingResult = new ShapingResult();
        shapingResult.lines = arrayList;
        shapingResult.layout = layout;
        VarHandle.storeStoreFence();
        return shapingResult;
    }
}
