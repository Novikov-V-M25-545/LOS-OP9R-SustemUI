package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FocusPropertiesKt {
    public static final Modifier focusProperties(Modifier modifier, Function1 function1) {
        FocusPropertiesKt$sam$androidx_compose_ui_focus_FocusPropertiesScope$0 focusPropertiesKt$sam$androidx_compose_ui_focus_FocusPropertiesScope$0 = new FocusPropertiesKt$sam$androidx_compose_ui_focus_FocusPropertiesScope$0();
        focusPropertiesKt$sam$androidx_compose_ui_focus_FocusPropertiesScope$0.function = function1;
        VarHandle.storeStoreFence();
        FocusPropertiesElement focusPropertiesElement = new FocusPropertiesElement();
        focusPropertiesElement.scope = focusPropertiesKt$sam$androidx_compose_ui_focus_FocusPropertiesScope$0;
        VarHandle.storeStoreFence();
        return modifier.then(focusPropertiesElement);
    }
}
