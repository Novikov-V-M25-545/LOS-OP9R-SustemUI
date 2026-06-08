package androidx.room;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TransactorKt {
    public static final Object execSQL(PooledConnection pooledConnection, String str, ContinuationImpl continuationImpl) {
        Object objUsePrepared = pooledConnection.usePrepared(str, new TransactorKt$$ExternalSyntheticLambda0(), continuationImpl);
        return objUsePrepared == CoroutineSingletons.COROUTINE_SUSPENDED ? objUsePrepared : Unit.INSTANCE;
    }
}
