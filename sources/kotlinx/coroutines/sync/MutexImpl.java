package kotlinx.coroutines.sync;

import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MutexImpl extends SemaphoreAndMutexImpl implements Mutex {
    public AtomicRef owner;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CancellableContinuationWithOwner implements CancellableContinuation, Waiter {
        public CancellableContinuationImpl cont;
        public /* synthetic */ MutexImpl this$0;

        @Override // kotlinx.coroutines.CancellableContinuation
        public final boolean cancel(Throwable th) {
            return this.cont.cancel(th);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final void completeResume(Object obj) {
            this.cont.completeResume(obj);
        }

        @Override // kotlin.coroutines.Continuation
        public final CoroutineContext getContext() {
            return this.cont.context;
        }

        @Override // kotlinx.coroutines.Waiter
        public final void invokeOnCancellation(Segment segment, int i) {
            this.cont.invokeOnCancellation(segment, i);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final boolean isActive() {
            return this.cont.isActive();
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final void resume(Object obj, Function3 function3) {
            MutexImpl mutexImpl = this.this$0;
            mutexImpl.owner.value = null;
            CancellableContinuationImpl cancellableContinuationImpl = this.cont;
            MutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda0 mutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda0 = new MutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda0();
            mutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda0.f$0 = mutexImpl;
            mutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            cancellableContinuationImpl.resume(mutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda0);
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object obj) {
            this.cont.resumeWith(obj);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final Symbol tryResume(Object obj, Function3 function3) {
            MutexImpl mutexImpl = this.this$0;
            CancellableContinuationImpl cancellableContinuationImpl = this.cont;
            MutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda1 mutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda1 = new MutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda1();
            mutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda1.f$0 = mutexImpl;
            mutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda1.f$1 = this;
            VarHandle.storeStoreFence();
            Symbol symbolTryResumeImpl = cancellableContinuationImpl.tryResumeImpl((Unit) obj, mutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda1);
            if (symbolTryResumeImpl != null) {
                mutexImpl.owner.value = null;
            }
            return symbolTryResumeImpl;
        }
    }

    public final boolean isLocked() {
        return Math.max(this._availablePermits.value, 0) == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        r4 = r1.this$0;
        r4.owner.value = null;
        r2 = r1.cont;
        r3 = new kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda0();
        r3.f$0 = r4;
        r3.f$1 = r1;
        java.lang.invoke.VarHandle.storeStoreFence();
        r2.resume(r3);
     */
    @Override // kotlinx.coroutines.sync.Mutex
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object lock(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            boolean r1 = r4.tryLock()
            if (r1 == 0) goto L9
            goto L5a
        L9:
            kotlin.coroutines.Continuation r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r5)
            kotlinx.coroutines.CancellableContinuationImpl r5 = kotlinx.coroutines.CancellableContinuationKt.getOrCreateCancellableContinuation(r5)
            kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner r1 = new kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner     // Catch: java.lang.Throwable -> L5b
            r1.<init>()     // Catch: java.lang.Throwable -> L5b
            r1.this$0 = r4     // Catch: java.lang.Throwable -> L5b
            r1.cont = r5     // Catch: java.lang.Throwable -> L5b
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L5b
        L1d:
            kotlinx.atomicfu.AtomicInt r2 = r4._availablePermits     // Catch: java.lang.Throwable -> L5b
            r2.getClass()     // Catch: java.lang.Throwable -> L5b
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = kotlinx.atomicfu.AtomicInt.FU     // Catch: java.lang.Throwable -> L5b
            int r2 = r3.getAndDecrement(r2)     // Catch: java.lang.Throwable -> L5b
            int r3 = r4.permits     // Catch: java.lang.Throwable -> L5b
            if (r2 > r3) goto L1d
            if (r2 <= 0) goto L47
            kotlinx.coroutines.sync.MutexImpl r4 = r1.this$0     // Catch: java.lang.Throwable -> L5b
            kotlinx.atomicfu.AtomicRef r2 = r4.owner     // Catch: java.lang.Throwable -> L5b
            r3 = 0
            r2.value = r3     // Catch: java.lang.Throwable -> L5b
            kotlinx.coroutines.CancellableContinuationImpl r2 = r1.cont     // Catch: java.lang.Throwable -> L5b
            kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda0 r3 = new kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L5b
            r3.<init>()     // Catch: java.lang.Throwable -> L5b
            r3.f$0 = r4     // Catch: java.lang.Throwable -> L5b
            r3.f$1 = r1     // Catch: java.lang.Throwable -> L5b
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L5b
            r2.resume(r3)     // Catch: java.lang.Throwable -> L5b
            goto L4d
        L47:
            boolean r2 = r4.addAcquireToQueue(r1)     // Catch: java.lang.Throwable -> L5b
            if (r2 == 0) goto L1d
        L4d:
            java.lang.Object r4 = r5.getResult()
            kotlin.coroutines.intrinsics.CoroutineSingletons r5 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r4 != r5) goto L56
            goto L57
        L56:
            r4 = r0
        L57:
            if (r4 != r5) goto L5a
            return r4
        L5a:
            return r0
        L5b:
            r4 = move-exception
            r5.releaseClaimedReusableContinuation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.MutexImpl.lock(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String toString() {
        String hexAddress = DebugStringsKt.getHexAddress(this);
        boolean zIsLocked = isLocked();
        Object obj = this.owner.value;
        StringBuilder sbM = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("Mutex@", hexAddress, "[isLocked=", zIsLocked, ",owner=");
        sbM.append(obj);
        sbM.append("]");
        return sbM.toString();
    }

    public final boolean tryLock() {
        int i;
        int i2;
        AtomicInt atomicInt;
        while (true) {
            int i3 = this._availablePermits.value;
            if (i3 > this.permits) {
                do {
                    i = this._availablePermits.value;
                    i2 = this.permits;
                    if (i > i2) {
                        atomicInt = this._availablePermits;
                        atomicInt.getClass();
                    }
                } while (!AtomicInt.FU.compareAndSet(atomicInt, i, i2));
            } else {
                if (i3 <= 0) {
                    return false;
                }
                AtomicInt atomicInt2 = this._availablePermits;
                atomicInt2.getClass();
                if (AtomicInt.FU.compareAndSet(atomicInt2, i3, i3 - 1)) {
                    this.owner.value = null;
                    return true;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final void unlock(Object obj) {
        while (isLocked()) {
            Object obj2 = this.owner.value;
            Symbol symbol = MutexKt.NO_OWNER;
            if (obj2 != symbol) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                AtomicRef atomicRef = this.owner;
                atomicRef.getClass();
                if (AtomicRef.FU.compareAndSet(atomicRef, obj2, symbol)) {
                    release();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }
}
