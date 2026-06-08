package androidx.compose.foundation.text;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.EditProcessor;
import androidx.compose.ui.text.input.TextInputSession;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LegacyTextFieldState {
    public LayoutCoordinates _layoutCoordinates;
    public ParcelableSnapshotMutableState autofillHighlightOn$delegate;
    public ParcelableSnapshotMutableState deletionPreviewHighlightRange$delegate;
    public ParcelableSnapshotMutableState handleState$delegate;
    public ParcelableSnapshotMutableState hasFocus$delegate;
    public AndroidPaint highlightPaint;
    public TextInputSession inputSession;
    public ParcelableSnapshotMutableState isInTouchMode$delegate;
    public boolean isLayoutResultStale;
    public ParcelableSnapshotMutableState justAutofilled$delegate;
    public KeyboardActionRunner keyboardActionRunner;
    public DelegatingSoftwareKeyboardController keyboardController;
    public ParcelableSnapshotMutableState layoutResultState;
    public ParcelableSnapshotMutableState minHeightForSingleLineField$delegate;
    public LegacyTextFieldState$$ExternalSyntheticLambda1 onImeActionPerformed;
    public LegacyTextFieldState$$ExternalSyntheticLambda1 onImeActionPerformedWithResult;
    public LegacyTextFieldState$$ExternalSyntheticLambda1 onValueChange;
    public Function1 onValueChangeOriginal;
    public EditProcessor processor;
    public RecomposeScopeImpl recomposeScope;
    public long selectionBackgroundColor;
    public ParcelableSnapshotMutableState selectionPreviewHighlightRange$delegate;
    public ParcelableSnapshotMutableState showCursorHandle$delegate;
    public ParcelableSnapshotMutableState showFloatingToolbar$delegate;
    public ParcelableSnapshotMutableState showSelectionHandleEnd$delegate;
    public ParcelableSnapshotMutableState showSelectionHandleStart$delegate;
    public TextDelegate textDelegate;
    public AnnotatedString untransformedText;

    public final HandleState getHandleState() {
        return (HandleState) this.handleState$delegate.getValue();
    }

    public final boolean getHasFocus() {
        return ((Boolean) this.hasFocus$delegate.getValue()).booleanValue();
    }

    public final LayoutCoordinates getLayoutCoordinates() {
        LayoutCoordinates layoutCoordinates = this._layoutCoordinates;
        if (layoutCoordinates == null || !layoutCoordinates.isAttached()) {
            return null;
        }
        return layoutCoordinates;
    }

    public final TextLayoutResultProxy getLayoutResult() {
        return (TextLayoutResultProxy) this.layoutResultState.getValue();
    }
}
