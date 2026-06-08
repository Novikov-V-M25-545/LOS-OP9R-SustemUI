package kotlinx.coroutines.sync;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.atomicfu.AtomicLong;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.selects.SelectImplementation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SemaphoreAndMutexImpl {
    public final AtomicInt _availablePermits;
    public final AtomicLong deqIdx = AtomicFU.atomic(0L);
    public final AtomicLong enqIdx = AtomicFU.atomic(0L);
    public final AtomicRef head;
    public final SemaphoreAndMutexImpl$$ExternalSyntheticLambda0 onCancellationRelease;
    public final int permits;
    public final AtomicRef tail;

    public SemaphoreAndMutexImpl(int i, int i2) {
        this.permits = i;
        if (i <= 0) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Semaphore should have at least 1 permit, but had ").toString());
        }
        if (i2 < 0 || i2 > i) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "The number of acquired permits should be in 0..").toString());
        }
        SemaphoreSegment semaphoreSegment = new SemaphoreSegment(0L, null, 2);
        this.head = AtomicFU.atomic(semaphoreSegment);
        this.tail = AtomicFU.atomic(semaphoreSegment);
        this._availablePermits = AtomicFU.atomic(i - i2);
        SemaphoreAndMutexImpl$$ExternalSyntheticLambda0 semaphoreAndMutexImpl$$ExternalSyntheticLambda0 = new SemaphoreAndMutexImpl$$ExternalSyntheticLambda0();
        semaphoreAndMutexImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.onCancellationRelease = semaphoreAndMutexImpl$$ExternalSyntheticLambda0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        r5.resume(r3, r4.onCancellationRelease);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object acquire(kotlin.coroutines.jvm.internal.ContinuationImpl r5) {
        /*
            r4 = this;
        L0:
            kotlinx.atomicfu.AtomicInt r0 = r4._availablePermits
            r0.getClass()
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = kotlinx.atomicfu.AtomicInt.FU
            int r1 = r1.getAndDecrement(r0)
            int r2 = r4.permits
            if (r1 > r2) goto L0
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            if (r1 <= 0) goto L14
            goto L48
        L14:
            kotlin.coroutines.Continuation r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r5)
            kotlinx.coroutines.CancellableContinuationImpl r5 = kotlinx.coroutines.CancellableContinuationKt.getOrCreateCancellableContinuation(r5)
            boolean r1 = r4.addAcquireToQueue(r5)     // Catch: java.lang.Throwable -> L49
            if (r1 != 0) goto L3b
        L22:
            r0.getClass()     // Catch: java.lang.Throwable -> L49
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = kotlinx.atomicfu.AtomicInt.FU     // Catch: java.lang.Throwable -> L49
            int r1 = r1.getAndDecrement(r0)     // Catch: java.lang.Throwable -> L49
            if (r1 > r2) goto L22
            if (r1 <= 0) goto L35
            kotlinx.coroutines.sync.SemaphoreAndMutexImpl$$ExternalSyntheticLambda0 r4 = r4.onCancellationRelease     // Catch: java.lang.Throwable -> L49
            r5.resume(r3, r4)     // Catch: java.lang.Throwable -> L49
            goto L3b
        L35:
            boolean r1 = r4.addAcquireToQueue(r5)     // Catch: java.lang.Throwable -> L49
            if (r1 == 0) goto L22
        L3b:
            java.lang.Object r4 = r5.getResult()
            kotlin.coroutines.intrinsics.CoroutineSingletons r5 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r4 != r5) goto L44
            goto L45
        L44:
            r4 = r3
        L45:
            if (r4 != r5) goto L48
            return r4
        L48:
            return r3
        L49:
            r4 = move-exception
            r5.releaseClaimedReusableContinuation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.SemaphoreAndMutexImpl.acquire(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final boolean addAcquireToQueue(Waiter waiter) {
        Object objFindSegmentInternal;
        long j;
        SemaphoreSegment semaphoreSegment;
        Unit unit = Unit.INSTANCE;
        SemaphoreSegment semaphoreSegment2 = (SemaphoreSegment) this.tail.value;
        AtomicLong atomicLong = this.enqIdx;
        atomicLong.getClass();
        long andIncrement = AtomicLong.FU.getAndIncrement(atomicLong);
        SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1.INSTANCE;
        AtomicRef atomicRef = this.tail;
        long j2 = andIncrement / ((long) SemaphoreKt.SEGMENT_SIZE);
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(semaphoreSegment2, j2, semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1);
            if (!SegmentOrClosed.m2685isClosedimpl(objFindSegmentInternal)) {
                Segment segmentM2684getSegmentimpl = SegmentOrClosed.m2684getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    Segment segment = (Segment) atomicRef.value;
                    semaphoreSegment = semaphoreSegment2;
                    j = andIncrement;
                    if (segment.id >= segmentM2684getSegmentimpl.id) {
                        break loop0;
                    }
                    if (!segmentM2684getSegmentimpl.tryIncPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        break;
                    }
                    if (!AtomicRef.FU.compareAndSet(atomicRef, segment, segmentM2684getSegmentimpl)) {
                        if (segmentM2684getSegmentimpl.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                            segmentM2684getSegmentimpl.remove();
                        }
                        semaphoreSegment2 = semaphoreSegment;
                        andIncrement = j;
                    } else if (segment.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        segment.remove();
                    }
                }
            } else {
                j = andIncrement;
                break;
            }
            semaphoreSegment2 = semaphoreSegment;
            andIncrement = j;
        }
        SemaphoreSegment semaphoreSegment3 = (SemaphoreSegment) SegmentOrClosed.m2684getSegmentimpl(objFindSegmentInternal);
        int i = (int) (j % ((long) SemaphoreKt.SEGMENT_SIZE));
        AtomicRef atomicRef2 = semaphoreSegment3.acquirers.array[i];
        atomicRef2.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AtomicRef.FU;
        if (atomicReferenceFieldUpdater.compareAndSet(atomicRef2, null, waiter)) {
            waiter.invokeOnCancellation(semaphoreSegment3, i);
            return true;
        }
        Symbol symbol = SemaphoreKt.PERMIT;
        Symbol symbol2 = SemaphoreKt.TAKEN;
        AtomicRef atomicRef3 = semaphoreSegment3.acquirers.array[i];
        atomicRef3.getClass();
        if (!atomicReferenceFieldUpdater.compareAndSet(atomicRef3, symbol, symbol2)) {
            return false;
        }
        ((CancellableContinuation) waiter).resume(unit, this.onCancellationRelease);
        return true;
    }

    public final void release() {
        int i;
        int i2;
        AtomicInt atomicInt;
        Object objFindSegmentInternal;
        int i3;
        do {
            AtomicInt atomicInt2 = this._availablePermits;
            atomicInt2.getClass();
            int andIncrement = AtomicInt.FU.getAndIncrement(atomicInt2);
            if (andIncrement >= this.permits) {
                do {
                    i = this._availablePermits.value;
                    i2 = this.permits;
                    if (i <= i2) {
                        break;
                    }
                    atomicInt = this._availablePermits;
                    atomicInt.getClass();
                } while (!AtomicInt.FU.compareAndSet(atomicInt, i, i2));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.permits).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            SemaphoreSegment semaphoreSegment = (SemaphoreSegment) this.head.value;
            AtomicLong atomicLong = this.deqIdx;
            atomicLong.getClass();
            long andIncrement2 = AtomicLong.FU.getAndIncrement(atomicLong);
            long j = andIncrement2 / ((long) SemaphoreKt.SEGMENT_SIZE);
            SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1.INSTANCE;
            AtomicRef atomicRef = this.head;
            while (true) {
                objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(semaphoreSegment, j, semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1);
                if (!SegmentOrClosed.m2685isClosedimpl(objFindSegmentInternal)) {
                    Segment segmentM2684getSegmentimpl = SegmentOrClosed.m2684getSegmentimpl(objFindSegmentInternal);
                    while (true) {
                        Segment segment = (Segment) atomicRef.value;
                        if (segment.id >= segmentM2684getSegmentimpl.id) {
                            break;
                        }
                        if (!segmentM2684getSegmentimpl.tryIncPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                            break;
                        }
                        if (AtomicRef.FU.compareAndSet(atomicRef, segment, segmentM2684getSegmentimpl)) {
                            if (segment.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                                segment.remove();
                            }
                        } else if (segmentM2684getSegmentimpl.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                            segmentM2684getSegmentimpl.remove();
                        }
                    }
                } else {
                    break;
                }
            }
            SemaphoreSegment semaphoreSegment2 = (SemaphoreSegment) SegmentOrClosed.m2684getSegmentimpl(objFindSegmentInternal);
            semaphoreSegment2.cleanPrev();
            i3 = 0;
            if (semaphoreSegment2.id <= j) {
                int i4 = (int) (andIncrement2 % ((long) SemaphoreKt.SEGMENT_SIZE));
                Symbol symbol = SemaphoreKt.PERMIT;
                AtomicRef atomicRef2 = semaphoreSegment2.acquirers.array[i4];
                atomicRef2.getClass();
                Object andSet = AtomicRef.FU.getAndSet(atomicRef2, symbol);
                if (andSet == null) {
                    int i5 = SemaphoreKt.MAX_SPIN_CYCLES;
                    while (i3 < i5) {
                        if (semaphoreSegment2.acquirers.array[i4].value == SemaphoreKt.TAKEN) {
                            i3 = 1;
                            break;
                        }
                        i3++;
                    }
                    Symbol symbol2 = SemaphoreKt.PERMIT;
                    Symbol symbol3 = SemaphoreKt.BROKEN;
                    AtomicRef atomicRef3 = semaphoreSegment2.acquirers.array[i4];
                    atomicRef3.getClass();
                    i3 = !AtomicRef.FU.compareAndSet(atomicRef3, symbol2, symbol3) ? 1 : 0;
                } else if (andSet != SemaphoreKt.CANCELLED) {
                    Unit unit = Unit.INSTANCE;
                    if (andSet instanceof CancellableContinuation) {
                        CancellableContinuation cancellableContinuation = (CancellableContinuation) andSet;
                        Symbol symbolTryResume = cancellableContinuation.tryResume(unit, this.onCancellationRelease);
                        if (symbolTryResume != null) {
                            cancellableContinuation.completeResume(symbolTryResume);
                            i3 = 1;
                            break;
                            break;
                        }
                    } else {
                        if (!(andSet instanceof SelectImplementation)) {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                        if (((SelectImplementation) andSet).trySelectInternal(this, unit) == 0) {
                            i3 = 1;
                            break;
                            break;
                        }
                    }
                }
            }
        } while (i3 == 0);
    }
}
