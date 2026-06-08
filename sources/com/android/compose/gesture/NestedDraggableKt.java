package com.android.compose.gesture;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class NestedDraggableKt {
    public static final Modifier nestedDraggable(Modifier modifier, NestedDraggable nestedDraggable, Orientation orientation, OverscrollEffect overscrollEffect, boolean z, boolean z2) {
        if (overscrollEffect != null) {
            modifier = modifier.then(OverscrollKt.overscroll(Modifier.Companion, overscrollEffect));
        }
        NestedDraggableElement nestedDraggableElement = new NestedDraggableElement();
        nestedDraggableElement.draggable = nestedDraggable;
        nestedDraggableElement.orientation = orientation;
        nestedDraggableElement.overscrollEffect = overscrollEffect;
        nestedDraggableElement.enabled = z;
        nestedDraggableElement.nestedDragsEnabled = z2;
        VarHandle.storeStoreFence();
        return modifier.then(nestedDraggableElement);
    }
}
