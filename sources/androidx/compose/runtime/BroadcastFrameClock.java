package androidx.compose.runtime;

import androidx.collection.MutableObjectList;
import androidx.compose.runtime.internal.AtomicInt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BroadcastFrameClock implements MonotonicFrameClock {
    public MutableObjectList awaiters;
    public Throwable failureCause;
    public Object lock;
    public Recomposer$$ExternalSyntheticLambda1 onNewAwaiters;
    public AtomicInt pendingAwaitersCountUnlocked;
    public MutableObjectList spareList;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FrameAwaiter {
        public CancellableContinuationImpl continuation;
        public Function1 onFrame;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(CoroutineContext.Key key) {
        return CoroutineContext.DefaultImpls.get(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.Key key) {
        return CoroutineContext.DefaultImpls.minusKey(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineContext.DefaultImpls.plus(this, coroutineContext);
    }

    public final void sendFrame(long j) {
        int i;
        CancellableContinuationImpl cancellableContinuationImpl;
        Object objCreateFailure;
        synchronized (this.lock) {
            try {
                MutableObjectList mutableObjectList = this.awaiters;
                this.awaiters = this.spareList;
                this.spareList = mutableObjectList;
                AtomicInt atomicInt = this.pendingAwaitersCountUnlocked;
                do {
                    i = atomicInt.get();
                } while (!atomicInt.compareAndSet(i, ((((i >>> 27) & 15) + 1) & 15) << 27));
                int i2 = mutableObjectList._size;
                for (int i3 = 0; i3 < i2; i3++) {
                    FrameAwaiter frameAwaiter = (FrameAwaiter) mutableObjectList.get(i3);
                    Function1 function1 = frameAwaiter.onFrame;
                    if (function1 != null && (cancellableContinuationImpl = frameAwaiter.continuation) != null) {
                        try {
                            objCreateFailure = function1.invoke(Long.valueOf(j));
                        } catch (Throwable th) {
                            objCreateFailure = ResultKt.createFailure(th);
                        }
                        cancellableContinuationImpl.resumeWith(objCreateFailure);
                    }
                }
                mutableObjectList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock
    public final Object withFrameNanos(Continuation continuation, Function1 function1) {
        int i;
        int i2;
        int i3;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        cancellableContinuationImpl.initCancellability();
        FrameAwaiter frameAwaiter = new FrameAwaiter();
        frameAwaiter.onFrame = function1;
        frameAwaiter.continuation = cancellableContinuationImpl;
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = -1;
        synchronized (this.lock) {
            Throwable th = this.failureCause;
            if (th != null) {
                cancellableContinuationImpl.resumeWith(ResultKt.createFailure(th));
            } else {
                AtomicInt atomicInt = this.pendingAwaitersCountUnlocked;
                do {
                    i = atomicInt.get();
                    i2 = i + 1;
                } while (!atomicInt.compareAndSet(i, i2));
                boolean z = (134217727 & i2) == 1;
                ref$IntRef.element = (i2 >>> 27) & 15;
                this.awaiters.add(frameAwaiter);
                BroadcastFrameClock$withFrameNanos$2$2 broadcastFrameClock$withFrameNanos$2$2 = new BroadcastFrameClock$withFrameNanos$2$2();
                broadcastFrameClock$withFrameNanos$2$2.$awaiter = frameAwaiter;
                broadcastFrameClock$withFrameNanos$2$2.this$0 = this;
                broadcastFrameClock$withFrameNanos$2$2.$awaitersVersion = ref$IntRef;
                VarHandle.storeStoreFence();
                cancellableContinuationImpl.invokeOnCancellation(broadcastFrameClock$withFrameNanos$2$2);
                if (z) {
                    try {
                        this.onNewAwaiters.invoke();
                    } catch (Throwable th2) {
                        synchronized (this.lock) {
                            try {
                                if (this.failureCause == null) {
                                    this.failureCause = th2;
                                    MutableObjectList mutableObjectList = this.awaiters;
                                    Object[] objArr = mutableObjectList.content;
                                    int i4 = mutableObjectList._size;
                                    for (int i5 = 0; i5 < i4; i5++) {
                                        CancellableContinuationImpl cancellableContinuationImpl2 = ((FrameAwaiter) objArr[i5]).continuation;
                                        if (cancellableContinuationImpl2 != null) {
                                            cancellableContinuationImpl2.resumeWith(ResultKt.createFailure(th2));
                                        }
                                    }
                                    this.awaiters.clear();
                                    AtomicInt atomicInt2 = this.pendingAwaitersCountUnlocked;
                                    do {
                                        i3 = atomicInt2.get();
                                    } while (!atomicInt2.compareAndSet(i3, ((((i3 >>> 27) & 15) + 1) & 15) << 27));
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return result;
    }
}
