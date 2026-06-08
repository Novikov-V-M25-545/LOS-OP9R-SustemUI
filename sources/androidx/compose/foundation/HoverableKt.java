package androidx.compose.foundation;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class HoverableKt {
    public static Modifier hoverable$default(Modifier modifier, MutableInteractionSource mutableInteractionSource) {
        HoverableElement hoverableElement = new HoverableElement();
        hoverableElement.interactionSource = mutableInteractionSource;
        VarHandle.storeStoreFence();
        return modifier.then(hoverableElement);
    }
}
