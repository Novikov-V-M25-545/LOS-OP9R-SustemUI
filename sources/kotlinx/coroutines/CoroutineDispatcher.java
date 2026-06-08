package kotlinx.coroutines;

import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.ContinuationInterceptor$Key;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.coroutines.internal.DispatchedContinuationKt;
import kotlinx.coroutines.internal.LimitedDispatcher;
import kotlinx.coroutines.internal.LimitedDispatcherKt;
import kotlinx.coroutines.internal.LockFreeTaskQueue;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CoroutineDispatcher extends AbstractCoroutineContextElement implements CoroutineContext.Element {
    public static final Key Key;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Key implements CoroutineContext.Key {
        public Function1 safeCast;
        public CoroutineContext.Key topmostKey;
    }

    static {
        CoroutineDispatcher$Key$$ExternalSyntheticLambda0 coroutineDispatcher$Key$$ExternalSyntheticLambda0 = new CoroutineDispatcher$Key$$ExternalSyntheticLambda0();
        Key key = new Key();
        key.safeCast = coroutineDispatcher$Key$$ExternalSyntheticLambda0;
        key.topmostKey = ContinuationInterceptor$Key.$$INSTANCE;
        VarHandle.storeStoreFence();
        Key = key;
    }

    public CoroutineDispatcher() {
        super(ContinuationInterceptor$Key.$$INSTANCE);
    }

    public abstract void dispatch(CoroutineContext coroutineContext, Runnable runnable);

    public void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        DispatchedContinuationKt.safeDispatch(this, coroutineContext, runnable);
    }

    @Override // kotlin.coroutines.AbstractCoroutineContextElement, kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(CoroutineContext.Key key) {
        CoroutineContext.Element element;
        if (key instanceof Key) {
            Key key2 = (Key) key;
            CoroutineContext.Key key3 = this.key;
            if ((key3 == key2 || key2.topmostKey == key3) && (element = (CoroutineContext.Element) key2.safeCast.invoke(this)) != null) {
                return element;
            }
        } else if (ContinuationInterceptor$Key.$$INSTANCE == key) {
            return this;
        }
        return null;
    }

    public boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        return !(this instanceof Unconfined);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CoroutineDispatcher limitedParallelism(int i) {
        LimitedDispatcherKt.checkParallelism(i);
        LimitedDispatcher limitedDispatcher = new LimitedDispatcher();
        Delay delay = this instanceof Delay ? (Delay) this : null;
        if (delay == null) {
            delay = DefaultExecutorKt.DefaultDelay;
        }
        limitedDispatcher.$$delegate_0 = delay;
        limitedDispatcher.dispatcher = this;
        limitedDispatcher.parallelism = i;
        limitedDispatcher.runningWorkers = AtomicFU.atomic(0);
        limitedDispatcher.queue = new LockFreeTaskQueue();
        limitedDispatcher.workerAllocationLock = new Object();
        VarHandle.storeStoreFence();
        return limitedDispatcher;
    }

    @Override // kotlin.coroutines.AbstractCoroutineContextElement, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.Key key) {
        if (!(key instanceof Key)) {
            return ContinuationInterceptor$Key.$$INSTANCE == key ? EmptyCoroutineContext.INSTANCE : this;
        }
        Key key2 = (Key) key;
        CoroutineContext.Key key3 = this.key;
        return ((key3 == key2 || key2.topmostKey == key3) && ((CoroutineContext.Element) key2.safeCast.invoke(this)) != null) ? EmptyCoroutineContext.INSTANCE : this;
    }

    public String toString() {
        return AbstractResolvableFuture$$ExternalSyntheticOutline0.m(getClass().getSimpleName(), "@", DebugStringsKt.getHexAddress(this));
    }
}
