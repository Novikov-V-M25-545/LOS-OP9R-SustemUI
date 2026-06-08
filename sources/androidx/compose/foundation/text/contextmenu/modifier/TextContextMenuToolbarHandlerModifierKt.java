package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager$$ExternalSyntheticLambda0;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TextContextMenuToolbarHandlerModifierKt {
    public static final Modifier textContextMenuToolbarHandler(Modifier modifier, ToolbarRequesterImpl toolbarRequesterImpl, Function1 function1, Function1 function12, TextFieldSelectionManager$$ExternalSyntheticLambda0 textFieldSelectionManager$$ExternalSyntheticLambda0) {
        TextContextMenuToolbarHandlerElement textContextMenuToolbarHandlerElement = new TextContextMenuToolbarHandlerElement();
        textContextMenuToolbarHandlerElement.requester = toolbarRequesterImpl;
        textContextMenuToolbarHandlerElement.onShow = function1;
        textContextMenuToolbarHandlerElement.onHide = function12;
        textContextMenuToolbarHandlerElement.computeContentBounds = textFieldSelectionManager$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        return modifier.then(textContextMenuToolbarHandlerElement);
    }
}
