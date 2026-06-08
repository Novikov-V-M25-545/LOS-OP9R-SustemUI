package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.internal.ClipboardUtils_androidKt;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.ui.platform.AndroidClipboard;
import androidx.compose.ui.platform.ClipEntry;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextFieldValueKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class TextFieldSelectionManager$cut$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ TextFieldSelectionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldSelectionManager$cut$1(TextFieldSelectionManager textFieldSelectionManager, Continuation continuation) {
        super(2, continuation);
        this.this$0 = textFieldSelectionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TextFieldSelectionManager$cut$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextFieldSelectionManager$cut$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (TextRange.m676getCollapsedimpl(this.this$0.getValue$foundation().selection)) {
                return unit;
            }
            TextFieldSelectionManager textFieldSelectionManager = this.this$0;
            AndroidClipboard androidClipboard = textFieldSelectionManager.clipboard;
            if (androidClipboard != null) {
                ClipEntry clipEntry = ClipboardUtils_androidKt.toClipEntry(TextFieldValueKt.getSelectedText(textFieldSelectionManager.getValue$foundation()));
                this.label = 1;
                androidClipboard.setClipEntry(clipEntry);
                if (unit == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        AnnotatedString textBeforeSelection = TextFieldValueKt.getTextBeforeSelection(this.this$0.getValue$foundation(), this.this$0.getValue$foundation().annotatedString.text.length());
        AnnotatedString textAfterSelection = TextFieldValueKt.getTextAfterSelection(this.this$0.getValue$foundation(), this.this$0.getValue$foundation().annotatedString.text.length());
        AnnotatedString.Builder builder = new AnnotatedString.Builder(textBeforeSelection);
        builder.append(textAfterSelection);
        AnnotatedString annotatedString = builder.toAnnotatedString();
        int iM679getMinimpl = TextRange.m679getMinimpl(this.this$0.getValue$foundation().selection);
        TextFieldSelectionManager textFieldSelectionManager2 = this.this$0;
        long jTextRange = TextRangeKt.TextRange(iM679getMinimpl, iM679getMinimpl);
        textFieldSelectionManager2.getClass();
        TextFieldValue textFieldValueM235createTextFieldValueFDrldGo = TextFieldSelectionManager.m235createTextFieldValueFDrldGo(annotatedString, jTextRange);
        this.this$0.onValueChange.invoke(textFieldValueM235createTextFieldValueFDrldGo);
        this.this$0.latestSelection = TextRange.m672boximpl(textFieldValueM235createTextFieldValueFDrldGo.selection);
        this.this$0.setHandleState(HandleState.None);
        this.this$0.undoManager.forceNextSnapshot = true;
        return unit;
    }
}
