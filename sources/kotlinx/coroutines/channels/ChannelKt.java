package kotlinx.coroutines.channels;

import com.android.wm.shell.common.WorkSerializer$$ExternalSyntheticLambda0;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ChannelKt {
    public static final BufferedChannel Channel(int i, BufferOverflow bufferOverflow, WorkSerializer$$ExternalSyntheticLambda0 workSerializer$$ExternalSyntheticLambda0) {
        if (i == -2) {
            if (bufferOverflow != BufferOverflow.SUSPEND) {
                return new ConflatedBufferedChannel(1, bufferOverflow, workSerializer$$ExternalSyntheticLambda0);
            }
            Channel.Factory.getClass();
            return new BufferedChannel(Channel.Factory.CHANNEL_DEFAULT_CAPACITY, workSerializer$$ExternalSyntheticLambda0);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? bufferOverflow == BufferOverflow.SUSPEND ? new BufferedChannel(i, workSerializer$$ExternalSyntheticLambda0) : new ConflatedBufferedChannel(i, bufferOverflow, workSerializer$$ExternalSyntheticLambda0) : new BufferedChannel(Integer.MAX_VALUE, workSerializer$$ExternalSyntheticLambda0) : bufferOverflow == BufferOverflow.SUSPEND ? new BufferedChannel(0, workSerializer$$ExternalSyntheticLambda0) : new ConflatedBufferedChannel(1, bufferOverflow, workSerializer$$ExternalSyntheticLambda0);
        }
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            return new ConflatedBufferedChannel(1, BufferOverflow.DROP_OLDEST, workSerializer$$ExternalSyntheticLambda0);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }

    public static /* synthetic */ BufferedChannel Channel$default(int i, int i2, BufferOverflow bufferOverflow) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return Channel(i, bufferOverflow, null);
    }
}
