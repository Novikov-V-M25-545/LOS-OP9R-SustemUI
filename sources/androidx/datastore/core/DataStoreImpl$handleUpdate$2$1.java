package androidx.datastore.core;

import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DataStoreImpl$handleUpdate$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ DataStoreImpl $this_runCatching;
    final /* synthetic */ Message$Update $update;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$handleUpdate$2$1(DataStoreImpl dataStoreImpl, Message$Update message$Update, Continuation continuation) {
        super(2, continuation);
        this.$this_runCatching = dataStoreImpl;
        this.$update = message$Update;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DataStoreImpl$handleUpdate$2$1(this.$this_runCatching, this.$update, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DataStoreImpl$handleUpdate$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            State currentState = this.$this_runCatching.inMemoryCache.getCurrentState();
            if (currentState instanceof Data) {
                DataStoreImpl dataStoreImpl = this.$this_runCatching;
                Message$Update message$Update = this.$update;
                Function2 function2 = message$Update.transform;
                CoroutineContext coroutineContext = message$Update.callerContext;
                this.label = 1;
                Object objLock = dataStoreImpl.getCoordinator().lock(new DataStoreImpl$transformAndWrite$2(dataStoreImpl, coroutineContext, function2, null), this);
                if (objLock != coroutineSingletons) {
                    return objLock;
                }
            } else {
                if (!(currentState instanceof ReadException) && !(currentState instanceof UnInitialized)) {
                    if (currentState instanceof Final) {
                        throw ((Final) currentState).finalException;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (currentState != this.$update.lastState) {
                    throw ((ReadException) currentState).readException;
                }
                DataStoreImpl dataStoreImpl2 = this.$this_runCatching;
                this.label = 2;
                if (DataStoreImpl.access$readAndInitOrPropagateAndThrowFailure(dataStoreImpl2, this) != coroutineSingletons) {
                }
            }
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        if (i != 2) {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        DataStoreImpl dataStoreImpl3 = this.$this_runCatching;
        Message$Update message$Update2 = this.$update;
        Function2 function22 = message$Update2.transform;
        CoroutineContext coroutineContext2 = message$Update2.callerContext;
        this.label = 3;
        Object objLock2 = dataStoreImpl3.getCoordinator().lock(new DataStoreImpl$transformAndWrite$2(dataStoreImpl3, coroutineContext2, function22, null), this);
        return objLock2 == coroutineSingletons ? coroutineSingletons : objLock2;
    }
}
