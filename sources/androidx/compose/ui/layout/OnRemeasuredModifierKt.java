package androidx.compose.ui.layout;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class OnRemeasuredModifierKt {
    public static final Modifier onSizeChanged(Modifier modifier, Function1 function1) {
        OnSizeChangedModifier onSizeChangedModifier = new OnSizeChangedModifier();
        onSizeChangedModifier.onSizeChanged = function1;
        VarHandle.storeStoreFence();
        return modifier.then(onSizeChangedModifier);
    }
}
