package androidx.compose.foundation.text.input.internal;

import android.graphics.Matrix;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LegacyCursorAnchorInfoController {
    public Matrix androidMatrix;
    public CursorAnchorInfo.Builder builder;
    public Rect decorationBoxBounds;
    public boolean hasPendingImmediateRequest;
    public boolean includeCharacterBounds;
    public boolean includeEditorBounds;
    public boolean includeInsertionMarker;
    public boolean includeLineBounds;
    public Rect innerTextFieldBounds;
    public InputMethodManager inputMethodManager;
    public Function1 localToScreen;
    public Object lock;
    public float[] matrix;
    public boolean monitorEnabled;
    public OffsetMapping offsetMapping;
    public TextFieldValue textFieldValue;
    public TextLayoutResult textLayoutResult;

    public final void updateCursorAnchorInfo() {
        Rect rect;
        TextRange textRange;
        float[] fArr = this.matrix;
        InputMethodManagerImpl inputMethodManagerImpl = (InputMethodManagerImpl) this.inputMethodManager;
        if (!inputMethodManagerImpl.getImm().isActive(inputMethodManagerImpl.view) || this.textFieldValue == null || this.offsetMapping == null || this.textLayoutResult == null || this.innerTextFieldBounds == null || this.decorationBoxBounds == null) {
            return;
        }
        androidx.compose.ui.graphics.Matrix.m453resetimpl(fArr);
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) ((LegacyAdaptingPlatformTextInputModifierNode) ((AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1) this.localToScreen).$node).layoutCoordinates$delegate.getValue();
        if (layoutCoordinates != null) {
            if (!layoutCoordinates.isAttached()) {
                layoutCoordinates = null;
            }
            if (layoutCoordinates != null) {
                layoutCoordinates.mo559transformToScreen58bKbWc(fArr);
            }
        }
        Rect rect2 = this.decorationBoxBounds;
        rect2.getClass();
        float f = -rect2.left;
        Rect rect3 = this.decorationBoxBounds;
        rect3.getClass();
        androidx.compose.ui.graphics.Matrix.m455translateimpl(fArr, f, -rect3.top);
        AndroidMatrixConversions_androidKt.m416setFromEL8BTi8(this.androidMatrix, fArr);
        CursorAnchorInfo.Builder builder = this.builder;
        TextFieldValue textFieldValue = this.textFieldValue;
        textFieldValue.getClass();
        long j = textFieldValue.selection;
        OffsetMapping offsetMapping = this.offsetMapping;
        offsetMapping.getClass();
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        textLayoutResult.getClass();
        Matrix matrix = this.androidMatrix;
        Rect rect4 = this.innerTextFieldBounds;
        rect4.getClass();
        Rect rect5 = this.decorationBoxBounds;
        rect5.getClass();
        boolean z = this.includeInsertionMarker;
        boolean z2 = this.includeCharacterBounds;
        boolean z3 = this.includeEditorBounds;
        boolean z4 = this.includeLineBounds;
        builder.reset();
        builder.setMatrix(matrix);
        TextRange textRange2 = textFieldValue.composition;
        int iM679getMinimpl = TextRange.m679getMinimpl(j);
        builder.setSelectionRange(iM679getMinimpl, TextRange.m678getMaximpl(j));
        if (!z || iM679getMinimpl < 0) {
            rect = rect5;
            textRange = textRange2;
        } else {
            int iOriginalToTransformed = offsetMapping.originalToTransformed(iM679getMinimpl);
            Rect cursorRect = textLayoutResult.getCursorRect(iOriginalToTransformed);
            float fCoerceIn = RangesKt.coerceIn(cursorRect.left, 0.0f, (int) (textLayoutResult.size >> 32));
            boolean zContainsInclusive = LegacyCursorAnchorInfoBuilder_androidKt.containsInclusive(rect4, fCoerceIn, cursorRect.top);
            boolean zContainsInclusive2 = LegacyCursorAnchorInfoBuilder_androidKt.containsInclusive(rect4, fCoerceIn, cursorRect.bottom);
            boolean z5 = textLayoutResult.getBidiRunDirection(iOriginalToTransformed) == ResolvedTextDirection.Rtl;
            int i = (zContainsInclusive || zContainsInclusive2) ? 1 : 0;
            if (!zContainsInclusive || !zContainsInclusive2) {
                i |= 2;
            }
            if (z5) {
                i |= 4;
            }
            float f2 = cursorRect.top;
            float f3 = cursorRect.bottom;
            rect = rect5;
            textRange = textRange2;
            builder = builder;
            builder.setInsertionMarkerLocation(fCoerceIn, f2, f3, f3, i);
        }
        if (z2) {
            int iM679getMinimpl2 = textRange != null ? TextRange.m679getMinimpl(textRange.packedValue) : -1;
            int iM678getMaximpl = textRange != null ? TextRange.m678getMaximpl(textRange.packedValue) : -1;
            if (iM679getMinimpl2 >= 0 && iM679getMinimpl2 < iM678getMaximpl) {
                builder.setComposingText(iM679getMinimpl2, textFieldValue.annotatedString.text.subSequence(iM679getMinimpl2, iM678getMaximpl));
                int iOriginalToTransformed2 = offsetMapping.originalToTransformed(iM679getMinimpl2);
                int iOriginalToTransformed3 = offsetMapping.originalToTransformed(iM678getMaximpl);
                float[] fArr2 = new float[(iOriginalToTransformed3 - iOriginalToTransformed2) * 4];
                textLayoutResult.multiParagraph.m659fillBoundingBoxes8ffj60Q(TextRangeKt.TextRange(iOriginalToTransformed2, iOriginalToTransformed3), fArr2);
                int i2 = iM679getMinimpl2;
                while (i2 < iM678getMaximpl) {
                    int iOriginalToTransformed4 = offsetMapping.originalToTransformed(i2);
                    int i3 = (iOriginalToTransformed4 - iOriginalToTransformed2) * 4;
                    float f4 = fArr2[i3];
                    float f5 = fArr2[i3 + 1];
                    int i4 = iOriginalToTransformed2;
                    float f6 = fArr2[i3 + 2];
                    float f7 = fArr2[i3 + 3];
                    OffsetMapping offsetMapping2 = offsetMapping;
                    int i5 = (rect4.left < f6 ? 1 : 0) & (f4 < rect4.right ? 1 : 0) & (rect4.top < f7 ? 1 : 0) & (f5 < rect4.bottom ? 1 : 0);
                    if (!LegacyCursorAnchorInfoBuilder_androidKt.containsInclusive(rect4, f4, f5) || !LegacyCursorAnchorInfoBuilder_androidKt.containsInclusive(rect4, f6, f7)) {
                        i5 |= 2;
                    }
                    if (textLayoutResult.getBidiRunDirection(iOriginalToTransformed4) == ResolvedTextDirection.Rtl) {
                        i5 |= 4;
                    }
                    builder.addCharacterBounds(i2, f4, f5, f6, f7, i5);
                    i2++;
                    fArr2 = fArr2;
                    offsetMapping = offsetMapping2;
                    iOriginalToTransformed2 = i4;
                }
            }
        }
        if (z3) {
            builder.setEditorBoundsInfo(new EditorBoundsInfo.Builder().setEditorBounds(RectHelper_androidKt.toAndroidRectF(rect)).setHandwritingBounds(RectHelper_androidKt.toAndroidRectF(rect)).build());
        }
        if (z4 && !rect4.isEmpty()) {
            float f8 = rect4.top;
            MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
            int lineForVerticalPosition = multiParagraph.getLineForVerticalPosition(f8);
            int lineForVerticalPosition2 = multiParagraph.getLineForVerticalPosition(rect4.bottom);
            if (lineForVerticalPosition <= lineForVerticalPosition2) {
                while (true) {
                    builder.addVisibleLineBounds(textLayoutResult.getLineLeft(lineForVerticalPosition), multiParagraph.getLineTop(lineForVerticalPosition), textLayoutResult.getLineRight(lineForVerticalPosition), multiParagraph.getLineBottom(lineForVerticalPosition));
                    if (lineForVerticalPosition == lineForVerticalPosition2) {
                        break;
                    } else {
                        lineForVerticalPosition++;
                    }
                }
            }
        }
        inputMethodManagerImpl.getImm().updateCursorAnchorInfo(inputMethodManagerImpl.view, builder.build());
        this.hasPendingImmediateRequest = false;
    }
}
