package androidx.room;

import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes.dex */
public abstract class RoomDatabaseKt {
    public static final Object compatTransactionCoroutineExecute(RoomDatabase roomDatabase, Function1 function1, Continuation continuation) {
        if (roomDatabase.inCompatibilityMode() && roomDatabase.isOpenInternal$room_runtime() && roomDatabase.inTransaction()) {
            return function1.invoke(continuation);
        }
        if (continuation.getContext().get(RoomExternalOperationElement.INSTANCE) == null) {
            return function1.invoke(continuation);
        }
        Executor executor = null;
        RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1 roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1 = new RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1(null, function1);
        TransactionElement transactionElement = (TransactionElement) continuation.getContext().get(TransactionElement.Key);
        CoroutineDispatcher coroutineDispatcher = transactionElement != null ? transactionElement.transactionDispatcher : null;
        if (coroutineDispatcher != null) {
            return BuildersKt.withContext(coroutineDispatcher, roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1, continuation);
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        cancellableContinuationImpl.initCancellability();
        try {
            TransactionExecutor transactionExecutor = roomDatabase.internalTransactionExecutor;
            if (transactionExecutor != null) {
                executor = transactionExecutor;
            }
            RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1 roomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1 = new RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1();
            roomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1.$continuation = cancellableContinuationImpl;
            roomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1.$this_startTransactionCoroutine = roomDatabase;
            roomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1.$transactionBlock = roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1;
            VarHandle.storeStoreFence();
            executor.execute(roomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1);
        } catch (RejectedExecutionException e) {
            cancellableContinuationImpl.cancel(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e));
        }
        Object result = cancellableContinuationImpl.getResult();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return result;
    }
}
