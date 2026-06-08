package androidx.compose.foundation.text.selection;

import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextFieldSelectionManager f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        TextFieldSelectionManager textFieldSelectionManager = this.f$0;
        switch (i) {
            case 0:
                break;
            case 1:
                TextFieldValue textFieldValueM235createTextFieldValueFDrldGo = TextFieldSelectionManager.m235createTextFieldValueFDrldGo(textFieldSelectionManager.getValue$foundation().annotatedString, TextRangeKt.TextRange(0, textFieldSelectionManager.getValue$foundation().annotatedString.text.length()));
                textFieldSelectionManager.onValueChange.invoke(textFieldValueM235createTextFieldValueFDrldGo);
                long j = textFieldValueM235createTextFieldValueFDrldGo.selection;
                textFieldSelectionManager.latestSelection = TextRange.m672boximpl(j);
                textFieldSelectionManager.oldValue = TextFieldValue.m699copy3r_uNRQ$default(textFieldSelectionManager.oldValue, null, j, 5);
                textFieldSelectionManager.enterSelectionMode$foundation(true);
                break;
            default:
                Function0 function0 = textFieldSelectionManager.requestAutofillAction;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
