package androidx.room;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor$Key;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.ThreadLocalElement;
import kotlinx.coroutines.internal.ThreadLocalKey;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1 implements Runnable {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ RoomDatabase $this_startTransactionCoroutine;
    public /* synthetic */ Function2 $transactionBlock;

    /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CancellableContinuation $continuation;
        final /* synthetic */ RoomDatabase $this_startTransactionCoroutine;
        final /* synthetic */ Function2 $transactionBlock;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RoomDatabase roomDatabase, CancellableContinuation cancellableContinuation, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$this_startTransactionCoroutine = roomDatabase;
            this.$continuation = cancellableContinuation;
            this.$transactionBlock = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_startTransactionCoroutine, this.$continuation, this.$transactionBlock, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Continuation continuation;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext.Element element = ((CoroutineScope) this.L$0).getCoroutineContext().get(ContinuationInterceptor$Key.$$INSTANCE);
                element.getClass();
                CoroutineDispatcher coroutineDispatcher = (CoroutineDispatcher) element;
                RoomDatabase roomDatabase = this.$this_startTransactionCoroutine;
                TransactionElement transactionElement = new TransactionElement();
                transactionElement.transactionDispatcher = coroutineDispatcher;
                VarHandle.storeStoreFence();
                CoroutineContext coroutineContextPlus = CoroutineContext.DefaultImpls.plus(coroutineDispatcher, transactionElement);
                ThreadLocal threadLocal = roomDatabase.suspendingTransactionContext;
                ThreadLocalElement threadLocalElement = new ThreadLocalElement();
                threadLocalElement.value = coroutineContextPlus;
                threadLocalElement.threadLocal = threadLocal;
                ThreadLocalKey threadLocalKey = new ThreadLocalKey();
                threadLocalKey.threadLocal = threadLocal;
                VarHandle.storeStoreFence();
                threadLocalElement.key = threadLocalKey;
                VarHandle.storeStoreFence();
                CoroutineContext coroutineContextPlus2 = coroutineContextPlus.plus(threadLocalElement);
                CancellableContinuation cancellableContinuation = this.$continuation;
                Function2 function2 = this.$transactionBlock;
                this.L$0 = cancellableContinuation;
                this.label = 1;
                obj = BuildersKt.withContext(coroutineContextPlus2, function2, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                continuation = cancellableContinuation;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                continuation = (Continuation) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            continuation.resumeWith(obj);
            return Unit.INSTANCE;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            BuildersKt.runBlocking(this.$continuation.context.minusKey(ContinuationInterceptor$Key.$$INSTANCE), new AnonymousClass1(this.$this_startTransactionCoroutine, this.$continuation, this.$transactionBlock, null));
        } catch (Throwable th) {
            this.$continuation.cancel(th);
        }
    }
}
