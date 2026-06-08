package androidx.room.coroutines;

import androidx.constraintlayout.widget.ConstraintSet;
import androidx.room.TransactionScope;
import androidx.room.Transactor;
import androidx.room.concurrent.ThreadLocal_jvmAndroidKt;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PooledConnectionImpl implements Transactor, RawConnectionAccessor {
    public AtomicBoolean _isRecycled;
    public ConnectionWithLock delegate;
    public boolean isReadOnly;
    public ArrayDeque transactionStack;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StatementWrapper implements SQLiteStatement {
        public SQLiteStatement delegate;
        public /* synthetic */ PooledConnectionImpl this$0;
        public long threadId;

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindLong(int i, long j) {
            if (this.this$0._isRecycled.get()) {
                SQLite.throwSQLiteException(21, "Statement is recycled");
                throw null;
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                this.delegate.bindLong(i, j);
            } else {
                SQLite.throwSQLiteException(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindNull(int i) {
            if (this.this$0._isRecycled.get()) {
                SQLite.throwSQLiteException(21, "Statement is recycled");
                throw null;
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                this.delegate.bindNull(i);
            } else {
                SQLite.throwSQLiteException(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindText(int i, String str) {
            if (this.this$0._isRecycled.get()) {
                SQLite.throwSQLiteException(21, "Statement is recycled");
                throw null;
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                this.delegate.bindText(i, str);
            } else {
                SQLite.throwSQLiteException(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // java.lang.AutoCloseable
        public final void close() throws Exception {
            if (this.this$0._isRecycled.get()) {
                SQLite.throwSQLiteException(21, "Statement is recycled");
                throw null;
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                this.delegate.close();
            } else {
                SQLite.throwSQLiteException(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final int getColumnCount() {
            if (this.this$0._isRecycled.get()) {
                SQLite.throwSQLiteException(21, "Statement is recycled");
                throw null;
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                return this.delegate.getColumnCount();
            }
            SQLite.throwSQLiteException(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String getColumnName(int i) {
            if (this.this$0._isRecycled.get()) {
                SQLite.throwSQLiteException(21, "Statement is recycled");
                throw null;
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                return this.delegate.getColumnName(i);
            }
            SQLite.throwSQLiteException(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final long getLong(int i) {
            if (this.this$0._isRecycled.get()) {
                SQLite.throwSQLiteException(21, "Statement is recycled");
                throw null;
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                return this.delegate.getLong(i);
            }
            SQLite.throwSQLiteException(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String getText(int i) {
            if (this.this$0._isRecycled.get()) {
                SQLite.throwSQLiteException(21, "Statement is recycled");
                throw null;
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                return this.delegate.getText(i);
            }
            SQLite.throwSQLiteException(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean isNull(int i) {
            if (this.this$0._isRecycled.get()) {
                SQLite.throwSQLiteException(21, "Statement is recycled");
                throw null;
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                return this.delegate.isNull(i);
            }
            SQLite.throwSQLiteException(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void reset() {
            if (this.this$0._isRecycled.get()) {
                SQLite.throwSQLiteException(21, "Statement is recycled");
                throw null;
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                this.delegate.reset();
            } else {
                SQLite.throwSQLiteException(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean step() {
            if (this.this$0._isRecycled.get()) {
                SQLite.throwSQLiteException(21, "Statement is recycled");
                throw null;
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                return this.delegate.step();
            }
            SQLite.throwSQLiteException(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TransactionImpl implements TransactionScope, RawConnectionAccessor {
        public /* synthetic */ PooledConnectionImpl this$0;

        @Override // androidx.room.coroutines.RawConnectionAccessor
        public final SQLiteConnection getRawConnection() {
            return this.this$0.delegate;
        }

        @Override // androidx.room.PooledConnection
        public final Object usePrepared(String str, Function1 function1, ContinuationImpl continuationImpl) {
            return this.this$0.usePrepared(str, function1, continuationImpl);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TransactionItem {
        public int id;
    }

    /* JADX INFO: renamed from: androidx.room.coroutines.PooledConnectionImpl$beginTransaction$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return PooledConnectionImpl.this.beginTransaction(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.room.coroutines.PooledConnectionImpl$endTransaction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05521 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C05521(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return PooledConnectionImpl.this.endTransaction(false, this);
        }
    }

    /* JADX INFO: renamed from: androidx.room.coroutines.PooledConnectionImpl$usePrepared$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05531 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05531(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return PooledConnectionImpl.this.usePrepared(null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object beginTransaction(androidx.room.Transactor.SQLiteTransactionType r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7 = this;
            kotlin.collections.ArrayDeque r0 = r7.transactionStack
            androidx.room.coroutines.ConnectionWithLock r1 = r7.delegate
            java.lang.String r2 = "SAVEPOINT '"
            boolean r3 = r9 instanceof androidx.room.coroutines.PooledConnectionImpl.AnonymousClass1
            if (r3 == 0) goto L19
            r3 = r9
            androidx.room.coroutines.PooledConnectionImpl$beginTransaction$1 r3 = (androidx.room.coroutines.PooledConnectionImpl.AnonymousClass1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.label = r4
            goto L1e
        L19:
            androidx.room.coroutines.PooledConnectionImpl$beginTransaction$1 r3 = new androidx.room.coroutines.PooledConnectionImpl$beginTransaction$1
            r3.<init>(r9)
        L1e:
            java.lang.Object r7 = r3.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r9 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r3.label
            r5 = 1
            if (r4 == 0) goto L3f
            if (r4 != r5) goto L37
            java.lang.Object r8 = r3.L$1
            kotlinx.coroutines.sync.Mutex r8 = (kotlinx.coroutines.sync.Mutex) r8
            java.lang.Object r9 = r3.L$0
            androidx.room.Transactor$SQLiteTransactionType r9 = (androidx.room.Transactor.SQLiteTransactionType) r9
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r8
            r8 = r9
            goto L52
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            kotlin.ResultKt.throwOnFailure(r7)
            r3.L$0 = r8
            r3.L$1 = r1
            r3.label = r5
            kotlinx.coroutines.sync.MutexImpl r7 = r1.lock
            java.lang.Object r7 = r7.lock(r3)
            if (r7 != r9) goto L51
            return r9
        L51:
            r7 = r1
        L52:
            r9 = 0
            int r3 = r0.size     // Catch: java.lang.Throwable -> L6c
            boolean r4 = r0.isEmpty()     // Catch: java.lang.Throwable -> L6c
            if (r4 == 0) goto L80
            int r8 = r8.ordinal()     // Catch: java.lang.Throwable -> L6c
            if (r8 == 0) goto L7a
            if (r8 == r5) goto L74
            r2 = 2
            if (r8 != r2) goto L6e
            java.lang.String r8 = "BEGIN EXCLUSIVE TRANSACTION"
            androidx.sqlite.SQLite.execSQL(r1, r8)     // Catch: java.lang.Throwable -> L6c
            goto L94
        L6c:
            r8 = move-exception
            goto La7
        L6e:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L6c
            r8.<init>()     // Catch: java.lang.Throwable -> L6c
            throw r8     // Catch: java.lang.Throwable -> L6c
        L74:
            java.lang.String r8 = "BEGIN IMMEDIATE TRANSACTION"
            androidx.sqlite.SQLite.execSQL(r1, r8)     // Catch: java.lang.Throwable -> L6c
            goto L94
        L7a:
            java.lang.String r8 = "BEGIN DEFERRED TRANSACTION"
            androidx.sqlite.SQLite.execSQL(r1, r8)     // Catch: java.lang.Throwable -> L6c
            goto L94
        L80:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6c
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L6c
            r8.append(r3)     // Catch: java.lang.Throwable -> L6c
            r2 = 39
            r8.append(r2)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L6c
            androidx.sqlite.SQLite.execSQL(r1, r8)     // Catch: java.lang.Throwable -> L6c
        L94:
            androidx.room.coroutines.PooledConnectionImpl$TransactionItem r8 = new androidx.room.coroutines.PooledConnectionImpl$TransactionItem     // Catch: java.lang.Throwable -> L6c
            r8.<init>()     // Catch: java.lang.Throwable -> L6c
            r8.id = r3     // Catch: java.lang.Throwable -> L6c
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L6c
            r0.addLast(r8)     // Catch: java.lang.Throwable -> L6c
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6c
            r7.unlock(r9)
            return r8
        La7:
            r7.unlock(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.PooledConnectionImpl.beginTransaction(androidx.room.Transactor$SQLiteTransactionType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object endTransaction(boolean r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r8 = this;
            kotlin.collections.ArrayDeque r0 = r8.transactionStack
            androidx.room.coroutines.ConnectionWithLock r1 = r8.delegate
            java.lang.String r2 = "ROLLBACK TRANSACTION TO SAVEPOINT '"
            java.lang.String r3 = "RELEASE SAVEPOINT '"
            boolean r4 = r10 instanceof androidx.room.coroutines.PooledConnectionImpl.C05521
            if (r4 == 0) goto L1b
            r4 = r10
            androidx.room.coroutines.PooledConnectionImpl$endTransaction$1 r4 = (androidx.room.coroutines.PooledConnectionImpl.C05521) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.label = r5
            goto L20
        L1b:
            androidx.room.coroutines.PooledConnectionImpl$endTransaction$1 r4 = new androidx.room.coroutines.PooledConnectionImpl$endTransaction$1
            r4.<init>(r10)
        L20:
            java.lang.Object r8 = r4.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r4.label
            r6 = 1
            if (r5 == 0) goto L3d
            if (r5 != r6) goto L35
            boolean r9 = r4.Z$0
            java.lang.Object r10 = r4.L$0
            kotlinx.coroutines.sync.Mutex r10 = (kotlinx.coroutines.sync.Mutex) r10
            kotlin.ResultKt.throwOnFailure(r8)
            goto L50
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)
            r4.L$0 = r1
            r4.Z$0 = r9
            r4.label = r6
            kotlinx.coroutines.sync.MutexImpl r8 = r1.lock
            java.lang.Object r8 = r8.lock(r4)
            if (r8 != r10) goto L4f
            return r10
        L4f:
            r10 = r1
        L50:
            r8 = 0
            boolean r4 = r0.isEmpty()     // Catch: java.lang.Throwable -> L70
            if (r4 != 0) goto Lad
            java.lang.Object r4 = kotlin.collections.CollectionsKt__MutableCollectionsKt.removeLast(r0)     // Catch: java.lang.Throwable -> L70
            androidx.room.coroutines.PooledConnectionImpl$TransactionItem r4 = (androidx.room.coroutines.PooledConnectionImpl.TransactionItem) r4     // Catch: java.lang.Throwable -> L70
            r5 = 39
            if (r9 == 0) goto L87
            r4.getClass()     // Catch: java.lang.Throwable -> L70
            boolean r9 = r0.isEmpty()     // Catch: java.lang.Throwable -> L70
            if (r9 == 0) goto L72
            java.lang.String r9 = "END TRANSACTION"
            androidx.sqlite.SQLite.execSQL(r1, r9)     // Catch: java.lang.Throwable -> L70
            goto La7
        L70:
            r9 = move-exception
            goto Lb5
        L72:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L70
            r9.<init>(r3)     // Catch: java.lang.Throwable -> L70
            int r0 = r4.id     // Catch: java.lang.Throwable -> L70
            r9.append(r0)     // Catch: java.lang.Throwable -> L70
            r9.append(r5)     // Catch: java.lang.Throwable -> L70
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L70
            androidx.sqlite.SQLite.execSQL(r1, r9)     // Catch: java.lang.Throwable -> L70
            goto La7
        L87:
            boolean r9 = r0.isEmpty()     // Catch: java.lang.Throwable -> L70
            if (r9 == 0) goto L93
            java.lang.String r9 = "ROLLBACK TRANSACTION"
            androidx.sqlite.SQLite.execSQL(r1, r9)     // Catch: java.lang.Throwable -> L70
            goto La7
        L93:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L70
            r9.<init>(r2)     // Catch: java.lang.Throwable -> L70
            int r0 = r4.id     // Catch: java.lang.Throwable -> L70
            r9.append(r0)     // Catch: java.lang.Throwable -> L70
            r9.append(r5)     // Catch: java.lang.Throwable -> L70
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L70
            androidx.sqlite.SQLite.execSQL(r1, r9)     // Catch: java.lang.Throwable -> L70
        La7:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L70
            r10.unlock(r8)
            return r9
        Lad:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = "Not in a transaction"
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L70
            throw r9     // Catch: java.lang.Throwable -> L70
        Lb5:
            r10.unlock(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.PooledConnectionImpl.endTransaction(boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // androidx.room.coroutines.RawConnectionAccessor
    public final SQLiteConnection getRawConnection() {
        return this.delegate;
    }

    @Override // androidx.room.Transactor
    public final Object inTransaction(Continuation continuation) {
        if (this._isRecycled.get()) {
            SQLite.throwSQLiteException(21, "Connection is recycled");
            throw null;
        }
        ConnectionElement connectionElement = (ConnectionElement) continuation.getContext().get(ConnectionElement.Key);
        if (connectionElement != null && connectionElement.connectionWrapper == this) {
            return Boolean.valueOf(!this.transactionStack.isEmpty() || this.delegate.delegate.inTransaction());
        }
        SQLite.throwSQLiteException(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0098 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object transaction$1(androidx.room.Transactor.SQLiteTransactionType r10, kotlin.jvm.functions.Function2 r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r12 instanceof androidx.room.coroutines.PooledConnectionImpl$transaction$1
            if (r0 == 0) goto L13
            r0 = r12
            androidx.room.coroutines.PooledConnectionImpl$transaction$1 r0 = (androidx.room.coroutines.PooledConnectionImpl$transaction$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.room.coroutines.PooledConnectionImpl$transaction$1 r0 = new androidx.room.coroutines.PooledConnectionImpl$transaction$1
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 5
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L5f
            if (r2 == r7) goto L56
            if (r2 == r6) goto L4e
            if (r2 == r5) goto L48
            r9 = 4
            if (r2 == r9) goto L48
            if (r2 == r4) goto L38
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            java.lang.Object r9 = r0.L$1
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            java.lang.Object r10 = r0.L$0
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: android.database.SQLException -> L45
            goto Lb3
        L45:
            r11 = move-exception
            goto Lae
        L48:
            java.lang.Object r9 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r12)
            return r9
        L4e:
            int r10 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L54
            goto L8a
        L54:
            r10 = move-exception
            goto L99
        L56:
            java.lang.Object r10 = r0.L$0
            r11 = r10
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            kotlin.ResultKt.throwOnFailure(r12)
            goto L71
        L5f:
            kotlin.ResultKt.throwOnFailure(r12)
            if (r10 != 0) goto L66
            androidx.room.Transactor$SQLiteTransactionType r10 = androidx.room.Transactor.SQLiteTransactionType.DEFERRED
        L66:
            r0.L$0 = r11
            r0.label = r7
            java.lang.Object r10 = r9.beginTransaction(r10, r0)
            if (r10 != r1) goto L71
            goto La7
        L71:
            androidx.room.coroutines.PooledConnectionImpl$TransactionImpl r10 = new androidx.room.coroutines.PooledConnectionImpl$TransactionImpl     // Catch: java.lang.Throwable -> L54
            r10.<init>()     // Catch: java.lang.Throwable -> L54
            r10.this$0 = r9     // Catch: java.lang.Throwable -> L54
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L54
            r12 = 0
            r0.L$0 = r12     // Catch: java.lang.Throwable -> L54
            r0.I$0 = r7     // Catch: java.lang.Throwable -> L54
            r0.label = r6     // Catch: java.lang.Throwable -> L54
            java.lang.Object r12 = r11.invoke(r10, r0)     // Catch: java.lang.Throwable -> L54
            if (r12 != r1) goto L89
            goto La7
        L89:
            r10 = r7
        L8a:
            if (r10 == 0) goto L8d
            r3 = r7
        L8d:
            r0.L$0 = r12
            r0.label = r5
            java.lang.Object r9 = r9.endTransaction(r3, r0)
            if (r9 != r1) goto L98
            goto La7
        L98:
            return r12
        L99:
            throw r10     // Catch: java.lang.Throwable -> L9a
        L9a:
            r11 = move-exception
            r0.L$0 = r10     // Catch: android.database.SQLException -> Laa
            r0.L$1 = r11     // Catch: android.database.SQLException -> Laa
            r0.label = r4     // Catch: android.database.SQLException -> Laa
            java.lang.Object r9 = r9.endTransaction(r3, r0)     // Catch: android.database.SQLException -> Laa
            if (r9 != r1) goto La8
        La7:
            return r1
        La8:
            r9 = r11
            goto Lb3
        Laa:
            r9 = move-exception
            r8 = r11
            r11 = r9
            r9 = r8
        Lae:
            if (r10 == 0) goto Lb4
            kotlin.ExceptionsKt.addSuppressed(r10, r11)
        Lb3:
            throw r9
        Lb4:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.PooledConnectionImpl.transaction$1(androidx.room.Transactor$SQLiteTransactionType, kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // androidx.room.PooledConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object usePrepared(java.lang.String r8, kotlin.jvm.functions.Function1 r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r7 = this;
            androidx.room.coroutines.ConnectionWithLock r0 = r7.delegate
            boolean r1 = r10 instanceof androidx.room.coroutines.PooledConnectionImpl.C05531
            if (r1 == 0) goto L15
            r1 = r10
            androidx.room.coroutines.PooledConnectionImpl$usePrepared$1 r1 = (androidx.room.coroutines.PooledConnectionImpl.C05531) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            androidx.room.coroutines.PooledConnectionImpl$usePrepared$1 r1 = new androidx.room.coroutines.PooledConnectionImpl$usePrepared$1
            r1.<init>(r10)
        L1a:
            java.lang.Object r10 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L41
            if (r3 != r4) goto L39
            java.lang.Object r8 = r1.L$2
            kotlinx.coroutines.sync.Mutex r8 = (kotlinx.coroutines.sync.Mutex) r8
            java.lang.Object r9 = r1.L$1
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            java.lang.Object r1 = r1.L$0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r9
            r9 = r8
            r8 = r1
            goto L73
        L39:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L41:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.concurrent.atomic.AtomicBoolean r10 = r7._isRecycled
            boolean r10 = r10.get()
            r3 = 21
            if (r10 != 0) goto La9
            kotlin.coroutines.CoroutineContext r10 = r1.getContext()
            androidx.room.coroutines.ConnectionElement$Key r6 = androidx.room.coroutines.ConnectionElement.Key
            kotlin.coroutines.CoroutineContext$Element r10 = r10.get(r6)
            androidx.room.coroutines.ConnectionElement r10 = (androidx.room.coroutines.ConnectionElement) r10
            if (r10 == 0) goto La3
            androidx.room.coroutines.PooledConnectionImpl r10 = r10.connectionWrapper
            if (r10 != r7) goto La3
            r1.L$0 = r8
            r1.L$1 = r9
            r1.L$2 = r0
            r1.label = r4
            kotlinx.coroutines.sync.MutexImpl r10 = r0.lock
            java.lang.Object r10 = r10.lock(r1)
            if (r10 != r2) goto L71
            return r2
        L71:
            r10 = r9
            r9 = r0
        L73:
            androidx.room.coroutines.PooledConnectionImpl$StatementWrapper r1 = new androidx.room.coroutines.PooledConnectionImpl$StatementWrapper     // Catch: java.lang.Throwable -> L96
            androidx.sqlite.SQLiteConnection r0 = r0.delegate     // Catch: java.lang.Throwable -> L96
            androidx.sqlite.SQLiteStatement r8 = r0.prepare(r8)     // Catch: java.lang.Throwable -> L96
            r1.<init>()     // Catch: java.lang.Throwable -> L96
            r1.this$0 = r7     // Catch: java.lang.Throwable -> L96
            r1.delegate = r8     // Catch: java.lang.Throwable -> L96
            long r7 = androidx.room.concurrent.ThreadLocal_jvmAndroidKt.currentThreadId()     // Catch: java.lang.Throwable -> L96
            r1.threadId = r7     // Catch: java.lang.Throwable -> L96
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L96
            java.lang.Object r7 = r10.invoke(r1)     // Catch: java.lang.Throwable -> L98
            r1.close()     // Catch: java.lang.Throwable -> L96
            r9.unlock(r5)
            return r7
        L96:
            r7 = move-exception
            goto L9f
        L98:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> L9a
        L9a:
            r8 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r1, r7)     // Catch: java.lang.Throwable -> L96
            throw r8     // Catch: java.lang.Throwable -> L96
        L9f:
            r9.unlock(r5)
            throw r7
        La3:
            java.lang.String r7 = "Attempted to use connection on a different coroutine"
            androidx.sqlite.SQLite.throwSQLiteException(r3, r7)
            throw r5
        La9:
            java.lang.String r7 = "Connection is recycled"
            androidx.sqlite.SQLite.throwSQLiteException(r3, r7)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.PooledConnectionImpl.usePrepared(java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // androidx.room.Transactor
    public final Object withTransaction(Transactor.SQLiteTransactionType sQLiteTransactionType, Function2 function2, SuspendLambda suspendLambda) {
        if (this._isRecycled.get()) {
            SQLite.throwSQLiteException(21, "Connection is recycled");
            throw null;
        }
        ConnectionElement connectionElement = (ConnectionElement) suspendLambda.getContext().get(ConnectionElement.Key);
        if (connectionElement != null && connectionElement.connectionWrapper == this) {
            return transaction$1(sQLiteTransactionType, function2, suspendLambda);
        }
        SQLite.throwSQLiteException(21, "Attempted to use connection on a different coroutine");
        throw null;
    }
}
