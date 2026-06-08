package androidx.compose.foundation.text;

import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BasicTextKt {
    /* JADX WARN: Removed duplicated region for block: B:123:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0265  */
    /* JADX INFO: renamed from: BasicText-CL7eQgs, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m185BasicTextCL7eQgs(androidx.compose.ui.text.AnnotatedString r21, androidx.compose.ui.Modifier r22, androidx.compose.ui.text.TextStyle r23, kotlin.jvm.functions.Function1 r24, int r25, boolean r26, int r27, int r28, java.util.Map r29, androidx.compose.runtime.Composer r30, int r31, int r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 776
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.BasicTextKt.m185BasicTextCL7eQgs(androidx.compose.ui.text.AnnotatedString, androidx.compose.ui.Modifier, androidx.compose.ui.text.TextStyle, kotlin.jvm.functions.Function1, int, boolean, int, int, java.util.Map, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01f2 A[Catch: RejectedExecutionException -> 0x024d, TryCatch #0 {RejectedExecutionException -> 0x024d, blocks: (B:148:0x01ec, B:154:0x01fa, B:156:0x020c, B:162:0x0219, B:164:0x022b, B:167:0x0248, B:166:0x0233, B:158:0x0212, B:150:0x01f2), top: B:203:0x01ec }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0233 A[Catch: RejectedExecutionException -> 0x024d, TryCatch #0 {RejectedExecutionException -> 0x024d, blocks: (B:148:0x01ec, B:154:0x01fa, B:156:0x020c, B:162:0x0219, B:164:0x022b, B:167:0x0248, B:166:0x0233, B:158:0x0212, B:150:0x01f2), top: B:203:0x01ec }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:205:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010c A[PHI: r21
  0x010c: PHI (r21v15 int) = (r21v4 int), (r21v10 int), (r21v11 int) binds: [B:93:0x010a, B:103:0x0127, B:102:0x0124] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010f  */
    /* JADX INFO: renamed from: BasicText-RWo7tUw, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m186BasicTextRWo7tUw(java.lang.String r24, androidx.compose.ui.Modifier r25, androidx.compose.ui.text.TextStyle r26, kotlin.jvm.functions.Function1 r27, int r28, boolean r29, int r30, int r31, androidx.compose.ui.graphics.ColorProducer r32, androidx.compose.foundation.text.AutoSizeStepBased r33, androidx.compose.runtime.Composer r34, int r35, int r36) {
        /*
            Method dump skipped, instruction units count: 889
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.BasicTextKt.m186BasicTextRWo7tUw(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.ui.text.TextStyle, kotlin.jvm.functions.Function1, int, boolean, int, int, androidx.compose.ui.graphics.ColorProducer, androidx.compose.foundation.text.AutoSizeStepBased, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0588  */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r14v1, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r14v2, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r14v4, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [androidx.compose.foundation.text.TextLinkScope, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.runtime.Composer] */
    /* JADX INFO: renamed from: LayoutWithLinksAndInlineContent-11Od_4g, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m187LayoutWithLinksAndInlineContent11Od_4g(androidx.compose.ui.Modifier r32, androidx.compose.ui.text.AnnotatedString r33, kotlin.jvm.functions.Function1 r34, boolean r35, java.util.Map r36, androidx.compose.ui.text.TextStyle r37, int r38, boolean r39, int r40, int r41, androidx.compose.ui.text.font.FontFamilyResolverImpl r42, kotlin.jvm.functions.Function1 r43, androidx.compose.runtime.Composer r44, int r45, int r46) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.BasicTextKt.m187LayoutWithLinksAndInlineContent11Od_4g(androidx.compose.ui.Modifier, androidx.compose.ui.text.AnnotatedString, kotlin.jvm.functions.Function1, boolean, java.util.Map, androidx.compose.ui.text.TextStyle, int, boolean, int, int, androidx.compose.ui.text.font.FontFamilyResolverImpl, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final List access$measureWithTextRangeMeasureConstraints(List list, Function0 function0) {
        TextRangeLayoutMeasureResult textRangeLayoutMeasureResult;
        if (!((Boolean) function0.invoke()).booleanValue()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        final int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Measurable measurable = (Measurable) list.get(i2);
            TextLinkScope$$ExternalSyntheticLambda3 textLinkScope$$ExternalSyntheticLambda3 = ((TextRangeLayoutModifier) measurable.getParentData()).measurePolicy;
            TextLinkScope textLinkScope = textLinkScope$$ExternalSyntheticLambda3.f$0;
            AnnotatedString.Range range = textLinkScope$$ExternalSyntheticLambda3.f$1;
            TextLayoutResult textLayoutResult = (TextLayoutResult) textLinkScope.textLayoutResult$delegate.getValue();
            if (textLayoutResult == null) {
                Function0 function02 = new Function0() { // from class: androidx.compose.foundation.text.TextLinkScope$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i) {
                        }
                        return IntOffset.m748boximpl(0L);
                    }
                };
                textRangeLayoutMeasureResult = new TextRangeLayoutMeasureResult();
                textRangeLayoutMeasureResult.width = 0;
                textRangeLayoutMeasureResult.height = 0;
                textRangeLayoutMeasureResult.place = function02;
                VarHandle.storeStoreFence();
            } else {
                AnnotatedString.Range rangeCalculateVisibleLinkRange = TextLinkScope.calculateVisibleLinkRange(range, textLayoutResult);
                if (rangeCalculateVisibleLinkRange == null) {
                    final int i3 = 1;
                    Function0 function03 = new Function0() { // from class: androidx.compose.foundation.text.TextLinkScope$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i3) {
                            }
                            return IntOffset.m748boximpl(0L);
                        }
                    };
                    textRangeLayoutMeasureResult = new TextRangeLayoutMeasureResult();
                    textRangeLayoutMeasureResult.width = 0;
                    textRangeLayoutMeasureResult.height = 0;
                    textRangeLayoutMeasureResult.place = function03;
                    VarHandle.storeStoreFence();
                } else {
                    IntRect intRectRoundToIntRect = IntRectKt.roundToIntRect(textLayoutResult.getPathForRange(rangeCalculateVisibleLinkRange.start, rangeCalculateVisibleLinkRange.end).getBounds());
                    int width = intRectRoundToIntRect.getWidth();
                    int height = intRectRoundToIntRect.getHeight();
                    TextLinkScope$$ExternalSyntheticLambda6 textLinkScope$$ExternalSyntheticLambda6 = new TextLinkScope$$ExternalSyntheticLambda6();
                    textLinkScope$$ExternalSyntheticLambda6.f$0 = intRectRoundToIntRect;
                    VarHandle.storeStoreFence();
                    TextRangeLayoutMeasureResult textRangeLayoutMeasureResult2 = new TextRangeLayoutMeasureResult();
                    textRangeLayoutMeasureResult2.width = width;
                    textRangeLayoutMeasureResult2.height = height;
                    textRangeLayoutMeasureResult2.place = textLinkScope$$ExternalSyntheticLambda6;
                    VarHandle.storeStoreFence();
                    textRangeLayoutMeasureResult = textRangeLayoutMeasureResult2;
                }
            }
            int i4 = textRangeLayoutMeasureResult.width;
            int i5 = textRangeLayoutMeasureResult.height;
            arrayList.add(new Pair(measurable.mo549measureBRTryo0(Constraints.Companion.m731fitPrioritizingWidthZbe2FdA(i4, i4, i5, i5)), textRangeLayoutMeasureResult.place));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: textModifier-CL7eQgs, reason: not valid java name */
    public static final Modifier m188textModifierCL7eQgs(Modifier modifier, AnnotatedString annotatedString, TextStyle textStyle, Function1 function1, int i, boolean z, int i2, int i3, FontFamilyResolverImpl fontFamilyResolverImpl, List list, Function1 function12, ColorProducer colorProducer, Function1 function13, AutoSizeStepBased autoSizeStepBased) {
        TextAnnotatedStringElement textAnnotatedStringElement = new TextAnnotatedStringElement();
        textAnnotatedStringElement.text = annotatedString;
        textAnnotatedStringElement.style = textStyle;
        textAnnotatedStringElement.fontFamilyResolver = fontFamilyResolverImpl;
        textAnnotatedStringElement.onTextLayout = function1;
        textAnnotatedStringElement.overflow = i;
        textAnnotatedStringElement.softWrap = z;
        textAnnotatedStringElement.maxLines = i2;
        textAnnotatedStringElement.minLines = i3;
        textAnnotatedStringElement.placeholders = list;
        textAnnotatedStringElement.onPlaceholderLayout = function12;
        textAnnotatedStringElement.color = colorProducer;
        textAnnotatedStringElement.autoSize = autoSizeStepBased;
        textAnnotatedStringElement.onShowTranslation = function13;
        VarHandle.storeStoreFence();
        return modifier.then(Modifier.Companion).then(textAnnotatedStringElement);
    }
}
