package androidx.compose.ui.layout;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class OnLayoutRectChangedModifierKt {
    public static Modifier onLayoutRectChanged$default(Modifier modifier, Function1 function1) {
        OnLayoutRectChangedElement onLayoutRectChangedElement = new OnLayoutRectChangedElement();
        onLayoutRectChangedElement.debounceMillis = 64L;
        onLayoutRectChangedElement.callback = function1;
        VarHandle.storeStoreFence();
        return modifier.then(onLayoutRectChangedElement);
    }
}
