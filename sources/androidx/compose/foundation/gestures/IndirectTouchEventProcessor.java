package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.util.VelocityTracker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IndirectTouchEventProcessor {
    public boolean hasCrossedTouchSlop;
    public DragGestureNode$$ExternalSyntheticLambda1 onDragEvent;
    public long positionAccumulator;
    public long previousIndirectTouchPosition;
    public long startEventPosition;
    public DragGestureNode$$ExternalSyntheticLambda0 startGestureTrigger;
    public TouchInputEventSmoother touchInputEventSmoother;
    public VelocityTracker velocityTracker;

    public final void resetProcessor() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.resetTracking();
        }
        this.hasCrossedTouchSlop = false;
        this.previousIndirectTouchPosition = 0L;
        this.positionAccumulator = 0L;
        this.startEventPosition = 0L;
    }
}
