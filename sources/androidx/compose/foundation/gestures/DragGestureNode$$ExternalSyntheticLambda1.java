package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DragGestureNode$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ DragGestureNode f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DragEvent dragEvent = (DragEvent) obj;
        BufferedChannel bufferedChannel = this.f$0.channel;
        if (bufferedChannel != null) {
            ChannelResult.m2677boximpl(bufferedChannel.mo2676trySendJP2dKIU(dragEvent));
        }
        return Unit.INSTANCE;
    }
}
