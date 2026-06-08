package androidx.compose.foundation.gestures;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DraggableKt {
    public static final Function3 NoOpOnDragStarted = new DraggableKt$NoOpOnDragStarted$1(3, null);
    public static final Function3 NoOpOnDragStopped = new DraggableKt$NoOpOnDragStopped$1(3, null);

    public static Modifier draggable$default(Modifier modifier, DraggableState draggableState, Orientation orientation, boolean z, MutableInteractionSource mutableInteractionSource, boolean z2, Function3 function3, boolean z3, int i) {
        if ((i & 8) != 0) {
            mutableInteractionSource = null;
        }
        if ((i & 128) != 0) {
            z3 = false;
        }
        DraggableElement draggableElement = new DraggableElement();
        draggableElement.state = draggableState;
        draggableElement.orientation = orientation;
        draggableElement.enabled = z;
        draggableElement.interactionSource = mutableInteractionSource;
        draggableElement.startDragImmediately = z2;
        draggableElement.onDragStarted = NoOpOnDragStarted;
        draggableElement.onDragStopped = function3;
        draggableElement.reverseDirection = z3;
        VarHandle.storeStoreFence();
        return modifier.then(draggableElement);
    }
}
