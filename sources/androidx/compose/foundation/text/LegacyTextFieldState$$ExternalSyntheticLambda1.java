package androidx.compose.foundation.text;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeOwner;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LegacyTextFieldState$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LegacyTextFieldState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        LegacyTextFieldState legacyTextFieldState = this.f$0;
        switch (i) {
            case 0:
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = legacyTextFieldState.justAutofilled$delegate;
                TextFieldValue textFieldValue = (TextFieldValue) obj;
                String str = textFieldValue.annotatedString.text;
                AnnotatedString annotatedString = legacyTextFieldState.untransformedText;
                if (!Intrinsics.areEqual(str, annotatedString != null ? annotatedString.text : null)) {
                    legacyTextFieldState.handleState$delegate.setValue(HandleState.None);
                    if (((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue()) {
                        parcelableSnapshotMutableState.setValue(Boolean.FALSE);
                    } else {
                        legacyTextFieldState.autofillHighlightOn$delegate.setValue(Boolean.FALSE);
                    }
                }
                long j = TextRange.Zero;
                legacyTextFieldState.selectionPreviewHighlightRange$delegate.setValue(TextRange.m672boximpl(j));
                legacyTextFieldState.deletionPreviewHighlightRange$delegate.setValue(TextRange.m672boximpl(j));
                legacyTextFieldState.onValueChangeOriginal.invoke(textFieldValue);
                RecomposeScopeImpl recomposeScopeImpl = legacyTextFieldState.recomposeScope;
                RecomposeScopeOwner recomposeScopeOwner = recomposeScopeImpl.owner;
                if (recomposeScopeOwner != null) {
                    recomposeScopeOwner.invalidate(recomposeScopeImpl, null);
                }
                return Unit.INSTANCE;
            case 1:
                legacyTextFieldState.keyboardActionRunner.m191runActionKlQnJC8(((ImeAction) obj).value);
                return Unit.INSTANCE;
            default:
                return Boolean.valueOf(legacyTextFieldState.keyboardActionRunner.m191runActionKlQnJC8(((ImeAction) obj).value));
        }
    }
}
