package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.EditProcessor;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputSession;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldDelegate$Companion$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ EditProcessor f$0;
    public /* synthetic */ LegacyTextFieldState$$ExternalSyntheticLambda1 f$1;
    public /* synthetic */ Ref$ObjectRef f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EditProcessor editProcessor = this.f$0;
        LegacyTextFieldState$$ExternalSyntheticLambda1 legacyTextFieldState$$ExternalSyntheticLambda1 = this.f$1;
        TextInputSession textInputSession = (TextInputSession) this.f$2.element;
        TextFieldValue textFieldValueApply = editProcessor.apply((List) obj);
        if (textInputSession != null) {
            textInputSession.updateState(null, textFieldValueApply);
        }
        legacyTextFieldState$$ExternalSyntheticLambda1.invoke(textFieldValueApply);
        return Unit.INSTANCE;
    }
}
