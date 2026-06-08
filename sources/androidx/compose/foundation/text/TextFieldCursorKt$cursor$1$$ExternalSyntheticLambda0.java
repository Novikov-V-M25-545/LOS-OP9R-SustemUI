package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.CursorAnimationState;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldCursorKt$cursor$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ CursorAnimationState f$0;
    public /* synthetic */ OffsetMapping f$1;
    public /* synthetic */ TextFieldValue f$2;
    public /* synthetic */ LegacyTextFieldState f$3;
    public /* synthetic */ SolidColor f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextLayoutResult textLayoutResult;
        CursorAnimationState cursorAnimationState = this.f$0;
        OffsetMapping offsetMapping = this.f$1;
        TextFieldValue textFieldValue = this.f$2;
        LegacyTextFieldState legacyTextFieldState = this.f$3;
        SolidColor solidColor = this.f$4;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        float floatValue = cursorAnimationState.cursorAlpha$delegate.getFloatValue();
        if (floatValue != 0.0f) {
            long j = textFieldValue.selection;
            int i = TextRange.$r8$clinit;
            int iOriginalToTransformed = offsetMapping.originalToTransformed((int) (j >> 32));
            TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
            Rect rect = (layoutResult == null || (textLayoutResult = layoutResult.value) == null) ? new Rect(0.0f, 0.0f, 0.0f, 0.0f) : textLayoutResult.getCursorRect(iOriginalToTransformed);
            float fFloor = (float) Math.floor(layoutNodeDrawScope.mo58toPx0680j_4(TextFieldCursor_androidKt.DefaultCursorThickness));
            if (fFloor < 1.0f) {
                fFloor = 1.0f;
            }
            float f = fFloor / 2;
            float f2 = rect.left + f;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() >> 32)) - f;
            if (f2 > fIntBitsToFloat) {
                f2 = fIntBitsToFloat;
            }
            if (f2 >= f) {
                f = f2;
            }
            float fFloor2 = ((int) fFloor) % 2 == 1 ? ((float) Math.floor(f)) + 0.5f : (float) Math.rint(f);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(rect.top)) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(rect.bottom)) & 4294967295L);
            Canvas canvas = canvasDrawScope.drawParams.canvas;
            AndroidPaint androidPaintPaint = canvasDrawScope.strokePaint;
            if (androidPaintPaint == null) {
                androidPaintPaint = AndroidPaint_androidKt.Paint();
                androidPaintPaint.m424setStylek9PVt8s(1);
                canvasDrawScope.strokePaint = androidPaintPaint;
            }
            if (solidColor != null) {
                solidColor.mo430applyToPq9zytI(floatValue, canvasDrawScope.mo504getSizeNHjbRc(), androidPaintPaint);
            } else if (androidPaintPaint.internalPaint.getAlpha() / 255.0f != floatValue) {
                androidPaintPaint.setAlpha(floatValue);
            }
            if (!Intrinsics.areEqual(androidPaintPaint.internalColorFilter, (Object) null)) {
                androidPaintPaint.setColorFilter(null);
            }
            if (androidPaintPaint._blendMode != 3) {
                androidPaintPaint.m419setBlendModes9anfk8(3);
            }
            if (androidPaintPaint.internalPaint.getStrokeWidth() != fFloor) {
                androidPaintPaint.setStrokeWidth(fFloor);
            }
            if (androidPaintPaint.internalPaint.getStrokeMiter() != 4.0f) {
                androidPaintPaint.internalPaint.setStrokeMiter(4.0f);
            }
            if (androidPaintPaint.m417getStrokeCapKaPHkGw() != 0) {
                androidPaintPaint.m422setStrokeCapBeK7IIE(0);
            }
            if (androidPaintPaint.m418getStrokeJoinLxFBmk8() != 0) {
                androidPaintPaint.m423setStrokeJoinWw9F2mQ(0);
            }
            if (!Intrinsics.areEqual(androidPaintPaint.pathEffect, (Object) null)) {
                androidPaintPaint.setPathEffect(null);
            }
            if (!androidPaintPaint.internalPaint.isFilterBitmap()) {
                androidPaintPaint.m421setFilterQualityvDHp3xo(1);
            }
            canvas.mo413drawLineWko1d7g(jFloatToRawIntBits, jFloatToRawIntBits2, androidPaintPaint);
        }
        return Unit.INSTANCE;
    }
}
