package kotlinx.coroutines;

import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.concurrent.locks.LockSupport;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.CoroutineContext;
import kotlinx.atomicfu.AtomicBoolean;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.internal.LimitedDispatcherKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EventLoopImplBase extends CoroutineDispatcher implements Delay {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean shared;
    public ArrayDeque unconfinedQueue;
    public long useCount;
    public final AtomicRef _queue = AtomicFU.atomic((Object) null);
    public final AtomicRef _delayed = AtomicFU.atomic((Object) null);
    public final AtomicBoolean _isCompleted = AtomicFU.atomic(false);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DelayedResumeTask extends DelayedTask {
        public final CancellableContinuationImpl cont;

        public DelayedResumeTask(long j, CancellableContinuationImpl cancellableContinuationImpl) {
            super(j);
            this.cont = cancellableContinuationImpl;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.cont.resumeUndispatched(EventLoopImplBase.this);
        }

        @Override // kotlinx.coroutines.EventLoopImplBase.DelayedTask
        public final String toString() {
            return super.toString() + this.cont;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DelayedRunnableTask extends DelayedTask {
        public Runnable block;

        @Override // java.lang.Runnable
        public final void run() {
            this.block.run();
        }

        @Override // kotlinx.coroutines.EventLoopImplBase.DelayedTask
        public final String toString() {
            return super.toString() + this.block;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class DelayedTask implements Runnable, Comparable, DisposableHandle {
        private volatile Object _heap;
        public int index = -1;
        public long nanoTime;

        public DelayedTask(long j) {
            this.nanoTime = j;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            long j = this.nanoTime - ((DelayedTask) obj).nanoTime;
            if (j > 0) {
                return 1;
            }
            return j < 0 ? -1 : 0;
        }

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    Symbol symbol = EventLoop_commonKt.DISPOSED_TASK;
                    if (obj == symbol) {
                        return;
                    }
                    DelayedTaskQueue delayedTaskQueue = obj instanceof DelayedTaskQueue ? (DelayedTaskQueue) obj : null;
                    if (delayedTaskQueue != null) {
                        synchronized (delayedTaskQueue) {
                            Object obj2 = this._heap;
                            if ((obj2 instanceof DelayedTaskQueue ? (DelayedTaskQueue) obj2 : null) != null) {
                                delayedTaskQueue.removeAtImpl(this.index);
                            }
                        }
                    }
                    this._heap = symbol;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final int scheduleTask(long j, DelayedTaskQueue delayedTaskQueue, EventLoopImplBase eventLoopImplBase) {
            synchronized (this) {
                if (this._heap == EventLoop_commonKt.DISPOSED_TASK) {
                    return 2;
                }
                synchronized (delayedTaskQueue) {
                    try {
                        DelayedTask[] delayedTaskArr = delayedTaskQueue.a;
                        DelayedTask delayedTask = delayedTaskArr != null ? delayedTaskArr[0] : null;
                        if (eventLoopImplBase._isCompleted.getValue()) {
                            return 1;
                        }
                        if (delayedTask == null) {
                            delayedTaskQueue.timeNow = j;
                        } else {
                            long j2 = delayedTask.nanoTime;
                            if (j2 - j < 0) {
                                j = j2;
                            }
                            if (j - delayedTaskQueue.timeNow > 0) {
                                delayedTaskQueue.timeNow = j;
                            }
                        }
                        long j3 = this.nanoTime;
                        long j4 = delayedTaskQueue.timeNow;
                        if (j3 - j4 < 0) {
                            this.nanoTime = j4;
                        }
                        delayedTaskQueue.addImpl(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final void setHeap(DelayedTaskQueue delayedTaskQueue) {
            if (this._heap == EventLoop_commonKt.DISPOSED_TASK) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = delayedTaskQueue;
        }

        public String toString() {
            return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m("Delayed[nanos=", "]", this.nanoTime);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DelayedTaskQueue {
        public AtomicInt _size;
        public DelayedTask[] a;
        public long timeNow;

        public final void addImpl(DelayedTask delayedTask) {
            delayedTask.setHeap(this);
            DelayedTask[] delayedTaskArr = this.a;
            if (delayedTaskArr == null) {
                delayedTaskArr = new DelayedTask[4];
                this.a = delayedTaskArr;
            } else if (this._size.value >= delayedTaskArr.length) {
                delayedTaskArr = (DelayedTask[]) Arrays.copyOf(delayedTaskArr, this._size.value * 2);
                this.a = delayedTaskArr;
            }
            int i = this._size.value;
            this._size.value = i + 1;
            delayedTaskArr[i] = delayedTask;
            delayedTask.index = i;
            siftUpFrom(i);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:26:? A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final kotlinx.coroutines.EventLoopImplBase.DelayedTask removeAtImpl(int r8) {
            /*
                r7 = this;
                kotlinx.coroutines.EventLoopImplBase$DelayedTask[] r0 = r7.a
                r0.getClass()
                kotlinx.atomicfu.AtomicInt r1 = r7._size
                int r1 = r1.value
                r2 = -1
                int r1 = r1 + r2
                kotlinx.atomicfu.AtomicInt r3 = r7._size
                r3.value = r1
                kotlinx.atomicfu.AtomicInt r1 = r7._size
                int r1 = r1.value
                if (r8 >= r1) goto L79
                kotlinx.atomicfu.AtomicInt r1 = r7._size
                int r1 = r1.value
                r7.swap(r8, r1)
                int r1 = r8 + (-1)
                int r1 = r1 / 2
                if (r8 <= 0) goto L39
                r3 = r0[r8]
                r3.getClass()
                r4 = r0[r1]
                r4.getClass()
                int r3 = r3.compareTo(r4)
                if (r3 >= 0) goto L39
                r7.swap(r8, r1)
                r7.siftUpFrom(r1)
                goto L79
            L39:
                int r1 = r8 * 2
                int r3 = r1 + 1
                kotlinx.atomicfu.AtomicInt r4 = r7._size
                int r4 = r4.value
                if (r3 < r4) goto L44
                goto L79
            L44:
                kotlinx.coroutines.EventLoopImplBase$DelayedTask[] r4 = r7.a
                r4.getClass()
                int r1 = r1 + 2
                kotlinx.atomicfu.AtomicInt r5 = r7._size
                int r5 = r5.value
                if (r1 >= r5) goto L62
                r5 = r4[r1]
                r5.getClass()
                r6 = r4[r3]
                r6.getClass()
                int r5 = r5.compareTo(r6)
                if (r5 >= 0) goto L62
                goto L63
            L62:
                r1 = r3
            L63:
                r3 = r4[r8]
                r3.getClass()
                r4 = r4[r1]
                r4.getClass()
                int r3 = r3.compareTo(r4)
                if (r3 > 0) goto L74
                goto L79
            L74:
                r7.swap(r8, r1)
                r8 = r1
                goto L39
            L79:
                kotlinx.atomicfu.AtomicInt r8 = r7._size
                int r8 = r8.value
                r8 = r0[r8]
                r8.getClass()
                r1 = 0
                r8.setHeap(r1)
                r8.index = r2
                kotlinx.atomicfu.AtomicInt r7 = r7._size
                int r7 = r7.value
                r0[r7] = r1
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.EventLoopImplBase.DelayedTaskQueue.removeAtImpl(int):kotlinx.coroutines.EventLoopImplBase$DelayedTask");
        }

        public final void siftUpFrom(int i) {
            while (i > 0) {
                DelayedTask[] delayedTaskArr = this.a;
                delayedTaskArr.getClass();
                int i2 = (i - 1) / 2;
                DelayedTask delayedTask = delayedTaskArr[i2];
                delayedTask.getClass();
                DelayedTask delayedTask2 = delayedTaskArr[i];
                delayedTask2.getClass();
                if (delayedTask.compareTo(delayedTask2) <= 0) {
                    return;
                }
                swap(i, i2);
                i = i2;
            }
        }

        public final void swap(int i, int i2) {
            DelayedTask[] delayedTaskArr = this.a;
            delayedTaskArr.getClass();
            DelayedTask delayedTask = delayedTaskArr[i2];
            delayedTask.getClass();
            DelayedTask delayedTask2 = delayedTaskArr[i];
            delayedTask2.getClass();
            delayedTaskArr[i] = delayedTask;
            delayedTaskArr[i2] = delayedTask2;
            delayedTask.index = i;
            delayedTask2.index = i2;
        }
    }

    public final void decrementUseCount(boolean z) {
        long j = this.useCount - (z ? 4294967296L : 1L);
        this.useCount = j;
        if (j <= 0 && this.shared) {
            shutdown();
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        enqueue(runnable);
    }

    public final void dispatchUnconfined(DispatchedTask dispatchedTask) {
        ArrayDeque arrayDeque = this.unconfinedQueue;
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
            this.unconfinedQueue = arrayDeque;
        }
        arrayDeque.addLast(dispatchedTask);
    }

    public void enqueue(Runnable runnable) {
        enqueueDelayedTasks();
        if (!enqueueImpl(runnable)) {
            DefaultExecutor.INSTANCE.enqueue(runnable);
            return;
        }
        Thread thread = getThread();
        if (Thread.currentThread() != thread) {
            LockSupport.unpark(thread);
        }
    }

    public final void enqueueDelayedTasks() {
        DelayedTask delayedTaskRemoveAtImpl;
        DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue) this._delayed.value;
        if (delayedTaskQueue == null || delayedTaskQueue._size.value == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (delayedTaskQueue) {
                try {
                    DelayedTask[] delayedTaskArr = delayedTaskQueue.a;
                    DelayedTask delayedTask = delayedTaskArr != null ? delayedTaskArr[0] : null;
                    if (delayedTask != null) {
                        delayedTaskRemoveAtImpl = ((jNanoTime - delayedTask.nanoTime) > 0L ? 1 : ((jNanoTime - delayedTask.nanoTime) == 0L ? 0 : -1)) >= 0 ? enqueueImpl(delayedTask) : false ? delayedTaskQueue.removeAtImpl(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (delayedTaskRemoveAtImpl != null);
    }

    public final boolean enqueueImpl(Runnable runnable) {
        AtomicRef atomicRef = this._queue;
        while (true) {
            Object obj = atomicRef.value;
            if (this._isCompleted.getValue()) {
                return false;
            }
            if (obj == null) {
                AtomicRef atomicRef2 = this._queue;
                atomicRef2.getClass();
                if (AtomicRef.FU.compareAndSet(atomicRef2, null, runnable)) {
                    break;
                }
            } else if (obj instanceof LockFreeTaskQueueCore) {
                LockFreeTaskQueueCore lockFreeTaskQueueCore = (LockFreeTaskQueueCore) obj;
                int iAddLast = lockFreeTaskQueueCore.addLast(runnable);
                if (iAddLast == 0) {
                    break;
                }
                if (iAddLast == 1) {
                    this._queue.compareAndSet(obj, lockFreeTaskQueueCore.next());
                } else if (iAddLast == 2) {
                    return false;
                }
            } else {
                if (obj == EventLoop_commonKt.CLOSED_EMPTY) {
                    return false;
                }
                LockFreeTaskQueueCore lockFreeTaskQueueCore2 = new LockFreeTaskQueueCore(8, true);
                lockFreeTaskQueueCore2.addLast((Runnable) obj);
                lockFreeTaskQueueCore2.addLast(runnable);
                AtomicRef atomicRef3 = this._queue;
                atomicRef3.getClass();
                if (AtomicRef.FU.compareAndSet(atomicRef3, obj, lockFreeTaskQueueCore2)) {
                    break;
                }
            }
        }
        return true;
    }

    public abstract Thread getThread();

    public final void incrementUseCount(boolean z) {
        this.useCount = (z ? 4294967296L : 1L) + this.useCount;
        if (z) {
            return;
        }
        this.shared = true;
    }

    public DisposableHandle invokeOnTimeout(long j, Runnable runnable, CoroutineContext coroutineContext) {
        return DefaultExecutorKt.DefaultDelay.invokeOnTimeout(j, runnable, coroutineContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isEmpty() {
        /*
            r7 = this;
            kotlin.collections.ArrayDeque r0 = r7.unconfinedQueue
            r1 = 1
            if (r0 == 0) goto La
            boolean r0 = r0.isEmpty()
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 0
            if (r0 != 0) goto Lf
            goto L4c
        Lf:
            kotlinx.atomicfu.AtomicRef r0 = r7._delayed
            java.lang.Object r0 = r0.value
            kotlinx.coroutines.EventLoopImplBase$DelayedTaskQueue r0 = (kotlinx.coroutines.EventLoopImplBase.DelayedTaskQueue) r0
            if (r0 == 0) goto L23
            kotlinx.atomicfu.AtomicInt r0 = r0._size
            int r0 = r0.value
            if (r0 != 0) goto L1f
            r0 = r1
            goto L20
        L1f:
            r0 = r2
        L20:
            if (r0 != 0) goto L23
            goto L4c
        L23:
            kotlinx.atomicfu.AtomicRef r7 = r7._queue
            java.lang.Object r7 = r7.value
            if (r7 != 0) goto L2a
            goto L4b
        L2a:
            boolean r0 = r7 instanceof kotlinx.coroutines.internal.LockFreeTaskQueueCore
            if (r0 == 0) goto L47
            kotlinx.coroutines.internal.LockFreeTaskQueueCore r7 = (kotlinx.coroutines.internal.LockFreeTaskQueueCore) r7
            kotlinx.atomicfu.AtomicLong r7 = r7._state
            long r3 = r7.value
            r5 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r5 = r5 & r3
            int r7 = (int) r5
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r3 = r3 & r5
            r0 = 30
            long r3 = r3 >> r0
            int r0 = (int) r3
            if (r7 != r0) goto L46
            return r1
        L46:
            return r2
        L47:
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.EventLoop_commonKt.CLOSED_EMPTY
            if (r7 != r0) goto L4c
        L4b:
            return r1
        L4c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.EventLoopImplBase.isEmpty():boolean");
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final CoroutineDispatcher limitedParallelism(int i) {
        LimitedDispatcherKt.checkParallelism(i);
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        r7 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long processNextEvent() {
        /*
            r10 = this;
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.EventLoop_commonKt.CLOSED_EMPTY
            boolean r1 = r10.processUnconfinedEvent()
            r2 = 0
            if (r1 == 0) goto Lc
            goto Lad
        Lc:
            r10.enqueueDelayedTasks()
            kotlinx.atomicfu.AtomicRef r1 = r10._queue
        L11:
            java.lang.Object r4 = r1.value
            r5 = 0
            if (r4 != 0) goto L18
        L16:
            r7 = r5
            goto L47
        L18:
            boolean r6 = r4 instanceof kotlinx.coroutines.internal.LockFreeTaskQueueCore
            if (r6 == 0) goto L34
            r6 = r4
            kotlinx.coroutines.internal.LockFreeTaskQueueCore r6 = (kotlinx.coroutines.internal.LockFreeTaskQueueCore) r6
            java.lang.Object r7 = r6.removeFirstOrNull()
            kotlinx.coroutines.internal.Symbol r8 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.REMOVE_FROZEN
            if (r7 == r8) goto L2a
            java.lang.Runnable r7 = (java.lang.Runnable) r7
            goto L47
        L2a:
            kotlinx.atomicfu.AtomicRef r5 = r10._queue
            kotlinx.coroutines.internal.LockFreeTaskQueueCore r6 = r6.next()
            r5.compareAndSet(r4, r6)
            goto L11
        L34:
            if (r4 != r0) goto L37
            goto L16
        L37:
            kotlinx.atomicfu.AtomicRef r6 = r10._queue
            r6.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = kotlinx.atomicfu.AtomicRef.FU
            boolean r6 = r7.compareAndSet(r6, r4, r5)
            if (r6 == 0) goto L11
            r7 = r4
            java.lang.Runnable r7 = (java.lang.Runnable) r7
        L47:
            if (r7 == 0) goto L4d
            r7.run()
            return r2
        L4d:
            kotlin.collections.ArrayDeque r1 = r10.unconfinedQueue
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r1 != 0) goto L58
        L56:
            r8 = r6
            goto L60
        L58:
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L5f
            goto L56
        L5f:
            r8 = r2
        L60:
            int r1 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r1 != 0) goto L65
            goto Lad
        L65:
            kotlinx.atomicfu.AtomicRef r1 = r10._queue
            java.lang.Object r1 = r1.value
            if (r1 == 0) goto L8b
            boolean r4 = r1 instanceof kotlinx.coroutines.internal.LockFreeTaskQueueCore
            if (r4 == 0) goto L88
            kotlinx.coroutines.internal.LockFreeTaskQueueCore r1 = (kotlinx.coroutines.internal.LockFreeTaskQueueCore) r1
            kotlinx.atomicfu.AtomicLong r0 = r1._state
            long r0 = r0.value
            r8 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r8 = r8 & r0
            int r4 = (int) r8
            r8 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r0 = r0 & r8
            r8 = 30
            long r0 = r0 >> r8
            int r0 = (int) r0
            if (r4 != r0) goto L87
            goto L8b
        L87:
            return r2
        L88:
            if (r1 != r0) goto Lad
            goto Lb1
        L8b:
            kotlinx.atomicfu.AtomicRef r10 = r10._delayed
            java.lang.Object r10 = r10.value
            kotlinx.coroutines.EventLoopImplBase$DelayedTaskQueue r10 = (kotlinx.coroutines.EventLoopImplBase.DelayedTaskQueue) r10
            if (r10 == 0) goto Lb1
            monitor-enter(r10)
            kotlinx.coroutines.EventLoopImplBase$DelayedTask[] r0 = r10.a     // Catch: java.lang.Throwable -> L9c
            if (r0 == 0) goto L9e
            r1 = 0
            r5 = r0[r1]     // Catch: java.lang.Throwable -> L9c
            goto L9e
        L9c:
            r0 = move-exception
            goto Laf
        L9e:
            monitor-exit(r10)
            if (r5 != 0) goto La2
            goto Lb1
        La2:
            long r0 = r5.nanoTime
            long r4 = java.lang.System.nanoTime()
            long r0 = r0 - r4
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 >= 0) goto Lae
        Lad:
            return r2
        Lae:
            return r0
        Laf:
            monitor-exit(r10)
            throw r0
        Lb1:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.EventLoopImplBase.processNextEvent():long");
    }

    public final boolean processUnconfinedEvent() {
        ArrayDeque arrayDeque = this.unconfinedQueue;
        if (arrayDeque == null) {
            return false;
        }
        DispatchedTask dispatchedTask = (DispatchedTask) (arrayDeque.isEmpty() ? null : arrayDeque.removeFirst());
        if (dispatchedTask == null) {
            return false;
        }
        dispatchedTask.run();
        return true;
    }

    public void reschedule(long j, DelayedTask delayedTask) {
        DefaultExecutor.INSTANCE.schedule(j, delayedTask);
    }

    public final void schedule(long j, DelayedTask delayedTask) {
        int iScheduleTask;
        Thread thread;
        if (this._isCompleted.getValue()) {
            iScheduleTask = 1;
        } else {
            DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue) this._delayed.value;
            if (delayedTaskQueue == null) {
                AtomicRef atomicRef = this._delayed;
                DelayedTaskQueue delayedTaskQueue2 = new DelayedTaskQueue();
                delayedTaskQueue2._size = AtomicFU.atomic(0);
                delayedTaskQueue2.timeNow = j;
                VarHandle.storeStoreFence();
                atomicRef.compareAndSet(null, delayedTaskQueue2);
                Object obj = this._delayed.value;
                obj.getClass();
                delayedTaskQueue = (DelayedTaskQueue) obj;
            }
            iScheduleTask = delayedTask.scheduleTask(j, delayedTaskQueue, this);
        }
        if (iScheduleTask != 0) {
            if (iScheduleTask == 1) {
                reschedule(j, delayedTask);
                return;
            } else {
                if (iScheduleTask != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        DelayedTaskQueue delayedTaskQueue3 = (DelayedTaskQueue) this._delayed.value;
        if (delayedTaskQueue3 != null) {
            synchronized (delayedTaskQueue3) {
                DelayedTask[] delayedTaskArr = delayedTaskQueue3.a;
                delayedTask = delayedTaskArr != null ? delayedTaskArr[0] : null;
            }
        }
        if (delayedTask != delayedTask || Thread.currentThread() == (thread = getThread())) {
            return;
        }
        LockSupport.unpark(thread);
    }

    @Override // kotlinx.coroutines.Delay
    public final void scheduleResumeAfterDelay(long j, CancellableContinuationImpl cancellableContinuationImpl) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            DelayedResumeTask delayedResumeTask = new DelayedResumeTask(j2 + jNanoTime, cancellableContinuationImpl);
            schedule(jNanoTime, delayedResumeTask);
            CancellableContinuationKt.disposeOnCancellation(cancellableContinuationImpl, delayedResumeTask);
        }
    }

    public void shutdown() {
        DelayedTask delayedTaskRemoveAtImpl;
        ThreadLocalEventLoop.ref.set(null);
        this._isCompleted._value = 1;
        Symbol symbol = EventLoop_commonKt.CLOSED_EMPTY;
        AtomicRef atomicRef = this._queue;
        while (true) {
            Object obj = atomicRef.value;
            if (obj == null) {
                AtomicRef atomicRef2 = this._queue;
                atomicRef2.getClass();
                if (AtomicRef.FU.compareAndSet(atomicRef2, null, symbol)) {
                    break;
                }
            } else {
                if (obj instanceof LockFreeTaskQueueCore) {
                    ((LockFreeTaskQueueCore) obj).close();
                    break;
                }
                if (obj == symbol) {
                    break;
                }
                LockFreeTaskQueueCore lockFreeTaskQueueCore = new LockFreeTaskQueueCore(8, true);
                lockFreeTaskQueueCore.addLast((Runnable) obj);
                AtomicRef atomicRef3 = this._queue;
                atomicRef3.getClass();
                if (AtomicRef.FU.compareAndSet(atomicRef3, obj, lockFreeTaskQueueCore)) {
                    break;
                }
            }
        }
        while (processNextEvent() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue) this._delayed.value;
            if (delayedTaskQueue == null) {
                return;
            }
            synchronized (delayedTaskQueue) {
                delayedTaskRemoveAtImpl = delayedTaskQueue._size.value > 0 ? delayedTaskQueue.removeAtImpl(0) : null;
            }
            if (delayedTaskRemoveAtImpl == null) {
                return;
            } else {
                reschedule(jNanoTime, delayedTaskRemoveAtImpl);
            }
        }
    }
}
