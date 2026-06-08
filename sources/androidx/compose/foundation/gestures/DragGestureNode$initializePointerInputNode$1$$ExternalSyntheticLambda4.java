package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.input.pointer.util.VelocityTrackerKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ DragGestureNode f$0;
    public /* synthetic */ Ref$LongRef f$1;
    public /* synthetic */ VelocityTracker f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DragGestureNode dragGestureNode = this.f$0;
        Ref$LongRef ref$LongRef = this.f$1;
        VelocityTracker velocityTracker = this.f$2;
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        Offset offset = (Offset) obj2;
        long jMo555localToScreenMKHz9U = DelegatableNodeKt.requireLayoutCoordinates(dragGestureNode).mo555localToScreenMKHz9U(0L);
        if (!Offset.m381equalsimpl0(jMo555localToScreenMKHz9U, ref$LongRef.element)) {
            dragGestureNode.nodeOffset = Offset.m384plusMKHz9U(dragGestureNode.nodeOffset, Offset.m383minusMKHz9U(jMo555localToScreenMKHz9U, ref$LongRef.element));
        }
        ref$LongRef.element = jMo555localToScreenMKHz9U;
        VelocityTrackerKt.m542addPointerInputChange0AR0LA0(velocityTracker, pointerInputChange, dragGestureNode.nodeOffset);
        BufferedChannel bufferedChannel = dragGestureNode.channel;
        if (bufferedChannel != null) {
            ChannelResult.m2677boximpl(bufferedChannel.mo2676trySendJP2dKIU(new DragEvent.DragDelta(offset.packedValue)));
        }
        return Unit.INSTANCE;
    }
}
