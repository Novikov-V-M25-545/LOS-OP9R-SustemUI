package androidx.compose.ui.text;

import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import android.text.TextUtils;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.BrushKt$ShaderBrush$1;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.android.LayoutHelper;
import androidx.compose.ui.text.android.TextAndroidCanvas;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.android.TextLayout_androidKt;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import androidx.compose.ui.text.platform.AndroidMultiParagraphDraw_androidKt;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MultiParagraph {
    public final boolean didExceedMaxLines;
    public final float height;
    public final MultiParagraphIntrinsics intrinsics;
    public final int lineCount;
    public final int maxLines;
    public final List paragraphInfoList;
    public final List placeholderRects;
    public final float width;

    public MultiParagraph(MultiParagraphIntrinsics multiParagraphIntrinsics, long j, int i, int i2) {
        boolean z;
        int iM725getMaxHeightimpl;
        this.intrinsics = multiParagraphIntrinsics;
        this.maxLines = i;
        if (Constraints.m728getMinWidthimpl(j) != 0 || Constraints.m727getMinHeightimpl(j) != 0) {
            InlineClassHelperKt.throwIllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) multiParagraphIntrinsics.infoList;
        int size = arrayList2.size();
        float f = 0.0f;
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            ParagraphIntrinsicInfo paragraphIntrinsicInfo = (ParagraphIntrinsicInfo) arrayList2.get(i3);
            AndroidParagraphIntrinsics androidParagraphIntrinsics = paragraphIntrinsicInfo.intrinsics;
            int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(j);
            if (Constraints.m721getHasBoundedHeightimpl(j)) {
                iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j) - ((int) Math.ceil(f));
                if (iM725getMaxHeightimpl < 0) {
                    iM725getMaxHeightimpl = 0;
                }
            } else {
                iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j);
            }
            AndroidParagraph androidParagraph = new AndroidParagraph(androidParagraphIntrinsics, this.maxLines - i4, i2, ConstraintsKt.Constraints$default(0, iM726getMaxWidthimpl, 0, iM725getMaxHeightimpl, 5));
            float height = androidParagraph.getHeight() + f;
            TextLayout textLayout = androidParagraph.layout;
            int i5 = textLayout.lineCount + i4;
            int i6 = paragraphIntrinsicInfo.startIndex;
            int i7 = paragraphIntrinsicInfo.endIndex;
            ParagraphInfo paragraphInfo = new ParagraphInfo();
            paragraphInfo.paragraph = androidParagraph;
            paragraphInfo.startIndex = i6;
            paragraphInfo.endIndex = i7;
            paragraphInfo.startLineIndex = i4;
            paragraphInfo.endLineIndex = i5;
            paragraphInfo.top = f;
            paragraphInfo.bottom = height;
            VarHandle.storeStoreFence();
            arrayList.add(paragraphInfo);
            if (textLayout.didExceedMaxLines || (i5 == this.maxLines && i3 != CollectionsKt__CollectionsKt.getLastIndex(this.intrinsics.infoList))) {
                z = true;
                f = height;
                i4 = i5;
                break;
            } else {
                i3++;
                f = height;
                i4 = i5;
            }
        }
        z = false;
        this.height = f;
        this.lineCount = i4;
        this.didExceedMaxLines = z;
        this.paragraphInfoList = arrayList;
        this.width = Constraints.m726getMaxWidthimpl(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i8 = 0; i8 < size2; i8++) {
            ParagraphInfo paragraphInfo2 = (ParagraphInfo) arrayList.get(i8);
            List list = paragraphInfo2.paragraph.placeholderRects;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i9 = 0; i9 < size3; i9++) {
                Rect rect = (Rect) list.get(i9);
                arrayList4.add(rect != null ? paragraphInfo2.toGlobal(rect) : null);
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList4, arrayList3);
        }
        int size4 = arrayList3.size();
        List listPlus = arrayList3;
        if (size4 < this.intrinsics.placeholders.size()) {
            int size5 = this.intrinsics.placeholders.size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size5);
            for (int i10 = 0; i10 < size5; i10++) {
                arrayList5.add(null);
            }
            listPlus = CollectionsKt.plus((Iterable) arrayList5, (Collection) arrayList3);
        }
        this.placeholderRects = listPlus;
    }

    /* JADX INFO: renamed from: fillBoundingBoxes-8ffj60Q, reason: not valid java name */
    public final void m659fillBoundingBoxes8ffj60Q(long j, float[] fArr) {
        requireIndexInRange(TextRange.m679getMinimpl(j));
        requireIndexInRangeInclusiveEnd(TextRange.m678getMaximpl(j));
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = 0;
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        List list = this.paragraphInfoList;
        MultiParagraph$$ExternalSyntheticLambda0 multiParagraph$$ExternalSyntheticLambda0 = new MultiParagraph$$ExternalSyntheticLambda0();
        multiParagraph$$ExternalSyntheticLambda0.f$0 = j;
        multiParagraph$$ExternalSyntheticLambda0.f$1 = fArr;
        multiParagraph$$ExternalSyntheticLambda0.f$2 = ref$IntRef;
        multiParagraph$$ExternalSyntheticLambda0.f$3 = ref$FloatRef;
        VarHandle.storeStoreFence();
        MultiParagraphKt.m664findParagraphsByRangeSbBc2M(list, j, multiParagraph$$ExternalSyntheticLambda0);
    }

    public final float getLineBottom(int i) {
        requireLineIndexInRange(i);
        ParagraphInfo paragraphInfo = (ParagraphInfo) ((ArrayList) this.paragraphInfoList).get(MultiParagraphKt.findParagraphByLineIndex(i, this.paragraphInfoList));
        AndroidParagraph androidParagraph = paragraphInfo.paragraph;
        return androidParagraph.layout.getLineBottom(i - paragraphInfo.startLineIndex) + paragraphInfo.top;
    }

    public final int getLineEnd(int i, boolean z) {
        int lineEnd;
        requireLineIndexInRange(i);
        ParagraphInfo paragraphInfo = (ParagraphInfo) ((ArrayList) this.paragraphInfoList).get(MultiParagraphKt.findParagraphByLineIndex(i, this.paragraphInfoList));
        AndroidParagraph androidParagraph = paragraphInfo.paragraph;
        int i2 = i - paragraphInfo.startLineIndex;
        TextLayout textLayout = androidParagraph.layout;
        if (z) {
            Layout layout = textLayout.layout;
            TextAndroidCanvas textAndroidCanvas = TextLayout_androidKt.SharedTextAndroidCanvas;
            if (layout.getEllipsisCount(i2) <= 0 || textLayout.ellipsize != TextUtils.TruncateAt.END) {
                LayoutHelper layoutHelper = textLayout.getLayoutHelper();
                lineEnd = layoutHelper.lineEndToVisibleEnd(layoutHelper.layout.getLineEnd(i2), layoutHelper.layout.getLineStart(i2));
            } else {
                lineEnd = textLayout.layout.getEllipsisStart(i2) + textLayout.layout.getLineStart(i2);
            }
        } else {
            lineEnd = textLayout.getLineEnd(i2);
        }
        return lineEnd + paragraphInfo.startIndex;
    }

    public final int getLineForOffset(int i) {
        ParagraphInfo paragraphInfo = (ParagraphInfo) ((ArrayList) this.paragraphInfoList).get(i >= this.intrinsics.annotatedString.text.length() ? CollectionsKt__CollectionsKt.getLastIndex(this.paragraphInfoList) : i < 0 ? 0 : MultiParagraphKt.findParagraphByIndex(i, this.paragraphInfoList));
        return paragraphInfo.paragraph.layout.layout.getLineForOffset(paragraphInfo.toLocalIndex(i)) + paragraphInfo.startLineIndex;
    }

    public final int getLineForVerticalPosition(float f) {
        ParagraphInfo paragraphInfo = (ParagraphInfo) ((ArrayList) this.paragraphInfoList).get(MultiParagraphKt.findParagraphByY(this.paragraphInfoList, f));
        int i = paragraphInfo.endIndex - paragraphInfo.startIndex;
        int i2 = paragraphInfo.startLineIndex;
        if (i == 0) {
            return i2;
        }
        AndroidParagraph androidParagraph = paragraphInfo.paragraph;
        float f2 = f - paragraphInfo.top;
        TextLayout textLayout = androidParagraph.layout;
        return textLayout.layout.getLineForVertical(((int) f2) - textLayout.topPadding) + i2;
    }

    public final float getLineTop(int i) {
        requireLineIndexInRange(i);
        ParagraphInfo paragraphInfo = (ParagraphInfo) ((ArrayList) this.paragraphInfoList).get(MultiParagraphKt.findParagraphByLineIndex(i, this.paragraphInfoList));
        AndroidParagraph androidParagraph = paragraphInfo.paragraph;
        return androidParagraph.layout.getLineTop(i - paragraphInfo.startLineIndex) + paragraphInfo.top;
    }

    /* JADX INFO: renamed from: getOffsetForPosition-k-4lQ0M, reason: not valid java name */
    public final int m660getOffsetForPositionk4lQ0M(long j) {
        int i = (int) (j & 4294967295L);
        ParagraphInfo paragraphInfo = (ParagraphInfo) ((ArrayList) this.paragraphInfoList).get(MultiParagraphKt.findParagraphByY(this.paragraphInfoList, Float.intBitsToFloat(i)));
        int i2 = paragraphInfo.endIndex;
        int i3 = paragraphInfo.startIndex;
        if (i2 - i3 == 0) {
            return i3;
        }
        AndroidParagraph androidParagraph = paragraphInfo.paragraph;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i) - paragraphInfo.top)) & 4294967295L);
        TextLayout textLayout = androidParagraph.layout;
        int lineForVertical = textLayout.layout.getLineForVertical(((int) Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))) - textLayout.topPadding);
        return textLayout.layout.getOffsetForHorizontal(lineForVertical, (textLayout.getHorizontalPadding(lineForVertical) * (-1)) + Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))) + i3;
    }

    /* JADX INFO: renamed from: getRangeForRect-8-6BmAI, reason: not valid java name */
    public final long m661getRangeForRect86BmAI(Rect rect, int i, TextInclusionStrategy$Companion$$ExternalSyntheticLambda0 textInclusionStrategy$Companion$$ExternalSyntheticLambda0) {
        long jM665toGlobalxdX6G0;
        long j;
        int iFindParagraphByY = MultiParagraphKt.findParagraphByY(this.paragraphInfoList, rect.top);
        float f = ((ParagraphInfo) ((ArrayList) this.paragraphInfoList).get(iFindParagraphByY)).bottom;
        float f2 = rect.bottom;
        if (f >= f2 || iFindParagraphByY == CollectionsKt__CollectionsKt.getLastIndex(this.paragraphInfoList)) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) ((ArrayList) this.paragraphInfoList).get(iFindParagraphByY);
            return paragraphInfo.m665toGlobalxdX6G0(paragraphInfo.paragraph.m655getRangeForRect86BmAI(paragraphInfo.toLocal(rect), i, textInclusionStrategy$Companion$$ExternalSyntheticLambda0), true);
        }
        int iFindParagraphByY2 = MultiParagraphKt.findParagraphByY(this.paragraphInfoList, f2);
        long jM665toGlobalxdX6G02 = TextRange.Zero;
        while (true) {
            jM665toGlobalxdX6G0 = TextRange.Zero;
            if (!TextRange.m675equalsimpl0(jM665toGlobalxdX6G02, jM665toGlobalxdX6G0) || iFindParagraphByY > iFindParagraphByY2) {
                break;
            }
            ParagraphInfo paragraphInfo2 = (ParagraphInfo) ((ArrayList) this.paragraphInfoList).get(iFindParagraphByY);
            jM665toGlobalxdX6G02 = paragraphInfo2.m665toGlobalxdX6G0(paragraphInfo2.paragraph.m655getRangeForRect86BmAI(paragraphInfo2.toLocal(rect), i, textInclusionStrategy$Companion$$ExternalSyntheticLambda0), true);
            iFindParagraphByY++;
        }
        if (TextRange.m675equalsimpl0(jM665toGlobalxdX6G02, jM665toGlobalxdX6G0)) {
            return jM665toGlobalxdX6G0;
        }
        while (true) {
            j = TextRange.Zero;
            if (!TextRange.m675equalsimpl0(jM665toGlobalxdX6G0, j) || iFindParagraphByY > iFindParagraphByY2) {
                break;
            }
            ParagraphInfo paragraphInfo3 = (ParagraphInfo) ((ArrayList) this.paragraphInfoList).get(iFindParagraphByY2);
            jM665toGlobalxdX6G0 = paragraphInfo3.m665toGlobalxdX6G0(paragraphInfo3.paragraph.m655getRangeForRect86BmAI(paragraphInfo3.toLocal(rect), i, textInclusionStrategy$Companion$$ExternalSyntheticLambda0), true);
            iFindParagraphByY2--;
        }
        return TextRange.m675equalsimpl0(jM665toGlobalxdX6G0, j) ? jM665toGlobalxdX6G02 : TextRangeKt.TextRange((int) (jM665toGlobalxdX6G02 >> 32), (int) (4294967295L & jM665toGlobalxdX6G0));
    }

    /* JADX INFO: renamed from: paint-LG529CI, reason: not valid java name */
    public final void m662paintLG529CI(Canvas canvas, long j, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle) {
        canvas.save();
        ArrayList arrayList = (ArrayList) this.paragraphInfoList;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i);
            paragraphInfo.paragraph.m656paintLG529CI(canvas, j, shadow, textDecoration, drawStyle);
            canvas.translate(0.0f, paragraphInfo.paragraph.getHeight());
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: paint-hn5TExg, reason: not valid java name */
    public final void m663painthn5TExg(Canvas canvas, Brush brush, float f, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle) {
        canvas.save();
        if (((ArrayList) this.paragraphInfoList).size() <= 1 || (brush instanceof SolidColor)) {
            AndroidMultiParagraphDraw_androidKt.m700drawParagraphs7AXcY_I(this, canvas, brush, f, shadow, textDecoration, drawStyle);
        } else {
            if (!(brush instanceof ShaderBrush)) {
                throw new NoWhenBranchMatchedException();
            }
            ArrayList arrayList = (ArrayList) this.paragraphInfoList;
            int size = arrayList.size();
            float fMax = 0.0f;
            float height = 0.0f;
            for (int i = 0; i < size; i++) {
                ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i);
                height += paragraphInfo.paragraph.getHeight();
                fMax = Math.max(fMax, paragraphInfo.paragraph.getWidth());
            }
            Shader shaderMo432createShaderuvyYCjk = ((ShaderBrush) brush).mo432createShaderuvyYCjk((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(height)) & 4294967295L));
            Matrix matrix = new Matrix();
            shaderMo432createShaderuvyYCjk.getLocalMatrix(matrix);
            ArrayList arrayList2 = (ArrayList) this.paragraphInfoList;
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                AndroidParagraph androidParagraph = ((ParagraphInfo) arrayList2.get(i2)).paragraph;
                androidParagraph.m657painthn5TExg(canvas, new BrushKt$ShaderBrush$1(shaderMo432createShaderuvyYCjk), f, shadow, textDecoration, drawStyle);
                canvas.translate(0.0f, androidParagraph.getHeight());
                matrix.setTranslate(0.0f, -androidParagraph.getHeight());
                shaderMo432createShaderuvyYCjk.setLocalMatrix(matrix);
            }
        }
        canvas.restore();
    }

    public final void requireIndexInRange(int i) {
        boolean z = false;
        MultiParagraphIntrinsics multiParagraphIntrinsics = this.intrinsics;
        if (i >= 0 && i < multiParagraphIntrinsics.annotatedString.text.length()) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, "offset(", ") is out of bounds [0, ");
        sbM.append(multiParagraphIntrinsics.annotatedString.text.length());
        sbM.append(')');
        InlineClassHelperKt.throwIllegalArgumentException(sbM.toString());
    }

    public final void requireIndexInRangeInclusiveEnd(int i) {
        boolean z = false;
        MultiParagraphIntrinsics multiParagraphIntrinsics = this.intrinsics;
        if (i >= 0 && i <= multiParagraphIntrinsics.annotatedString.text.length()) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, "offset(", ") is out of bounds [0, ");
        sbM.append(multiParagraphIntrinsics.annotatedString.text.length());
        sbM.append(']');
        InlineClassHelperKt.throwIllegalArgumentException(sbM.toString());
    }

    public final void requireLineIndexInRange(int i) {
        boolean z = false;
        int i2 = this.lineCount;
        if (i >= 0 && i < i2) {
            z = true;
        }
        if (z) {
            return;
        }
        InlineClassHelperKt.throwIllegalArgumentException("lineIndex(" + i + ") is out of bounds [0, " + i2 + ')');
    }
}
