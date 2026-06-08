package androidx.room.coroutines;

import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteDriver;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PassthroughConnectionPool implements ConnectionPool {
    public final Lazy connection;
    public final SQLiteDriver driver;
    public final String fileName;
    public final Function2 transactionWrapper;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ConnectionElement implements CoroutineContext.Element {
        public static final Key Key = new Key();
        public PassthroughConnection connectionWrapper;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Key implements CoroutineContext.Key {
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final Object fold(Object obj, Function2 function2) {
            return function2.invoke(obj, this);
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final CoroutineContext.Element get(CoroutineContext.Key key) {
            return CoroutineContext.DefaultImpls.get(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element
        public final CoroutineContext.Key getKey() {
            return Key;
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final CoroutineContext minusKey(CoroutineContext.Key key) {
            return CoroutineContext.DefaultImpls.minusKey(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final CoroutineContext plus(CoroutineContext coroutineContext) {
            return CoroutineContext.DefaultImpls.plus(this, coroutineContext);
        }
    }

    /* JADX INFO: renamed from: androidx.room.coroutines.PassthroughConnectionPool$useConnection$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ PassthroughConnection $connectionWrapper;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function2 function2, PassthroughConnection passthroughConnection, Continuation continuation) {
            super(2, continuation);
            this.$block = function2;
            this.$connectionWrapper = passthroughConnection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$block, this.$connectionWrapper, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function2 function2 = this.$block;
            PassthroughConnection passthroughConnection = this.$connectionWrapper;
            this.label = 1;
            Object objInvoke = function2.invoke(passthroughConnection, this);
            return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
        }
    }

    public PassthroughConnectionPool(SQLiteDriver sQLiteDriver, String str, Function2 function2) {
        this.driver = sQLiteDriver;
        this.fileName = str;
        this.transactionWrapper = function2;
        PassthroughConnectionPool$$ExternalSyntheticLambda0 passthroughConnectionPool$$ExternalSyntheticLambda0 = new PassthroughConnectionPool$$ExternalSyntheticLambda0();
        passthroughConnectionPool$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.connection = LazyKt__LazyJVMKt.lazy(passthroughConnectionPool$$ExternalSyntheticLambda0);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.connection.isInitialized()) {
            ((SQLiteConnection) this.connection.getValue()).close();
        }
    }

    @Override // androidx.room.coroutines.ConnectionPool
    public final Object useConnection(boolean z, Function2 function2, ContinuationImpl continuationImpl) {
        ConnectionElement connectionElement = (ConnectionElement) continuationImpl.getContext().get(ConnectionElement.Key);
        PassthroughConnection passthroughConnection = connectionElement != null ? connectionElement.connectionWrapper : null;
        if (passthroughConnection != null) {
            return function2.invoke(passthroughConnection, continuationImpl);
        }
        Function2 function22 = this.transactionWrapper;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) this.connection.getValue();
        PassthroughConnection passthroughConnection2 = new PassthroughConnection();
        passthroughConnection2.transactionWrapper = function22;
        passthroughConnection2.delegate = sQLiteConnection;
        passthroughConnection2.nestedTransactionCount = new AtomicInteger(0);
        VarHandle.storeStoreFence();
        ConnectionElement connectionElement2 = new ConnectionElement();
        connectionElement2.connectionWrapper = passthroughConnection2;
        VarHandle.storeStoreFence();
        return BuildersKt.withContext(connectionElement2, new AnonymousClass2(function2, passthroughConnection2, null), continuationImpl);
    }
}
