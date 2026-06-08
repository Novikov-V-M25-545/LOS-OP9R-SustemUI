package androidx.compose.foundation.text;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BasicTextFieldKt$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ TextFieldValue f$0;
    public /* synthetic */ MutableState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TextFieldValue textFieldValue = this.f$0;
        MutableState mutableState = this.f$1;
        if (!TextRange.m675equalsimpl0(textFieldValue.selection, ((TextFieldValue) mutableState.getValue()).selection) || !Intrinsics.areEqual(textFieldValue.composition, ((TextFieldValue) mutableState.getValue()).composition)) {
            mutableState.setValue(textFieldValue);
        }
        return Unit.INSTANCE;
    }
}
