package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.unit.Density;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.SwipeDetector;
import com.android.compose.animation.scene.SwipeSource;
import com.android.compose.animation.scene.SwipeSourceDetector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalSwipeDetector implements SwipeSourceDetector, SwipeDetector {
    public Edge.Resolved lastDirection;

    @Override // com.android.compose.animation.scene.SwipeDetector
    public final boolean detectSwipe(PointerInputChange pointerInputChange) {
        if (Float.intBitsToFloat((int) (PointerEventKt.positionChangeInternal(pointerInputChange, false) & 4294967295L)) >= 0.0f || Math.abs(Float.intBitsToFloat((int) (PointerEventKt.positionChangeInternal(pointerInputChange, false) & 4294967295L)) / Float.intBitsToFloat((int) (PointerEventKt.positionChangeInternal(pointerInputChange, false) >> 32))) <= 0.5f) {
            this.lastDirection = Float.intBitsToFloat((int) (PointerEventKt.positionChangeInternal(pointerInputChange, false) >> 32)) > 0.0f ? Edge.Resolved.Left : Edge.Resolved.Right;
            return Math.abs(Float.intBitsToFloat((int) (PointerEventKt.positionChangeInternal(pointerInputChange, false) >> 32)) / Float.intBitsToFloat((int) (PointerEventKt.positionChangeInternal(pointerInputChange, false) & 4294967295L))) > 0.5f;
        }
        this.lastDirection = Edge.Resolved.Bottom;
        return true;
    }

    @Override // com.android.compose.animation.scene.SwipeSourceDetector
    /* JADX INFO: renamed from: source-NDhlJko */
    public final SwipeSource.Resolved mo834sourceNDhlJko(long j, long j2, Density density, Orientation orientation) {
        return this.lastDirection;
    }
}
