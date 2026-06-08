package androidx.compose.runtime;

import androidx.compose.runtime.BroadcastFrameClock;
import androidx.compose.runtime.internal.AtomicInt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BroadcastFrameClock$withFrameNanos$2$2 implements Function1 {
    public /* synthetic */ BroadcastFrameClock.FrameAwaiter $awaiter;
    public /* synthetic */ Ref$IntRef $awaitersVersion;
    public /* synthetic */ BroadcastFrameClock this$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        BroadcastFrameClock.FrameAwaiter frameAwaiter = this.$awaiter;
        frameAwaiter.onFrame = null;
        frameAwaiter.continuation = null;
        AtomicInt atomicInt = this.this$0.pendingAwaitersCountUnlocked;
        int i2 = this.$awaitersVersion.element;
        do {
            i = atomicInt.get();
        } while (!atomicInt.compareAndSet(i, ((i >>> 27) & 15) == i2 ? i - 1 : i));
        return Unit.INSTANCE;
    }
}
