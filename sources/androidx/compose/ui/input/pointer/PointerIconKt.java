package androidx.compose.ui.input.pointer;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PointerIconKt {
    public static Modifier pointerHoverIcon$default(Modifier modifier, PointerIcon pointerIcon) {
        PointerHoverIconModifierElement pointerHoverIconModifierElement = new PointerHoverIconModifierElement();
        pointerHoverIconModifierElement.icon = pointerIcon;
        VarHandle.storeStoreFence();
        return modifier.then(pointerHoverIconModifierElement);
    }
}
