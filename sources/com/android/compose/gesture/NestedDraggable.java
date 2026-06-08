package com.android.compose.gesture;

import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface NestedDraggable {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Controller {
        default boolean getAutoStopNestedDrags() {
            return false;
        }

        default boolean isReadyToDrag() {
            return true;
        }

        float onDrag(float f);

        Object onDragStopped(float f, Function1 function1, SuspendLambda suspendLambda);
    }

    /* JADX INFO: renamed from: onDragStarted-w4f02Oo */
    Controller mo829onDragStartedw4f02Oo(long j, float f, int i, PointerType pointerType);

    default boolean shouldConsumeNestedPostScroll(float f) {
        return true;
    }

    default boolean shouldConsumeNestedPreScroll(float f) {
        return false;
    }

    default boolean shouldStartDrag(PointerInputChange pointerInputChange) {
        return true;
    }
}
