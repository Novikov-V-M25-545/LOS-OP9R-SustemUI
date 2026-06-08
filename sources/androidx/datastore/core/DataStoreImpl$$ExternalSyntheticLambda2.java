package androidx.datastore.core;

import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DataStoreImpl$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ DataStoreImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DataStoreImpl dataStoreImpl = this.f$0;
        Lazy lazy = dataStoreImpl.storageConnectionDelegate;
        Throwable th = (Throwable) obj;
        if (th != null) {
            DataStoreInMemoryCache dataStoreInMemoryCache = dataStoreImpl.inMemoryCache;
            Final r1 = new Final(Integer.MAX_VALUE);
            r1.finalException = th;
            VarHandle.storeStoreFence();
            dataStoreInMemoryCache.tryUpdate(r1);
        }
        if (lazy.isInitialized()) {
            ((FileStorageConnection) lazy.getValue()).close();
        }
        return Unit.INSTANCE;
    }
}
