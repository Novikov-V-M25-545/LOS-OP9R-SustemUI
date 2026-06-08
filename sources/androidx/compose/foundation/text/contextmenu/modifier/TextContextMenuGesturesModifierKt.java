package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TextContextMenuGesturesModifierKt {
    public static final Modifier textContextMenuGestures(Modifier.Companion companion, Function1 function1) {
        TextContextMenuGestureElement textContextMenuGestureElement = new TextContextMenuGestureElement();
        textContextMenuGestureElement.onPreShowContextMenu = function1;
        VarHandle.storeStoreFence();
        companion.getClass();
        return textContextMenuGestureElement;
    }
}
