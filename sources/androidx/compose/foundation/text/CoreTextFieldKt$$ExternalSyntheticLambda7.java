package androidx.compose.foundation.text;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextForegroundStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CoreTextFieldKt$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ LegacyTextFieldState f$0;
    public /* synthetic */ TextFieldValue f$1;
    public /* synthetic */ OffsetMapping f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LegacyTextFieldState legacyTextFieldState = this.f$0;
        long j = this.f$1.selection;
        OffsetMapping offsetMapping = this.f$2;
        DrawScope drawScope = (DrawScope) obj;
        TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
        if (layoutResult != null) {
            Canvas canvas = drawScope.getDrawContext().getCanvas();
            long j2 = ((TextRange) legacyTextFieldState.selectionPreviewHighlightRange$delegate.getValue()).packedValue;
            long j3 = ((TextRange) legacyTextFieldState.deletionPreviewHighlightRange$delegate.getValue()).packedValue;
            TextLayoutResult textLayoutResult = layoutResult.value;
            AndroidPaint androidPaint = legacyTextFieldState.highlightPaint;
            long j4 = legacyTextFieldState.selectionBackgroundColor;
            if (!TextRange.m676getCollapsedimpl(j2)) {
                androidPaint.m420setColor8_81llA(j4);
                int iOriginalToTransformed = offsetMapping.originalToTransformed(TextRange.m679getMinimpl(j2));
                int iOriginalToTransformed2 = offsetMapping.originalToTransformed(TextRange.m678getMaximpl(j2));
                if (iOriginalToTransformed != iOriginalToTransformed2) {
                    canvas.drawPath(textLayoutResult.getPathForRange(iOriginalToTransformed, iOriginalToTransformed2), androidPaint);
                }
            } else if (!TextRange.m676getCollapsedimpl(j3)) {
                Color colorM434boximpl = Color.m434boximpl(textLayoutResult.layoutInput.style.m685getColor0d7_KjU());
                if (colorM434boximpl.value == 16) {
                    colorM434boximpl = null;
                }
                long j5 = colorM434boximpl != null ? colorM434boximpl.value : Color.Black;
                androidPaint.m420setColor8_81llA(ColorKt.Color(Color.m441getRedimpl(j5), Color.m440getGreenimpl(j5), Color.m438getBlueimpl(j5), Color.m437getAlphaimpl(j5) * 0.2f, Color.m439getColorSpaceimpl(j5)));
                int iOriginalToTransformed3 = offsetMapping.originalToTransformed(TextRange.m679getMinimpl(j3));
                int iOriginalToTransformed4 = offsetMapping.originalToTransformed(TextRange.m678getMaximpl(j3));
                if (iOriginalToTransformed3 != iOriginalToTransformed4) {
                    canvas.drawPath(textLayoutResult.getPathForRange(iOriginalToTransformed3, iOriginalToTransformed4), androidPaint);
                }
            } else if (!TextRange.m676getCollapsedimpl(j)) {
                androidPaint.m420setColor8_81llA(j4);
                int iOriginalToTransformed5 = offsetMapping.originalToTransformed(TextRange.m679getMinimpl(j));
                int iOriginalToTransformed6 = offsetMapping.originalToTransformed(TextRange.m678getMaximpl(j));
                if (iOriginalToTransformed5 != iOriginalToTransformed6) {
                    canvas.drawPath(textLayoutResult.getPathForRange(iOriginalToTransformed5, iOriginalToTransformed6), androidPaint);
                }
            }
            long j6 = textLayoutResult.size;
            float f = (int) (j6 >> 32);
            MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
            boolean z = f < multiParagraph.width || multiParagraph.didExceedMaxLines || ((float) ((int) (j6 & 4294967295L))) < multiParagraph.height;
            TextLayoutInput textLayoutInput = textLayoutResult.layoutInput;
            boolean z2 = z && textLayoutInput.overflow != 3;
            if (z2) {
                Rect rectM395Recttz77jQw = RectKt.m395Recttz77jQw(0L, (((long) Float.floatToRawIntBits((int) (j6 >> 32))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits((int) (j6 & 4294967295L)))));
                canvas.save();
                Canvas.m433clipRectmtrdDE$default(canvas, rectM395Recttz77jQw);
            }
            SpanStyle spanStyle = textLayoutInput.style.spanStyle;
            TextDecoration textDecoration = spanStyle.textDecoration;
            TextForegroundStyle textForegroundStyle = spanStyle.textForegroundStyle;
            if (textDecoration == null) {
                textDecoration = TextDecoration.None;
            }
            TextDecoration textDecoration2 = textDecoration;
            Shadow shadow = spanStyle.shadow;
            if (shadow == null) {
                shadow = Shadow.None;
            }
            Shadow shadow2 = shadow;
            DrawStyle drawStyle = spanStyle.drawStyle;
            if (drawStyle == null) {
                drawStyle = Fill.INSTANCE;
            }
            DrawStyle drawStyle2 = drawStyle;
            try {
                Brush brush = textForegroundStyle.getBrush();
                TextForegroundStyle.Unspecified unspecified = TextForegroundStyle.Unspecified.INSTANCE;
                if (brush != null) {
                    multiParagraph.m663painthn5TExg(canvas, brush, textForegroundStyle != unspecified ? textForegroundStyle.getAlpha() : 1.0f, shadow2, textDecoration2, drawStyle2);
                } else {
                    multiParagraph.m662paintLG529CI(canvas, textForegroundStyle != unspecified ? textForegroundStyle.mo707getColor0d7_KjU() : Color.Black, shadow2, textDecoration2, drawStyle2);
                }
                if (z2) {
                    canvas.restore();
                }
            } finally {
            }
        }
        return Unit.INSTANCE;
    }
}
