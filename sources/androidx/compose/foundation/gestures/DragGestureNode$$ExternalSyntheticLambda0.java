package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DragGestureNode$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DragGestureNode f$0;

    public /* synthetic */ DragGestureNode$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        DragGestureNode dragGestureNode = this.f$0;
        switch (i) {
            case 0:
                if (!dragGestureNode.isListeningForEvents) {
                    dragGestureNode.startListeningForEvents();
                }
                return Unit.INSTANCE;
            case 1:
                BufferedChannel bufferedChannel = dragGestureNode.channel;
                if (bufferedChannel != null) {
                    ChannelResult.m2677boximpl(bufferedChannel.mo2676trySendJP2dKIU(DragEvent.DragCancelled.INSTANCE));
                }
                return Unit.INSTANCE;
            default:
                return Boolean.valueOf(!dragGestureNode.startDragImmediately());
        }
    }
}
