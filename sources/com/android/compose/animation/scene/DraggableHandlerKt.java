package com.android.compose.animation.scene;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.input.pointer.PointerType;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.SwipeDirection;
import com.android.compose.animation.scene.SwipeSource;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DraggableHandlerKt {
    /* JADX INFO: renamed from: access$resolveSwipe-DrK6AWw, reason: not valid java name */
    public static final Swipe.Resolved m830access$resolveSwipeDrK6AWw(Orientation orientation, boolean z, SwipeSource.Resolved resolved, int i, PointerType pointerType) {
        SwipeDirection.Resolved resolved2;
        int iOrdinal = orientation.ordinal();
        if (iOrdinal == 0) {
            resolved2 = z ? SwipeDirection.Resolved.Up : SwipeDirection.Resolved.Down;
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            resolved2 = z ? SwipeDirection.Resolved.Left : SwipeDirection.Resolved.Right;
        }
        return new Swipe.Resolved(resolved2, i, resolved, pointerType);
    }
}
