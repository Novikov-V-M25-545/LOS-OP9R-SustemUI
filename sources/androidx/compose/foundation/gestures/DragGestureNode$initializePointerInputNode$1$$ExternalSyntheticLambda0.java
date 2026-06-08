package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.input.pointer.util.VelocityTrackerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ DragGestureNode f$0;
    public /* synthetic */ VelocityTracker f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DragGestureNode dragGestureNode = this.f$0;
        VelocityTracker velocityTracker = this.f$1;
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        PointerInputChange pointerInputChange2 = (PointerInputChange) obj2;
        Offset offset = (Offset) obj3;
        dragGestureNode.nodeOffset = 0L;
        if (((Boolean) dragGestureNode.canDrag.invoke(pointerInputChange)).booleanValue()) {
            if (!dragGestureNode.isListeningForEvents) {
                dragGestureNode.startListeningForEvents();
            }
            VelocityTrackerKt.m542addPointerInputChange0AR0LA0(velocityTracker, pointerInputChange, 0L);
            long jM383minusMKHz9U = Offset.m383minusMKHz9U(pointerInputChange2.position, offset.packedValue);
            BufferedChannel bufferedChannel = dragGestureNode.channel;
            if (bufferedChannel != null) {
                ChannelResult.m2677boximpl(bufferedChannel.mo2676trySendJP2dKIU(new DragEvent.DragStarted(jM383minusMKHz9U)));
            }
        }
        return Unit.INSTANCE;
    }
}
