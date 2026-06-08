package androidx.compose.foundation.text;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BasicTextFieldKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ MutableState f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        MutableState mutableState = this.f$1;
        MutableState mutableState2 = this.f$2;
        TextFieldValue textFieldValue = (TextFieldValue) obj;
        mutableState.setValue(textFieldValue);
        boolean zAreEqual = Intrinsics.areEqual((String) mutableState2.getValue(), textFieldValue.annotatedString.text);
        AnnotatedString annotatedString = textFieldValue.annotatedString;
        mutableState2.setValue(annotatedString.text);
        if (!zAreEqual) {
            function1.invoke(annotatedString.text);
        }
        return Unit.INSTANCE;
    }
}
