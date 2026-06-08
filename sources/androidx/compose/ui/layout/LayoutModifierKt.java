package androidx.compose.ui.layout;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LayoutModifierKt {
    public static final Modifier layout(Modifier modifier, Function3 function3) {
        LayoutElement layoutElement = new LayoutElement();
        layoutElement.measure = function3;
        VarHandle.storeStoreFence();
        return modifier.then(layoutElement);
    }
}
