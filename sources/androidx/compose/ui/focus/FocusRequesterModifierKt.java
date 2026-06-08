package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FocusRequesterModifierKt {
    public static final Modifier focusRequester(Modifier modifier, FocusRequester focusRequester) {
        FocusRequesterElement focusRequesterElement = new FocusRequesterElement();
        focusRequesterElement.focusRequester = focusRequester;
        VarHandle.storeStoreFence();
        return modifier.then(focusRequesterElement);
    }
}
