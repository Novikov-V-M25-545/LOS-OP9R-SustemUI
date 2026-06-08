package androidx.compose.runtime;

import androidx.compose.runtime.MonotonicFrameClock;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MonotonicFrameClockKt {

    /* JADX INFO: renamed from: androidx.compose.runtime.MonotonicFrameClockKt$withFrameMillis$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Function1 {
        public /* synthetic */ Function1 $onFrame;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return this.$onFrame.invoke(Long.valueOf(((Number) obj).longValue() / 1000000));
        }
    }

    public static final MonotonicFrameClock getMonotonicFrameClock(CoroutineContext coroutineContext) {
        MonotonicFrameClock monotonicFrameClock = (MonotonicFrameClock) coroutineContext.get(MonotonicFrameClock.Key.$$INSTANCE);
        if (monotonicFrameClock != null) {
            return monotonicFrameClock;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    public static final Object withFrameMillis(Function1 function1, ContinuationImpl continuationImpl) {
        MonotonicFrameClock monotonicFrameClock = getMonotonicFrameClock(continuationImpl.getContext());
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$onFrame = function1;
        VarHandle.storeStoreFence();
        return monotonicFrameClock.withFrameNanos(continuationImpl, anonymousClass2);
    }
}
