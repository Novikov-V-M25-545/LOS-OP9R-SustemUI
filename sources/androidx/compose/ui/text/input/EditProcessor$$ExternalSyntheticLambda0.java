package androidx.compose.ui.text.input;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EditProcessor$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ EditCommand f$0;
    public /* synthetic */ EditProcessor f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strConcat;
        StringBuilder sb;
        int i;
        EditCommand editCommand = this.f$0;
        EditProcessor editProcessor = this.f$1;
        EditCommand editCommand2 = (EditCommand) obj;
        String str = editCommand == editCommand2 ? " > " : "   ";
        editProcessor.getClass();
        if (editCommand2 instanceof CommitTextCommand) {
            sb = new StringBuilder("CommitTextCommand(text.length=");
            CommitTextCommand commitTextCommand = (CommitTextCommand) editCommand2;
            sb.append(commitTextCommand.annotatedString.text.length());
            sb.append(", newCursorPosition=");
            i = commitTextCommand.newCursorPosition;
        } else {
            if (!(editCommand2 instanceof SetComposingTextCommand)) {
                if (editCommand2 instanceof SetComposingRegionCommand) {
                    strConcat = ((SetComposingRegionCommand) editCommand2).toString();
                } else if (editCommand2 instanceof DeleteSurroundingTextCommand) {
                    strConcat = ((DeleteSurroundingTextCommand) editCommand2).toString();
                } else if (editCommand2 instanceof DeleteSurroundingTextInCodePointsCommand) {
                    strConcat = ((DeleteSurroundingTextInCodePointsCommand) editCommand2).toString();
                } else if (editCommand2 instanceof SetSelectionCommand) {
                    strConcat = ((SetSelectionCommand) editCommand2).toString();
                } else if (editCommand2 instanceof FinishComposingTextCommand) {
                    strConcat = "FinishComposingTextCommand()";
                } else if (editCommand2 instanceof DeleteAllCommand) {
                    strConcat = "DeleteAllCommand()";
                } else {
                    String simpleName = Reflection.getOrCreateKotlinClass(editCommand2.getClass()).getSimpleName();
                    if (simpleName == null) {
                        simpleName = "{anonymous EditCommand}";
                    }
                    strConcat = "Unknown EditCommand: ".concat(simpleName);
                }
                return str.concat(strConcat);
            }
            sb = new StringBuilder("SetComposingTextCommand(text.length=");
            SetComposingTextCommand setComposingTextCommand = (SetComposingTextCommand) editCommand2;
            sb.append(setComposingTextCommand.annotatedString.text.length());
            sb.append(", newCursorPosition=");
            i = setComposingTextCommand.newCursorPosition;
        }
        strConcat = IntIntPair$$ExternalSyntheticOutline0.m(sb, i, ')');
        return str.concat(strConcat);
    }
}
