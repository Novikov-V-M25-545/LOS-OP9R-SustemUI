package kotlinx.coroutines.scheduling;

import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import java.io.Closeable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.atomicfu.AtomicBoolean;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.atomicfu.AtomicLong;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.internal.ResizableAtomicArray;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CoroutineScheduler implements Executor, Closeable {
    public static final Symbol NOT_IN_STACK = new Symbol("NOT_IN_STACK");
    public AtomicBoolean _isTerminated;
    public AtomicLong controlState;
    public int corePoolSize;
    public GlobalQueue globalBlockingQueue;
    public GlobalQueue globalCpuQueue;
    public long idleWorkerKeepAliveNs;
    public int maxPoolSize;
    public AtomicLong parkedWorkersStack;
    public String schedulerName;
    public ResizableAtomicArray workers;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Worker extends Thread {
        private volatile int indexInArray;
        public final WorkQueue localQueue;
        public boolean mayHaveLocalTasks;
        public long minDelayUntilStealableTaskNs;
        private volatile Object nextParkedWorker;
        public int rngState;
        public WorkerState state;
        public final Ref$ObjectRef stolenTask;
        public long terminationDeadline;
        public final AtomicInt workerCtl;

        public Worker(int i) {
            setDaemon(true);
            setContextClassLoader(CoroutineScheduler.class.getClassLoader());
            WorkQueue workQueue = new WorkQueue();
            workQueue.buffer = new AtomicReferenceArray(128);
            workQueue.lastScheduledTask = AtomicFU.atomic((Object) null);
            workQueue.producerIndex = AtomicFU.atomic(0);
            workQueue.consumerIndex = AtomicFU.atomic(0);
            workQueue.blockingTasksInBuffer = AtomicFU.atomic(0);
            VarHandle.storeStoreFence();
            this.localQueue = workQueue;
            this.stolenTask = new Ref$ObjectRef();
            this.state = WorkerState.DORMANT;
            this.workerCtl = AtomicFU.atomic(0);
            this.nextParkedWorker = CoroutineScheduler.NOT_IN_STACK;
            int iNanoTime = (int) System.nanoTime();
            this.rngState = iNanoTime == 0 ? 42 : iNanoTime;
            setIndexInArray(i);
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0068 A[RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final kotlinx.coroutines.scheduling.Task findTask(boolean r11) {
            /*
                r10 = this;
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = r10.state
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.CPU_ACQUIRED
                r2 = 0
                r3 = 1
                if (r0 != r1) goto La
                goto L81
            La:
                kotlinx.coroutines.scheduling.CoroutineScheduler r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.this
                kotlinx.atomicfu.AtomicLong r1 = r0.controlState
            Le:
                long r6 = r1.value
                r4 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
                long r4 = r4 & r6
                r8 = 42
                long r4 = r4 >> r8
                int r4 = (int) r4
                if (r4 != 0) goto L69
                kotlinx.coroutines.scheduling.WorkQueue r11 = r10.localQueue
            L1e:
                kotlinx.atomicfu.AtomicRef r0 = r11.lastScheduledTask
                java.lang.Object r0 = r0.value
                kotlinx.coroutines.scheduling.Task r0 = (kotlinx.coroutines.scheduling.Task) r0
                if (r0 != 0) goto L27
                goto L3a
            L27:
                boolean r1 = r0.taskContext
                if (r1 != r3) goto L3a
                kotlinx.atomicfu.AtomicRef r1 = r11.lastScheduledTask
                r1.getClass()
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = kotlinx.atomicfu.AtomicRef.FU
                boolean r1 = r4.compareAndSet(r1, r0, r2)
                if (r1 == 0) goto L1e
                r2 = r0
                goto L54
            L3a:
                kotlinx.atomicfu.AtomicInt r0 = r11.consumerIndex
                int r0 = r0.value
                kotlinx.atomicfu.AtomicInt r1 = r11.producerIndex
                int r1 = r1.value
            L42:
                if (r0 == r1) goto L54
                kotlinx.atomicfu.AtomicInt r4 = r11.blockingTasksInBuffer
                int r4 = r4.value
                if (r4 != 0) goto L4b
                goto L54
            L4b:
                int r1 = r1 + (-1)
                kotlinx.coroutines.scheduling.Task r4 = r11.tryExtractFromTheMiddle(r1, r3)
                if (r4 == 0) goto L42
                r2 = r4
            L54:
                if (r2 != 0) goto L68
                kotlinx.coroutines.scheduling.CoroutineScheduler r11 = kotlinx.coroutines.scheduling.CoroutineScheduler.this
                kotlinx.coroutines.scheduling.GlobalQueue r11 = r11.globalBlockingQueue
                java.lang.Object r11 = r11.removeFirstOrNull()
                kotlinx.coroutines.scheduling.Task r11 = (kotlinx.coroutines.scheduling.Task) r11
                if (r11 != 0) goto L67
                kotlinx.coroutines.scheduling.Task r10 = r10.trySteal(r3)
                return r10
            L67:
                return r11
            L68:
                return r2
            L69:
                r4 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
                long r8 = r6 - r4
                kotlinx.atomicfu.AtomicLong r5 = r0.controlState
                r5.getClass()
                java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = kotlinx.atomicfu.AtomicLong.FU
                boolean r4 = r4.compareAndSet(r5, r6, r8)
                if (r4 == 0) goto Le
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.CPU_ACQUIRED
                r10.state = r0
            L81:
                if (r11 == 0) goto Lbb
                kotlinx.coroutines.scheduling.CoroutineScheduler r11 = kotlinx.coroutines.scheduling.CoroutineScheduler.this
                int r11 = r11.corePoolSize
                int r11 = r11 * 2
                int r11 = r10.nextInt(r11)
                if (r11 != 0) goto L90
                goto L91
            L90:
                r3 = 0
            L91:
                if (r3 == 0) goto L9a
                kotlinx.coroutines.scheduling.Task r11 = r10.pollGlobalQueues()
                if (r11 == 0) goto L9a
                return r11
            L9a:
                kotlinx.coroutines.scheduling.WorkQueue r11 = r10.localQueue
                kotlinx.atomicfu.AtomicRef r0 = r11.lastScheduledTask
                r0.getClass()
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.atomicfu.AtomicRef.FU
                java.lang.Object r0 = r1.getAndSet(r0, r2)
                kotlinx.coroutines.scheduling.Task r0 = (kotlinx.coroutines.scheduling.Task) r0
                if (r0 != 0) goto Laf
                kotlinx.coroutines.scheduling.Task r0 = r11.pollBuffer()
            Laf:
                if (r0 == 0) goto Lb2
                return r0
            Lb2:
                if (r3 != 0) goto Lc2
                kotlinx.coroutines.scheduling.Task r11 = r10.pollGlobalQueues()
                if (r11 == 0) goto Lc2
                return r11
            Lbb:
                kotlinx.coroutines.scheduling.Task r11 = r10.pollGlobalQueues()
                if (r11 == 0) goto Lc2
                return r11
            Lc2:
                r11 = 3
                kotlinx.coroutines.scheduling.Task r10 = r10.trySteal(r11)
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.CoroutineScheduler.Worker.findTask(boolean):kotlinx.coroutines.scheduling.Task");
        }

        public final int getIndexInArray() {
            return this.indexInArray;
        }

        public final Object getNextParkedWorker() {
            return this.nextParkedWorker;
        }

        public final int nextInt(int i) {
            int i2 = this.rngState;
            int i3 = i2 ^ (i2 << 13);
            int i4 = i3 ^ (i3 >> 17);
            int i5 = i4 ^ (i4 << 5);
            this.rngState = i5;
            int i6 = i - 1;
            return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
        }

        public final Task pollGlobalQueues() {
            if (nextInt(2) == 0) {
                Task task = (Task) CoroutineScheduler.this.globalCpuQueue.removeFirstOrNull();
                return task != null ? task : (Task) CoroutineScheduler.this.globalBlockingQueue.removeFirstOrNull();
            }
            Task task2 = (Task) CoroutineScheduler.this.globalBlockingQueue.removeFirstOrNull();
            return task2 != null ? task2 : (Task) CoroutineScheduler.this.globalCpuQueue.removeFirstOrNull();
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            boolean z = false;
            loop0: while (true) {
                boolean z2 = z;
                while (!CoroutineScheduler.this._isTerminated.getValue()) {
                    WorkerState workerState = this.state;
                    WorkerState workerState2 = WorkerState.TERMINATED;
                    if (workerState == workerState2) {
                        break loop0;
                    }
                    Task taskFindTask = findTask(this.mayHaveLocalTasks);
                    if (taskFindTask != null) {
                        this.minDelayUntilStealableTaskNs = 0L;
                        this.terminationDeadline = 0L;
                        if (this.state == WorkerState.PARKING) {
                            this.state = WorkerState.BLOCKING;
                        }
                        if (taskFindTask.taskContext) {
                            if (tryReleaseCpu(WorkerState.BLOCKING)) {
                                CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
                                if (!coroutineScheduler.tryUnpark() && !coroutineScheduler.tryCreateWorker(coroutineScheduler.controlState.value)) {
                                    coroutineScheduler.tryUnpark();
                                }
                            }
                            try {
                                taskFindTask.run();
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                            }
                            CoroutineScheduler.this.controlState.addAndGet(-2097152L);
                            if (this.state != workerState2) {
                                this.state = WorkerState.DORMANT;
                            }
                        } else {
                            try {
                                taskFindTask.run();
                            } catch (Throwable th2) {
                                Thread threadCurrentThread2 = Thread.currentThread();
                                threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                            }
                        }
                    } else {
                        this.mayHaveLocalTasks = z;
                        if (this.minDelayUntilStealableTaskNs == 0) {
                            Object obj = this.nextParkedWorker;
                            Symbol symbol = CoroutineScheduler.NOT_IN_STACK;
                            if (obj != symbol) {
                                this.workerCtl.value = -1;
                                while (this.nextParkedWorker != CoroutineScheduler.NOT_IN_STACK && this.workerCtl.value == -1 && !CoroutineScheduler.this._isTerminated.getValue()) {
                                    WorkerState workerState3 = this.state;
                                    WorkerState workerState4 = WorkerState.TERMINATED;
                                    if (workerState3 == workerState4) {
                                        break;
                                    }
                                    tryReleaseCpu(WorkerState.PARKING);
                                    Thread.interrupted();
                                    if (this.terminationDeadline == 0) {
                                        this.terminationDeadline = System.nanoTime() + CoroutineScheduler.this.idleWorkerKeepAliveNs;
                                    }
                                    LockSupport.parkNanos(CoroutineScheduler.this.idleWorkerKeepAliveNs);
                                    if (System.nanoTime() - this.terminationDeadline >= 0) {
                                        this.terminationDeadline = 0L;
                                        CoroutineScheduler coroutineScheduler2 = CoroutineScheduler.this;
                                        synchronized (coroutineScheduler2.workers) {
                                            try {
                                                if (!coroutineScheduler2._isTerminated.getValue()) {
                                                    if (((int) (coroutineScheduler2.controlState.value & 2097151)) > coroutineScheduler2.corePoolSize) {
                                                        AtomicInt atomicInt = this.workerCtl;
                                                        atomicInt.getClass();
                                                        if (AtomicInt.FU.compareAndSet(atomicInt, -1, 1)) {
                                                            int i = this.indexInArray;
                                                            setIndexInArray(z ? 1 : 0);
                                                            coroutineScheduler2.parkedWorkersStackTopUpdate(this, i, z ? 1 : 0);
                                                            AtomicLong atomicLong = coroutineScheduler2.controlState;
                                                            atomicLong.getClass();
                                                            int andDecrement = (int) (AtomicLong.FU.getAndDecrement(atomicLong) & 2097151);
                                                            if (andDecrement != i) {
                                                                Object obj2 = coroutineScheduler2.workers.get(andDecrement);
                                                                obj2.getClass();
                                                                Worker worker = (Worker) obj2;
                                                                coroutineScheduler2.workers.setSynchronized(i, worker);
                                                                worker.setIndexInArray(i);
                                                                coroutineScheduler2.parkedWorkersStackTopUpdate(worker, andDecrement, i);
                                                            }
                                                            coroutineScheduler2.workers.setSynchronized(andDecrement, null);
                                                            this.state = workerState4;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                    }
                                }
                            } else {
                                CoroutineScheduler coroutineScheduler3 = CoroutineScheduler.this;
                                if (this.nextParkedWorker == symbol) {
                                    AtomicLong atomicLong2 = coroutineScheduler3.parkedWorkersStack;
                                    while (true) {
                                        long j = atomicLong2.value;
                                        int i2 = this.indexInArray;
                                        this.nextParkedWorker = coroutineScheduler3.workers.get((int) (j & 2097151));
                                        AtomicLong atomicLong3 = coroutineScheduler3.parkedWorkersStack;
                                        CoroutineScheduler coroutineScheduler4 = coroutineScheduler3;
                                        long j2 = ((2097152 + j) & (-2097152)) | ((long) i2);
                                        atomicLong3.getClass();
                                        if (AtomicLong.FU.compareAndSet(atomicLong3, j, j2)) {
                                            break;
                                        } else {
                                            coroutineScheduler3 = coroutineScheduler4;
                                        }
                                    }
                                }
                            }
                            z = false;
                        } else if (z2) {
                            tryReleaseCpu(WorkerState.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.minDelayUntilStealableTaskNs);
                            this.minDelayUntilStealableTaskNs = 0L;
                        } else {
                            z2 = true;
                        }
                    }
                }
                break loop0;
            }
            tryReleaseCpu(WorkerState.TERMINATED);
        }

        public final void setIndexInArray(int i) {
            setName(CoroutineScheduler.this.schedulerName + "-worker-" + (i == 0 ? "TERMINATED" : String.valueOf(i)));
            this.indexInArray = i;
        }

        public final void setNextParkedWorker(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean tryReleaseCpu(WorkerState workerState) {
            WorkerState workerState2 = this.state;
            boolean z = workerState2 == WorkerState.CPU_ACQUIRED;
            if (z) {
                CoroutineScheduler.this.controlState.addAndGet(4398046511104L);
            }
            if (workerState2 != workerState) {
                this.state = workerState;
            }
            return z;
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x0088, code lost:
        
            r7 = -2;
         */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00c1  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x00b8 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final kotlinx.coroutines.scheduling.Task trySteal(int r25) {
            /*
                Method dump skipped, instruction units count: 229
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.CoroutineScheduler.Worker.trySteal(int):kotlinx.coroutines.scheduling.Task");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WorkerState {
        public static final /* synthetic */ WorkerState[] $VALUES;
        public static final WorkerState BLOCKING;
        public static final WorkerState CPU_ACQUIRED;
        public static final WorkerState DORMANT;
        public static final WorkerState PARKING;
        public static final WorkerState TERMINATED;

        static {
            WorkerState workerState = new WorkerState("CPU_ACQUIRED", 0);
            CPU_ACQUIRED = workerState;
            WorkerState workerState2 = new WorkerState("BLOCKING", 1);
            BLOCKING = workerState2;
            WorkerState workerState3 = new WorkerState("PARKING", 2);
            PARKING = workerState3;
            WorkerState workerState4 = new WorkerState("DORMANT", 3);
            DORMANT = workerState4;
            WorkerState workerState5 = new WorkerState("TERMINATED", 4);
            TERMINATED = workerState5;
            WorkerState[] workerStateArr = {workerState, workerState2, workerState3, workerState4, workerState5};
            $VALUES = workerStateArr;
            EnumEntriesKt.enumEntries(workerStateArr);
        }

        public static WorkerState valueOf(String str) {
            return (WorkerState) Enum.valueOf(WorkerState.class, str);
        }

        public static WorkerState[] values() {
            return (WorkerState[]) $VALUES.clone();
        }
    }

    public static /* synthetic */ void dispatch$default(CoroutineScheduler coroutineScheduler, Runnable runnable, int i) {
        coroutineScheduler.dispatch(false, (i & 4) == 0, runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x009b  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void close() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.CoroutineScheduler.close():void");
    }

    public final int createNewWorker() {
        synchronized (this.workers) {
            try {
                if (this._isTerminated.getValue()) {
                    return -1;
                }
                long j = this.controlState.value;
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.corePoolSize) {
                    return 0;
                }
                if (i >= this.maxPoolSize) {
                    return 0;
                }
                int i3 = ((int) (this.controlState.value & 2097151)) + 1;
                if (i3 <= 0 || this.workers.get(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                Worker worker = new Worker(i3);
                this.workers.setSynchronized(i3, worker);
                AtomicLong atomicLong = this.controlState;
                atomicLong.getClass();
                if (i3 != ((int) (2097151 & AtomicLong.FU.incrementAndGet(atomicLong)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = i2 + 1;
                worker.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void dispatch(boolean z, boolean z2, Runnable runnable) {
        Task taskAddLast;
        long jAddAndGet;
        WorkerState workerState;
        TasksKt.schedulerTimeSource.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof Task) {
            taskAddLast = (Task) runnable;
            taskAddLast.submissionTime = jNanoTime;
            taskAddLast.taskContext = z;
        } else {
            TaskImpl taskImpl = new TaskImpl(jNanoTime, z);
            taskImpl.block = runnable;
            VarHandle.storeStoreFence();
            taskAddLast = taskImpl;
        }
        boolean z3 = taskAddLast.taskContext;
        if (z3) {
            AtomicLong atomicLong = this.controlState;
            atomicLong.getClass();
            jAddAndGet = AtomicLong.FU.addAndGet(atomicLong, 2097152L);
        } else {
            jAddAndGet = 0;
        }
        Thread threadCurrentThread = Thread.currentThread();
        Worker worker = threadCurrentThread instanceof Worker ? (Worker) threadCurrentThread : null;
        if (worker == null || !Intrinsics.areEqual(CoroutineScheduler.this, this)) {
            worker = null;
        }
        if (worker != null && (workerState = worker.state) != WorkerState.TERMINATED && (taskAddLast.taskContext || workerState != WorkerState.BLOCKING)) {
            worker.mayHaveLocalTasks = true;
            WorkQueue workQueue = worker.localQueue;
            if (z2) {
                taskAddLast = workQueue.addLast(taskAddLast);
            } else {
                AtomicRef atomicRef = workQueue.lastScheduledTask;
                atomicRef.getClass();
                Task task = (Task) AtomicRef.FU.getAndSet(atomicRef, taskAddLast);
                taskAddLast = task == null ? null : workQueue.addLast(task);
            }
        }
        if (taskAddLast != null) {
            if (!(taskAddLast.taskContext ? this.globalBlockingQueue.addLast(taskAddLast) : this.globalCpuQueue.addLast(taskAddLast))) {
                throw new RejectedExecutionException(TextUndoManager$$ExternalSyntheticOutline0.m(this.schedulerName, " was terminated"));
            }
        }
        if (z3) {
            if (tryUnpark() || tryCreateWorker(jAddAndGet)) {
                return;
            }
            tryUnpark();
            return;
        }
        if (tryUnpark() || tryCreateWorker(this.controlState.value)) {
            return;
        }
        tryUnpark();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        dispatch$default(this, runnable, 6);
    }

    public final void parkedWorkersStackTopUpdate(Worker worker, int i, int i2) {
        AtomicLong atomicLong = this.parkedWorkersStack;
        while (true) {
            long j = atomicLong.value;
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object nextParkedWorker = worker.getNextParkedWorker();
                    while (true) {
                        if (nextParkedWorker == NOT_IN_STACK) {
                            i3 = -1;
                            break;
                        }
                        if (nextParkedWorker == null) {
                            i3 = 0;
                            break;
                        }
                        Worker worker2 = (Worker) nextParkedWorker;
                        int indexInArray = worker2.getIndexInArray();
                        if (indexInArray != 0) {
                            i3 = indexInArray;
                            break;
                        }
                        nextParkedWorker = worker2.getNextParkedWorker();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                AtomicLong atomicLong2 = this.parkedWorkersStack;
                long j3 = j2 | ((long) i3);
                atomicLong2.getClass();
                if (AtomicLong.FU.compareAndSet(atomicLong2, j, j3)) {
                    return;
                }
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        int iCurrentLength = this.workers.currentLength();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iCurrentLength; i6++) {
            Worker worker = (Worker) this.workers.get(i6);
            if (worker != null) {
                WorkQueue workQueue = worker.localQueue;
                int i7 = workQueue.lastScheduledTask.value != null ? (workQueue.producerIndex.value - workQueue.consumerIndex.value) + 1 : workQueue.producerIndex.value - workQueue.consumerIndex.value;
                int iOrdinal = worker.state.ordinal();
                if (iOrdinal == 0) {
                    i++;
                    arrayList.add(i7 + "c");
                } else if (iOrdinal == 1) {
                    i2++;
                    arrayList.add(i7 + "b");
                } else if (iOrdinal == 2) {
                    i3++;
                } else if (iOrdinal == 3) {
                    i4++;
                    if (i7 > 0) {
                        arrayList.add(i7 + "d");
                    }
                } else {
                    if (iOrdinal != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i5++;
                }
            }
        }
        long j = this.controlState.value;
        return this.schedulerName + "@" + DebugStringsKt.getHexAddress(this) + "[Pool Size {core = " + this.corePoolSize + ", max = " + this.maxPoolSize + "}, Worker States {CPU = " + i + ", blocking = " + i2 + ", parked = " + i3 + ", dormant = " + i4 + ", terminated = " + i5 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.globalCpuQueue.getSize() + ", global blocking queue size = " + this.globalBlockingQueue.getSize() + ", Control State {created workers= " + ((int) (j & 2097151)) + ", blocking tasks = " + ((int) ((j & 4398044413952L) >> 21)) + ", CPUs acquired = " + (this.corePoolSize - ((int) ((j & 9223367638808264704L) >> 42))) + "}]";
    }

    public final boolean tryCreateWorker(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        if (i < this.corePoolSize) {
            int iCreateNewWorker = createNewWorker();
            if (iCreateNewWorker == 1 && this.corePoolSize > 1) {
                createNewWorker();
            }
            if (iCreateNewWorker > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean tryUnpark() {
        Worker worker;
        AtomicInt atomicInt;
        Symbol symbol;
        int indexInArray;
        do {
            AtomicLong atomicLong = this.parkedWorkersStack;
            while (true) {
                long j = atomicLong.value;
                worker = (Worker) this.workers.get((int) (2097151 & j));
                if (worker == null) {
                    worker = null;
                    break;
                }
                long j2 = (2097152 + j) & (-2097152);
                Object nextParkedWorker = worker.getNextParkedWorker();
                while (true) {
                    symbol = NOT_IN_STACK;
                    if (nextParkedWorker == symbol) {
                        indexInArray = -1;
                        break;
                    }
                    if (nextParkedWorker == null) {
                        indexInArray = 0;
                        break;
                    }
                    Worker worker2 = (Worker) nextParkedWorker;
                    indexInArray = worker2.getIndexInArray();
                    if (indexInArray != 0) {
                        break;
                    }
                    nextParkedWorker = worker2.getNextParkedWorker();
                }
                if (indexInArray >= 0) {
                    AtomicLong atomicLong2 = this.parkedWorkersStack;
                    long j3 = ((long) indexInArray) | j2;
                    atomicLong2.getClass();
                    if (AtomicLong.FU.compareAndSet(atomicLong2, j, j3)) {
                        worker.setNextParkedWorker(symbol);
                        break;
                    }
                }
            }
            if (worker == null) {
                return false;
            }
            atomicInt = worker.workerCtl;
            atomicInt.getClass();
        } while (!AtomicInt.FU.compareAndSet(atomicInt, -1, 0));
        LockSupport.unpark(worker);
        return true;
    }
}
