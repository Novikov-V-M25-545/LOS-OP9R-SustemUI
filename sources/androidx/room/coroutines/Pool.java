package androidx.room.coroutines;

import androidx.collection.CircularArray;
import androidx.collection.internal.RuntimeHelpersKt;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.sqlite.SQLiteConnection;
import java.lang.invoke.VarHandle;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.SemaphoreImpl;
import kotlinx.coroutines.sync.SemaphoreKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Pool {
    public final CircularArray availableConnections;
    public final int capacity;
    public final Function0 connectionFactory;
    public final SemaphoreImpl connectionPermits;
    public final ConnectionWithLock[] connections;
    public boolean isClosed;
    public final ReentrantLock lock = new ReentrantLock();
    public int size;

    /* JADX INFO: renamed from: androidx.room.coroutines.Pool$acquire$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return Pool.this.acquire(this);
        }
    }

    public Pool(int i, Function0 function0) {
        this.capacity = i;
        this.connectionFactory = function0;
        this.connections = new ConnectionWithLock[i];
        int i2 = SemaphoreKt.MAX_SPIN_CYCLES;
        this.connectionPermits = new SemaphoreImpl(i, 0);
        CircularArray circularArray = new CircularArray();
        if (i < 1) {
            RuntimeHelpersKt.throwIllegalArgumentException("capacity must be >= 1");
            throw null;
        }
        if (i > 1073741824) {
            RuntimeHelpersKt.throwIllegalArgumentException("capacity must be <= 2^30");
            throw null;
        }
        i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
        circularArray.capacityBitmask = i - 1;
        circularArray.elements = new Object[i];
        this.availableConnections = circularArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object acquire(kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6 = this;
            androidx.collection.CircularArray r0 = r6.availableConnections
            boolean r1 = r7 instanceof androidx.room.coroutines.Pool.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r7
            androidx.room.coroutines.Pool$acquire$1 r1 = (androidx.room.coroutines.Pool.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            androidx.room.coroutines.Pool$acquire$1 r1 = new androidx.room.coroutines.Pool$acquire$1
            r1.<init>(r7)
        L1a:
            java.lang.Object r7 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            kotlinx.coroutines.sync.SemaphoreImpl r4 = r6.connectionPermits
            r5 = 1
            if (r3 == 0) goto L33
            if (r3 != r5) goto L2b
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3f
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            r1.label = r5
            java.lang.Object r7 = r4.acquire(r1)
            if (r7 != r2) goto L3f
            return r2
        L3f:
            java.util.concurrent.locks.ReentrantLock r7 = r6.lock     // Catch: java.lang.Throwable -> L6d
            r7.lock()     // Catch: java.lang.Throwable -> L6d
            boolean r1 = r6.isClosed     // Catch: java.lang.Throwable -> L53
            r2 = 0
            if (r1 != 0) goto L75
            int r1 = r0.head     // Catch: java.lang.Throwable -> L53
            int r3 = r0.tail     // Catch: java.lang.Throwable -> L53
            if (r1 != r3) goto L55
            r6.tryOpenNewConnectionLocked()     // Catch: java.lang.Throwable -> L53
            goto L55
        L53:
            r6 = move-exception
            goto L7d
        L55:
            int r6 = r0.head     // Catch: java.lang.Throwable -> L53
            int r1 = r0.tail     // Catch: java.lang.Throwable -> L53
            if (r6 == r1) goto L6f
            java.lang.Object[] r1 = r0.elements     // Catch: java.lang.Throwable -> L53
            r3 = r1[r6]     // Catch: java.lang.Throwable -> L53
            r1[r6] = r2     // Catch: java.lang.Throwable -> L53
            int r6 = r6 + r5
            int r1 = r0.capacityBitmask     // Catch: java.lang.Throwable -> L53
            r6 = r6 & r1
            r0.head = r6     // Catch: java.lang.Throwable -> L53
            androidx.room.coroutines.ConnectionWithLock r3 = (androidx.room.coroutines.ConnectionWithLock) r3     // Catch: java.lang.Throwable -> L53
            r7.unlock()     // Catch: java.lang.Throwable -> L6d
            return r3
        L6d:
            r6 = move-exception
            goto L81
        L6f:
            java.lang.ArrayIndexOutOfBoundsException r6 = new java.lang.ArrayIndexOutOfBoundsException     // Catch: java.lang.Throwable -> L53
            r6.<init>()     // Catch: java.lang.Throwable -> L53
            throw r6     // Catch: java.lang.Throwable -> L53
        L75:
            java.lang.String r6 = "Connection pool is closed"
            r0 = 21
            androidx.sqlite.SQLite.throwSQLiteException(r0, r6)     // Catch: java.lang.Throwable -> L53
            throw r2     // Catch: java.lang.Throwable -> L53
        L7d:
            r7.unlock()     // Catch: java.lang.Throwable -> L6d
            throw r6     // Catch: java.lang.Throwable -> L6d
        L81:
            r4.release()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.Pool.acquire(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:14|49|43|28|(0)(0)|37|19|47|20|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        r11 = r11;
        r10 = r10;
        r2 = r0;
        r0 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006d A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:28:0x0069, B:30:0x006d, B:34:0x0075, B:38:0x007c), top: B:43:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0058 -> B:24:0x005a). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: acquireWithTimeout-KLykuaI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m816acquireWithTimeoutKLykuaI(long r8, androidx.room.coroutines.ConnectionPoolImpl$$ExternalSyntheticLambda3 r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof androidx.room.coroutines.Pool$acquireWithTimeout$1
            if (r0 == 0) goto L13
            r0 = r11
            androidx.room.coroutines.Pool$acquireWithTimeout$1 r0 = (androidx.room.coroutines.Pool$acquireWithTimeout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.room.coroutines.Pool$acquireWithTimeout$1 r0 = new androidx.room.coroutines.Pool$acquireWithTimeout$1
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            long r8 = r0.J$0
            java.lang.Object r10 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r10 = (kotlin.jvm.internal.Ref$ObjectRef) r10
            java.lang.Object r2 = r0.L$0
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L32
            goto L5a
        L32:
            r11 = move-exception
            goto L64
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            kotlin.ResultKt.throwOnFailure(r11)
        L3f:
            kotlin.jvm.internal.Ref$ObjectRef r11 = new kotlin.jvm.internal.Ref$ObjectRef
            r11.<init>()
            androidx.room.coroutines.Pool$acquireWithTimeout$2 r2 = new androidx.room.coroutines.Pool$acquireWithTimeout$2     // Catch: java.lang.Throwable -> L5f
            r2.<init>(r11, r7, r4)     // Catch: java.lang.Throwable -> L5f
            r0.L$0 = r10     // Catch: java.lang.Throwable -> L5f
            r0.L$1 = r11     // Catch: java.lang.Throwable -> L5f
            r0.J$0 = r8     // Catch: java.lang.Throwable -> L5f
            r0.label = r3     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r2 = kotlinx.coroutines.TimeoutKt.m2670withTimeoutKLykuaI(r8, r2, r0)     // Catch: java.lang.Throwable -> L5f
            if (r2 != r1) goto L58
            return r1
        L58:
            r2 = r10
            r10 = r11
        L5a:
            r11 = r10
            r10 = r2
            r2 = r0
            r0 = r4
            goto L69
        L5f:
            r2 = move-exception
            r6 = r2
            r2 = r10
            r10 = r11
            r11 = r6
        L64:
            r6 = r11
            r11 = r10
            r10 = r2
            r2 = r0
            r0 = r6
        L69:
            boolean r5 = r0 instanceof kotlinx.coroutines.TimeoutCancellationException     // Catch: java.lang.Throwable -> L71
            if (r5 == 0) goto L73
            r10.invoke()     // Catch: java.lang.Throwable -> L71
            goto L7a
        L71:
            r8 = move-exception
            goto L7d
        L73:
            if (r0 != 0) goto L7c
            java.lang.Object r11 = r11.element     // Catch: java.lang.Throwable -> L71
            if (r11 == 0) goto L7a
            return r11
        L7a:
            r0 = r2
            goto L3f
        L7c:
            throw r0     // Catch: java.lang.Throwable -> L71
        L7d:
            java.lang.Object r9 = r11.element
            androidx.room.coroutines.ConnectionWithLock r9 = (androidx.room.coroutines.ConnectionWithLock) r9
            if (r9 == 0) goto L86
            r7.recycle(r9)
        L86:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.Pool.m816acquireWithTimeoutKLykuaI(long, androidx.room.coroutines.ConnectionPoolImpl$$ExternalSyntheticLambda3, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void close() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.isClosed = true;
            for (ConnectionWithLock connectionWithLock : this.connections) {
                if (connectionWithLock != null) {
                    connectionWithLock.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void dump(StringBuilder sb) {
        CircularArray circularArray = this.availableConnections;
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            int size = circularArray.size();
            for (int i = 0; i < size; i++) {
                if (i < 0) {
                    circularArray.getClass();
                } else if (i < circularArray.size()) {
                    Object obj = circularArray.elements[(circularArray.head + i) & circularArray.capacityBitmask];
                    obj.getClass();
                    listBuilderCreateListBuilder.add(obj);
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            ListBuilder listBuilderBuild = listBuilderCreateListBuilder.build();
            sb.append('\t' + toString() + " (");
            sb.append("capacity=" + this.capacity + ", ");
            sb.append("permits=" + Math.max(this.connectionPermits._availablePermits.value, 0) + ", ");
            sb.append("queue=(size=" + listBuilderBuild.getSize() + ")[" + CollectionsKt.joinToString$default(listBuilderBuild, null, null, null, null, 63) + ']');
            sb.append(")");
            sb.append('\n');
            ConnectionWithLock[] connectionWithLockArr = this.connections;
            int length = connectionWithLockArr.length;
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                ConnectionWithLock connectionWithLock = connectionWithLockArr[i3];
                i2++;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\t\t[");
                sb2.append(i2);
                sb2.append("] - ");
                sb2.append(connectionWithLock != null ? connectionWithLock.delegate.toString() : null);
                sb.append(sb2.toString());
                sb.append('\n');
                if (connectionWithLock != null) {
                    connectionWithLock.dump(sb);
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void recycle(ConnectionWithLock connectionWithLock) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.availableConnections.addLast(connectionWithLock);
            reentrantLock.unlock();
            this.connectionPermits.release();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void tryOpenNewConnectionLocked() {
        if (this.size >= this.capacity) {
            return;
        }
        SQLiteConnection sQLiteConnection = (SQLiteConnection) this.connectionFactory.invoke();
        MutexImpl mutexImplMutex = MutexKt.Mutex(false);
        ConnectionWithLock connectionWithLock = new ConnectionWithLock();
        connectionWithLock.delegate = sQLiteConnection;
        connectionWithLock.lock = mutexImplMutex;
        VarHandle.storeStoreFence();
        int i = this.size;
        this.size = i + 1;
        this.connections[i] = connectionWithLock;
        this.availableConnections.addLast(connectionWithLock);
    }
}
