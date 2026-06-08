package androidx.compose.ui.text.input;

import android.graphics.Matrix;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CursorAnchorInfoController {
    public Matrix androidMatrix;
    public CursorAnchorInfo.Builder builder;
    public Rect decorationBoxBounds;
    public boolean hasPendingImmediateRequest;
    public boolean includeCharacterBounds;
    public boolean includeEditorBounds;
    public boolean includeInsertionMarker;
    public boolean includeLineBounds;
    public Rect innerTextFieldBounds;
    public InputMethodManagerImpl inputMethodManager;
    public Object lock;
    public float[] matrix;
    public boolean monitorEnabled;
    public OffsetMapping offsetMapping;
    public AndroidComposeView rootPositionCalculator;
    public Function1 textFieldToRootTransform;
    public TextFieldValue textFieldValue;
    public TextLayoutResult textLayoutResult;

    public final void updateCursorAnchorInfo() {
        TextRange textRange;
        Rect rect;
        int lineForVerticalPosition;
        int lineForVerticalPosition2;
        float[] fArr = this.matrix;
        InputMethodManagerImpl inputMethodManagerImpl = this.inputMethodManager;
        Lazy lazy = inputMethodManagerImpl.imm$delegate;
        InputMethodManager inputMethodManager = (InputMethodManager) lazy.getValue();
        AndroidComposeView androidComposeView = inputMethodManagerImpl.view;
        if (inputMethodManager.isActive(androidComposeView)) {
            Function1 function1 = this.textFieldToRootTransform;
            androidx.compose.ui.graphics.Matrix matrix = new androidx.compose.ui.graphics.Matrix();
            matrix.values = fArr;
            VarHandle.storeStoreFence();
            function1.invoke(matrix);
            this.rootPositionCalculator.m627localToScreen58bKbWc(fArr);
            AndroidMatrixConversions_androidKt.m416setFromEL8BTi8(this.androidMatrix, fArr);
            CursorAnchorInfo.Builder builder = this.builder;
            TextFieldValue textFieldValue = this.textFieldValue;
            textFieldValue.getClass();
            long j = textFieldValue.selection;
            OffsetMapping offsetMapping = this.offsetMapping;
            offsetMapping.getClass();
            TextLayoutResult textLayoutResult = this.textLayoutResult;
            textLayoutResult.getClass();
            MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
            Matrix matrix2 = this.androidMatrix;
            Rect rect2 = this.innerTextFieldBounds;
            rect2.getClass();
            float f = rect2.bottom;
            float f2 = rect2.top;
            Rect rect3 = this.decorationBoxBounds;
            rect3.getClass();
            boolean z = this.includeInsertionMarker;
            boolean z2 = this.includeCharacterBounds;
            boolean z3 = this.includeEditorBounds;
            boolean z4 = this.includeLineBounds;
            builder.reset();
            builder.setMatrix(matrix2);
            TextRange textRange2 = textFieldValue.composition;
            int iM679getMinimpl = TextRange.m679getMinimpl(j);
            builder.setSelectionRange(iM679getMinimpl, TextRange.m678getMaximpl(j));
            if (!z || iM679getMinimpl < 0) {
                textRange = textRange2;
                rect = rect3;
            } else {
                int iOriginalToTransformed = offsetMapping.originalToTransformed(iM679getMinimpl);
                Rect cursorRect = textLayoutResult.getCursorRect(iOriginalToTransformed);
                float fCoerceIn = RangesKt.coerceIn(cursorRect.left, 0.0f, (int) (textLayoutResult.size >> 32));
                boolean zContainsInclusive = CursorAnchorInfoBuilder_androidKt.containsInclusive(rect2, fCoerceIn, cursorRect.top);
                boolean zContainsInclusive2 = CursorAnchorInfoBuilder_androidKt.containsInclusive(rect2, fCoerceIn, cursorRect.bottom);
                boolean z5 = textLayoutResult.getBidiRunDirection(iOriginalToTransformed) == ResolvedTextDirection.Rtl;
                int i = (zContainsInclusive || zContainsInclusive2) ? 1 : 0;
                if (!zContainsInclusive || !zContainsInclusive2) {
                    i |= 2;
                }
                if (z5) {
                    i |= 4;
                }
                int i2 = i;
                float f3 = cursorRect.top;
                float f4 = cursorRect.bottom;
                rect = rect3;
                textRange = textRange2;
                builder = builder;
                builder.setInsertionMarkerLocation(fCoerceIn, f3, f4, f4, i2);
            }
            if (z2) {
                int iM679getMinimpl2 = textRange != null ? TextRange.m679getMinimpl(textRange.packedValue) : -1;
                int iM678getMaximpl = textRange != null ? TextRange.m678getMaximpl(textRange.packedValue) : -1;
                if (iM679getMinimpl2 >= 0 && iM679getMinimpl2 < iM678getMaximpl) {
                    builder.setComposingText(iM679getMinimpl2, textFieldValue.annotatedString.text.subSequence(iM679getMinimpl2, iM678getMaximpl));
                    int iOriginalToTransformed2 = offsetMapping.originalToTransformed(iM679getMinimpl2);
                    int iOriginalToTransformed3 = offsetMapping.originalToTransformed(iM678getMaximpl);
                    float[] fArr2 = new float[(iOriginalToTransformed3 - iOriginalToTransformed2) * 4];
                    multiParagraph.m659fillBoundingBoxes8ffj60Q(TextRangeKt.TextRange(iOriginalToTransformed2, iOriginalToTransformed3), fArr2);
                    int i3 = iM679getMinimpl2;
                    while (i3 < iM678getMaximpl) {
                        int iOriginalToTransformed4 = offsetMapping.originalToTransformed(i3);
                        int i4 = (iOriginalToTransformed4 - iOriginalToTransformed2) * 4;
                        float f5 = fArr2[i4];
                        int i5 = iOriginalToTransformed2;
                        float f6 = fArr2[i4 + 1];
                        int i6 = iM678getMaximpl;
                        float f7 = fArr2[i4 + 2];
                        float f8 = fArr2[i4 + 3];
                        OffsetMapping offsetMapping2 = offsetMapping;
                        int i7 = (rect2.left < f7 ? 1 : 0) & (f5 < rect2.right ? 1 : 0) & (f2 < f8 ? 1 : 0) & (f6 < f ? 1 : 0);
                        if (!CursorAnchorInfoBuilder_androidKt.containsInclusive(rect2, f5, f6) || !CursorAnchorInfoBuilder_androidKt.containsInclusive(rect2, f7, f8)) {
                            i7 |= 2;
                        }
                        if (textLayoutResult.getBidiRunDirection(iOriginalToTransformed4) == ResolvedTextDirection.Rtl) {
                            i7 |= 4;
                        }
                        builder.addCharacterBounds(i3, f5, f6, f7, f8, i7);
                        i3++;
                        f2 = f2;
                        fArr2 = fArr2;
                        offsetMapping = offsetMapping2;
                        iOriginalToTransformed2 = i5;
                        iM678getMaximpl = i6;
                    }
                }
            }
            float f9 = f2;
            if (z3) {
                builder.setEditorBoundsInfo(new EditorBoundsInfo.Builder().setEditorBounds(RectHelper_androidKt.toAndroidRectF(rect)).setHandwritingBounds(RectHelper_androidKt.toAndroidRectF(rect)).build());
            }
            if (z4 && !rect2.isEmpty() && (lineForVerticalPosition = multiParagraph.getLineForVerticalPosition(f9)) <= (lineForVerticalPosition2 = multiParagraph.getLineForVerticalPosition(f))) {
                while (true) {
                    builder.addVisibleLineBounds(textLayoutResult.getLineLeft(lineForVerticalPosition), multiParagraph.getLineTop(lineForVerticalPosition), textLayoutResult.getLineRight(lineForVerticalPosition), multiParagraph.getLineBottom(lineForVerticalPosition));
                    if (lineForVerticalPosition == lineForVerticalPosition2) {
                        break;
                    } else {
                        lineForVerticalPosition++;
                    }
                }
            }
            ((InputMethodManager) lazy.getValue()).updateCursorAnchorInfo(androidComposeView, builder.build());
            this.hasPendingImmediateRequest = false;
        }
    }
}
