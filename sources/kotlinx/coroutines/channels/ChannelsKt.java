package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ChannelsKt {
    public static final void cancelConsumed(Channel channel, Throwable th) {
        CancellationException CancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (CancellationException == null) {
            CancellationException = ExceptionsKt.CancellationException("Channel was consumed, consumer had failed", th);
        }
        channel.cancel(CancellationException);
    }

    public static final void trySendBlocking(SendChannel sendChannel, Object obj) {
        Object objMo2676trySendJP2dKIU = sendChannel.mo2676trySendJP2dKIU(obj);
        if (!(objMo2676trySendJP2dKIU instanceof ChannelResult.Failed)) {
        } else {
            Object obj2 = ((ChannelResult) BuildersKt.runBlocking(EmptyCoroutineContext.INSTANCE, new ChannelsKt__ChannelsKt$trySendBlocking$2(sendChannel, obj, null))).holder;
        }
    }
}
