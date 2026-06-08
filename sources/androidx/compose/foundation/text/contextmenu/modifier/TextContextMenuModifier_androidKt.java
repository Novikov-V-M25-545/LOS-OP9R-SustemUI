package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TextContextMenuModifier_androidKt {
    public static final Modifier addTextContextMenuComponentsWithContext(Modifier modifier, Function2 function2) {
        AddTextContextMenuDataComponentsWithContextElement addTextContextMenuDataComponentsWithContextElement = new AddTextContextMenuDataComponentsWithContextElement();
        addTextContextMenuDataComponentsWithContextElement.builder = function2;
        VarHandle.storeStoreFence();
        return modifier.then(addTextContextMenuDataComponentsWithContextElement);
    }
}
