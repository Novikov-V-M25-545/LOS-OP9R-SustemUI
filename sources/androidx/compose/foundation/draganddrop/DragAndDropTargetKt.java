package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.draganddrop.DragAndDropTarget;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DragAndDropTargetKt {
    public static final Modifier dragAndDropTarget(Modifier modifier, Function1 function1, DragAndDropTarget dragAndDropTarget) {
        DropTargetElement dropTargetElement = new DropTargetElement();
        dropTargetElement.shouldStartDragAndDrop = function1;
        dropTargetElement.target = dragAndDropTarget;
        VarHandle.storeStoreFence();
        return modifier.then(dropTargetElement);
    }
}
