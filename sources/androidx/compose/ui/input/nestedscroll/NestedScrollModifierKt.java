package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class NestedScrollModifierKt {
    public static final Modifier nestedScroll(Modifier modifier, NestedScrollConnection nestedScrollConnection, NestedScrollDispatcher nestedScrollDispatcher) {
        NestedScrollElement nestedScrollElement = new NestedScrollElement();
        nestedScrollElement.connection = nestedScrollConnection;
        nestedScrollElement.dispatcher = nestedScrollDispatcher;
        VarHandle.storeStoreFence();
        return modifier.then(nestedScrollElement);
    }
}
