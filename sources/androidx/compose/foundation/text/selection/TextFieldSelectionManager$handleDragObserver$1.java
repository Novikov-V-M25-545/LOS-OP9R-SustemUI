package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.TextFieldValue;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldSelectionManager$handleDragObserver$1 implements TextDragObserver {
    public boolean $isStartHandle;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextFieldSelectionManager this$0;

    public /* synthetic */ TextFieldSelectionManager$handleDragObserver$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onCancel() {
        switch (this.$r8$classId) {
            case 0:
                break;
            default:
                onEnd();
                break;
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* JADX INFO: renamed from: onDown-k-4lQ0M */
    public final void mo194onDownk4lQ0M() {
        TextLayoutResultProxy layoutResult;
        switch (this.$r8$classId) {
            case 0:
                TextFieldSelectionManager textFieldSelectionManager = this.this$0;
                boolean z = this.$isStartHandle;
                textFieldSelectionManager.draggingHandle$delegate.setValue(z ? Handle.SelectionStart : Handle.SelectionEnd);
                long jM232getAdjustedCoordinatesk4lQ0M = SelectionHandlesKt.m232getAdjustedCoordinatesk4lQ0M(textFieldSelectionManager.m238getHandlePositiontuRUvjQ$foundation(z));
                LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
                if (legacyTextFieldState != null && (layoutResult = legacyTextFieldState.getLayoutResult()) != null) {
                    long jM202translateInnerToDecorationCoordinatesMKHz9U$foundation = layoutResult.m202translateInnerToDecorationCoordinatesMKHz9U$foundation(jM232getAdjustedCoordinatesk4lQ0M);
                    textFieldSelectionManager.dragBeginPosition = jM202translateInnerToDecorationCoordinatesMKHz9U$foundation;
                    textFieldSelectionManager.currentDragPosition$delegate.setValue(Offset.m379boximpl(jM202translateInnerToDecorationCoordinatesMKHz9U$foundation));
                    textFieldSelectionManager.dragTotalDistance = 0L;
                    textFieldSelectionManager.previousRawDragOffset = -1;
                    LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager.state;
                    if (legacyTextFieldState2 != null) {
                        legacyTextFieldState2.isInTouchMode$delegate.setValue(Boolean.TRUE);
                    }
                    textFieldSelectionManager.updateFloatingToolbar(false);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0092  */
    @Override // androidx.compose.foundation.text.TextDragObserver
    /* JADX INFO: renamed from: onDrag-k-4lQ0M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo195onDragk4lQ0M(long r14) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager$handleDragObserver$1.mo195onDragk4lQ0M(long):void");
    }

    public void onEnd() {
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        textFieldSelectionManager.draggingHandle$delegate.setValue(null);
        textFieldSelectionManager.currentDragPosition$delegate.setValue(null);
        textFieldSelectionManager.updateFloatingToolbar(true);
        boolean zM676getCollapsedimpl = TextRange.m676getCollapsedimpl(textFieldSelectionManager.getValue$foundation().selection);
        textFieldSelectionManager.setHandleState(zM676getCollapsedimpl ? HandleState.Cursor : HandleState.Selection);
        LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
        if (legacyTextFieldState != null) {
            legacyTextFieldState.showSelectionHandleStart$delegate.setValue(Boolean.valueOf(!zM676getCollapsedimpl && TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, true)));
        }
        LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager.state;
        if (legacyTextFieldState2 != null) {
            legacyTextFieldState2.showSelectionHandleEnd$delegate.setValue(Boolean.valueOf(!zM676getCollapsedimpl && TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, false)));
        }
        LegacyTextFieldState legacyTextFieldState3 = textFieldSelectionManager.state;
        if (legacyTextFieldState3 != null) {
            legacyTextFieldState3.showCursorHandle$delegate.setValue(Boolean.valueOf(zM676getCollapsedimpl && TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, true)));
        }
        if (this.$isStartHandle) {
            TextFieldSelectionManager.m233access$maybeSuggestSelectionOEnZFl4(textFieldSelectionManager, textFieldSelectionManager.dragBeginSelection);
        }
        textFieldSelectionManager.dragBeginSelection = null;
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* JADX INFO: renamed from: onStart-k-4lQ0M */
    public final void mo196onStartk4lQ0M(long j) {
        TextFieldSelectionManager textFieldSelectionManager;
        long j2;
        TextLayoutResultProxy layoutResult;
        TextLayoutResultProxy layoutResult2;
        switch (this.$r8$classId) {
            case 0:
                break;
            default:
                TextFieldSelectionManager textFieldSelectionManager2 = this.this$0;
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = textFieldSelectionManager2.draggingHandle$delegate;
                if (textFieldSelectionManager2.getEnabled() && ((Handle) parcelableSnapshotMutableState.getValue()) == null) {
                    parcelableSnapshotMutableState.setValue(Handle.SelectionEnd);
                    textFieldSelectionManager2.previousRawDragOffset = -1;
                    this.$isStartHandle = true;
                    textFieldSelectionManager2.hideSelectionToolbar$foundation();
                    LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager2.state;
                    if (legacyTextFieldState == null || (layoutResult2 = legacyTextFieldState.getLayoutResult()) == null || !layoutResult2.m200isPositionOnTextk4lQ0M(j)) {
                        textFieldSelectionManager = textFieldSelectionManager2;
                        j2 = j;
                        LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager.state;
                        if (legacyTextFieldState2 != null && (layoutResult = legacyTextFieldState2.getLayoutResult()) != null) {
                            int iTransformedToOriginal = textFieldSelectionManager.offsetMapping.transformedToOriginal(layoutResult.m199getOffsetForPosition3MmeM6k(j2, true));
                            TextFieldValue textFieldValueM235createTextFieldValueFDrldGo = TextFieldSelectionManager.m235createTextFieldValueFDrldGo(textFieldSelectionManager.getValue$foundation().annotatedString, TextRangeKt.TextRange(iTransformedToOriginal, iTransformedToOriginal));
                            textFieldSelectionManager.enterSelectionMode$foundation(false);
                            HapticFeedback hapticFeedback = textFieldSelectionManager.hapticFeedBack;
                            if (hapticFeedback != null) {
                                hapticFeedback.mo520performHapticFeedbackCdsT49E(9);
                            }
                            textFieldSelectionManager.onValueChange.invoke(textFieldValueM235createTextFieldValueFDrldGo);
                            textFieldSelectionManager.latestSelection = TextRange.m672boximpl(textFieldValueM235createTextFieldValueFDrldGo.selection);
                        }
                        this.$isStartHandle = false;
                    } else if (textFieldSelectionManager2.getValue$foundation().annotatedString.text.length() != 0) {
                        textFieldSelectionManager2.enterSelectionMode$foundation(false);
                        long jM234access$updateSelection8UEBfa8 = TextFieldSelectionManager.m234access$updateSelection8UEBfa8(textFieldSelectionManager2, TextFieldValue.m699copy3r_uNRQ$default(textFieldSelectionManager2.getValue$foundation(), null, TextRange.Zero, 5), j, true, false, SelectionAdjustment$Companion.Word, true);
                        textFieldSelectionManager = textFieldSelectionManager2;
                        j2 = j;
                        textFieldSelectionManager.dragBeginSelection = TextRange.m672boximpl(jM234access$updateSelection8UEBfa8);
                    }
                    textFieldSelectionManager.setHandleState(HandleState.None);
                    textFieldSelectionManager.dragBeginPosition = j2;
                    textFieldSelectionManager.currentDragPosition$delegate.setValue(Offset.m379boximpl(j2));
                    textFieldSelectionManager.dragTotalDistance = 0L;
                    break;
                }
                break;
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onStop() {
        switch (this.$r8$classId) {
            case 0:
                TextFieldSelectionManager textFieldSelectionManager = this.this$0;
                textFieldSelectionManager.draggingHandle$delegate.setValue(null);
                textFieldSelectionManager.currentDragPosition$delegate.setValue(null);
                textFieldSelectionManager.updateFloatingToolbar(true);
                break;
            default:
                onEnd();
                break;
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onUp() {
        switch (this.$r8$classId) {
            case 0:
                TextFieldSelectionManager textFieldSelectionManager = this.this$0;
                textFieldSelectionManager.draggingHandle$delegate.setValue(null);
                textFieldSelectionManager.currentDragPosition$delegate.setValue(null);
                textFieldSelectionManager.updateFloatingToolbar(true);
                break;
        }
    }

    private final void onCancel$androidx$compose$foundation$text$selection$TextFieldSelectionManager$handleDragObserver$1() {
    }

    /* JADX INFO: renamed from: onDown-k-4lQ0M$androidx$compose$foundation$text$selection$TextFieldSelectionManager$touchSelectionObserver$1, reason: not valid java name */
    private final void m239x3058e8d5() {
    }

    /* JADX INFO: renamed from: onStart-k-4lQ0M$androidx$compose$foundation$text$selection$TextFieldSelectionManager$handleDragObserver$1, reason: not valid java name */
    private final void m240x2f80c926(long j) {
    }

    private final void onUp$androidx$compose$foundation$text$selection$TextFieldSelectionManager$touchSelectionObserver$1() {
    }
}
