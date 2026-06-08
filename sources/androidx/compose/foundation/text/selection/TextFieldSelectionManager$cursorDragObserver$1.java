package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.OffsetMapping;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldSelectionManager$cursorDragObserver$1 implements TextDragObserver {
    public /* synthetic */ TextFieldSelectionManager this$0;

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* JADX INFO: renamed from: onDrag-k-4lQ0M */
    public final void mo195onDragk4lQ0M(long j) {
        TextLayoutResultProxy layoutResult;
        HapticFeedback hapticFeedback;
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        textFieldSelectionManager.dragTotalDistance = Offset.m384plusMKHz9U(textFieldSelectionManager.dragTotalDistance, j);
        LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
        if (legacyTextFieldState == null || (layoutResult = legacyTextFieldState.getLayoutResult()) == null) {
            return;
        }
        textFieldSelectionManager.currentDragPosition$delegate.setValue(Offset.m379boximpl(Offset.m384plusMKHz9U(textFieldSelectionManager.dragBeginPosition, textFieldSelectionManager.dragTotalDistance)));
        OffsetMapping offsetMapping = textFieldSelectionManager.offsetMapping;
        Offset offsetM237getCurrentDragPosition_m7T9E = textFieldSelectionManager.m237getCurrentDragPosition_m7T9E();
        offsetM237getCurrentDragPosition_m7T9E.getClass();
        int iTransformedToOriginal = offsetMapping.transformedToOriginal(layoutResult.m199getOffsetForPosition3MmeM6k(offsetM237getCurrentDragPosition_m7T9E.packedValue, true));
        long jTextRange = TextRangeKt.TextRange(iTransformedToOriginal, iTransformedToOriginal);
        if (TextRange.m675equalsimpl0(jTextRange, textFieldSelectionManager.getValue$foundation().selection)) {
            return;
        }
        LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager.state;
        if ((legacyTextFieldState2 == null || ((Boolean) legacyTextFieldState2.isInTouchMode$delegate.getValue()).booleanValue()) && (hapticFeedback = textFieldSelectionManager.hapticFeedBack) != null) {
            hapticFeedback.mo520performHapticFeedbackCdsT49E(9);
        }
        textFieldSelectionManager.onValueChange.invoke(TextFieldSelectionManager.m235createTextFieldValueFDrldGo(textFieldSelectionManager.getValue$foundation().annotatedString, jTextRange));
        textFieldSelectionManager.latestSelection = TextRange.m672boximpl(jTextRange);
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* JADX INFO: renamed from: onStart-k-4lQ0M */
    public final void mo196onStartk4lQ0M(long j) {
        TextLayoutResultProxy layoutResult;
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        long jM232getAdjustedCoordinatesk4lQ0M = SelectionHandlesKt.m232getAdjustedCoordinatesk4lQ0M(textFieldSelectionManager.m238getHandlePositiontuRUvjQ$foundation(true));
        LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
        if (legacyTextFieldState == null || (layoutResult = legacyTextFieldState.getLayoutResult()) == null) {
            return;
        }
        long jM202translateInnerToDecorationCoordinatesMKHz9U$foundation = layoutResult.m202translateInnerToDecorationCoordinatesMKHz9U$foundation(jM232getAdjustedCoordinatesk4lQ0M);
        textFieldSelectionManager.dragBeginPosition = jM202translateInnerToDecorationCoordinatesMKHz9U$foundation;
        textFieldSelectionManager.currentDragPosition$delegate.setValue(Offset.m379boximpl(jM202translateInnerToDecorationCoordinatesMKHz9U$foundation));
        textFieldSelectionManager.dragTotalDistance = 0L;
        textFieldSelectionManager.draggingHandle$delegate.setValue(Handle.Cursor);
        textFieldSelectionManager.updateFloatingToolbar(false);
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onStop() {
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        textFieldSelectionManager.draggingHandle$delegate.setValue(null);
        textFieldSelectionManager.currentDragPosition$delegate.setValue(null);
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onUp() {
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        textFieldSelectionManager.draggingHandle$delegate.setValue(null);
        textFieldSelectionManager.currentDragPosition$delegate.setValue(null);
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onCancel() {
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* JADX INFO: renamed from: onDown-k-4lQ0M */
    public final void mo194onDownk4lQ0M() {
    }
}
