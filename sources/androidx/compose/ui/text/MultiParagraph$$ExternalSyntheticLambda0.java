package androidx.compose.ui.text;

import androidx.compose.ui.text.android.HorizontalPositionCache;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MultiParagraph$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ long f$0;
    public /* synthetic */ float[] f$1;
    public /* synthetic */ Ref$IntRef f$2;
    public /* synthetic */ Ref$FloatRef f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j;
        float[] fArr;
        boolean z;
        boolean z2;
        float f;
        float f2;
        long j2 = this.f$0;
        float[] fArr2 = this.f$1;
        Ref$IntRef ref$IntRef = this.f$2;
        Ref$FloatRef ref$FloatRef = this.f$3;
        ParagraphInfo paragraphInfo = (ParagraphInfo) obj;
        int i = paragraphInfo.startIndex;
        AndroidParagraph androidParagraph = paragraphInfo.paragraph;
        int iM678getMaximpl = paragraphInfo.endIndex;
        int iM679getMinimpl = i > TextRange.m679getMinimpl(j2) ? paragraphInfo.startIndex : TextRange.m679getMinimpl(j2);
        if (iM678getMaximpl >= TextRange.m678getMaximpl(j2)) {
            iM678getMaximpl = TextRange.m678getMaximpl(j2);
        }
        long jTextRange = TextRangeKt.TextRange(paragraphInfo.toLocalIndex(iM679getMinimpl), paragraphInfo.toLocalIndex(iM678getMaximpl));
        int i2 = ref$IntRef.element;
        TextLayout textLayout = androidParagraph.layout;
        int iM679getMinimpl2 = TextRange.m679getMinimpl(jTextRange);
        int iM678getMaximpl2 = TextRange.m678getMaximpl(jTextRange);
        int length = textLayout.layout.getText().length();
        if (iM679getMinimpl2 < 0) {
            InlineClassHelperKt.throwIllegalArgumentException("startOffset must be > 0");
        }
        if (iM679getMinimpl2 >= length) {
            InlineClassHelperKt.throwIllegalArgumentException("startOffset must be less than text length");
        }
        if (iM678getMaximpl2 <= iM679getMinimpl2) {
            InlineClassHelperKt.throwIllegalArgumentException("endOffset must be greater than startOffset");
        }
        if (iM678getMaximpl2 > length) {
            InlineClassHelperKt.throwIllegalArgumentException("endOffset must be smaller or equal to text length");
        }
        if (fArr2.length - i2 < (iM678getMaximpl2 - iM679getMinimpl2) * 4) {
            InlineClassHelperKt.throwIllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
        }
        int lineForOffset = textLayout.layout.getLineForOffset(iM679getMinimpl2);
        int lineForOffset2 = textLayout.layout.getLineForOffset(iM678getMaximpl2 - 1);
        HorizontalPositionCache horizontalPositionCache = new HorizontalPositionCache();
        horizontalPositionCache.layout = textLayout;
        horizontalPositionCache.cachedKey = -1;
        VarHandle.storeStoreFence();
        if (lineForOffset <= lineForOffset2) {
            while (true) {
                int lineStart = textLayout.layout.getLineStart(lineForOffset);
                int lineEnd = textLayout.getLineEnd(lineForOffset);
                int iMax = Math.max(iM679getMinimpl2, lineStart);
                int iMin = Math.min(iM678getMaximpl2, lineEnd);
                float lineTop = textLayout.getLineTop(lineForOffset);
                float lineBottom = textLayout.getLineBottom(lineForOffset);
                j = jTextRange;
                fArr = fArr2;
                boolean z3 = false;
                boolean z4 = textLayout.layout.getParagraphDirection(lineForOffset) == 1;
                while (iMax < iMin) {
                    boolean zIsRtlCharAt = textLayout.layout.isRtlCharAt(iMax);
                    if (!z4 || zIsRtlCharAt) {
                        z = z4;
                        z2 = true;
                        if (z && zIsRtlCharAt) {
                            z3 = false;
                            f = horizontalPositionCache.get(iMax, false, false, false);
                            f2 = horizontalPositionCache.get(iMax + 1, true, true, false);
                        } else {
                            z3 = false;
                            if (z || !zIsRtlCharAt) {
                                float f3 = horizontalPositionCache.get(iMax, false, false, false);
                                f = horizontalPositionCache.get(iMax + 1, true, true, false);
                                f2 = f3;
                            } else {
                                f = horizontalPositionCache.get(iMax, false, false, true);
                                f2 = horizontalPositionCache.get(iMax + 1, true, true, true);
                            }
                        }
                        fArr[i2] = f2;
                        fArr[i2 + 1] = lineTop;
                        fArr[i2 + 2] = f;
                        fArr[i2 + 3] = lineBottom;
                        i2 += 4;
                        iMax++;
                        z4 = z;
                    } else {
                        z = z4;
                        z2 = true;
                        f2 = horizontalPositionCache.get(iMax, z3, z3, true);
                        f = horizontalPositionCache.get(iMax + 1, true, true, true);
                    }
                    z3 = false;
                    fArr[i2] = f2;
                    fArr[i2 + 1] = lineTop;
                    fArr[i2 + 2] = f;
                    fArr[i2 + 3] = lineBottom;
                    i2 += 4;
                    iMax++;
                    z4 = z;
                }
                if (lineForOffset == lineForOffset2) {
                    break;
                }
                lineForOffset++;
                jTextRange = j;
                fArr2 = fArr;
            }
        } else {
            j = jTextRange;
            fArr = fArr2;
        }
        int iM677getLengthimpl = (TextRange.m677getLengthimpl(j) * 4) + ref$IntRef.element;
        for (int i3 = ref$IntRef.element; i3 < iM677getLengthimpl; i3 += 4) {
            int i4 = i3 + 1;
            float f4 = fArr[i4];
            float f5 = ref$FloatRef.element;
            fArr[i4] = f4 + f5;
            int i5 = i3 + 3;
            fArr[i5] = fArr[i5] + f5;
        }
        ref$IntRef.element = iM677getLengthimpl;
        ref$FloatRef.element = androidParagraph.getHeight() + ref$FloatRef.element;
        return Unit.INSTANCE;
    }
}
