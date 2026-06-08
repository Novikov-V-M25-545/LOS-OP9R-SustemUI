package androidx.activity.compose;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OnBackInstance {
    public final BufferedChannel channel = ChannelKt.Channel$default(-2, 4, BufferOverflow.SUSPEND);
    public boolean isPredictiveBack;
    public final StandaloneCoroutine job;

    public OnBackInstance(CoroutineScope coroutineScope, boolean z, Function2 function2, PredictiveBackHandlerCallback predictiveBackHandlerCallback) {
        this.isPredictiveBack = z;
        this.job = BuildersKt.launch$default(coroutineScope, null, null, new OnBackInstance$job$1(predictiveBackHandlerCallback, function2, this, null), 3);
    }

    public final void cancel() {
        this.channel.closeOrCancelImpl(new CancellationException("onBack cancelled"), true);
        this.job.cancel(null);
    }
}
