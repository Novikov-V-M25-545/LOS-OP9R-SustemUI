package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.input.pointer.util.VelocityTrackerKt;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ VelocityTracker f$0;
    public /* synthetic */ PointerInputScope f$1;
    public /* synthetic */ DragGestureNode f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        VelocityTracker velocityTracker = this.f$0;
        PointerInputScope pointerInputScope = this.f$1;
        DragGestureNode dragGestureNode = this.f$2;
        VelocityTrackerKt.m542addPointerInputChange0AR0LA0(velocityTracker, (PointerInputChange) obj, 0L);
        float maximumFlingVelocity = pointerInputScope.getViewConfiguration().getMaximumFlingVelocity();
        long jM541calculateVelocityAH228Gc = velocityTracker.m541calculateVelocityAH228Gc(VelocityKt.Velocity(maximumFlingVelocity, maximumFlingVelocity));
        velocityTracker.resetTracking();
        BufferedChannel bufferedChannel = dragGestureNode.channel;
        if (bufferedChannel != null) {
            Function3 function3 = DraggableKt.NoOpOnDragStarted;
            ChannelResult.m2677boximpl(bufferedChannel.mo2676trySendJP2dKIU(new DragEvent.DragStopped(VelocityKt.Velocity(Float.isNaN(Velocity.m777getXimpl(jM541calculateVelocityAH228Gc)) ? 0.0f : Velocity.m777getXimpl(jM541calculateVelocityAH228Gc), Float.isNaN(Velocity.m778getYimpl(jM541calculateVelocityAH228Gc)) ? 0.0f : Velocity.m778getYimpl(jM541calculateVelocityAH228Gc)))));
        }
        return Unit.INSTANCE;
    }
}
