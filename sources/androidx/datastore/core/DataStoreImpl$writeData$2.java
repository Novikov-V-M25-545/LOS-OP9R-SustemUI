package androidx.datastore.core;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DataStoreImpl$writeData$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Object $newData;
    final /* synthetic */ Ref$IntRef $newVersion;
    final /* synthetic */ boolean $updateCache;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DataStoreImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$writeData$2(Ref$IntRef ref$IntRef, DataStoreImpl dataStoreImpl, Object obj, boolean z, Continuation continuation) {
        super(2, continuation);
        this.$newVersion = ref$IntRef;
        this.this$0 = dataStoreImpl;
        this.$newData = obj;
        this.$updateCache = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DataStoreImpl$writeData$2 dataStoreImpl$writeData$2 = new DataStoreImpl$writeData$2(this.$newVersion, this.this$0, this.$newData, this.$updateCache, continuation);
        dataStoreImpl$writeData$2.L$0 = obj;
        return dataStoreImpl$writeData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DataStoreImpl$writeData$2) create((FileWriteScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
    
        if (r7 == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.io.IOException {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L26
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L78
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            java.lang.Object r1 = r6.L$1
            kotlin.jvm.internal.Ref$IntRef r1 = (kotlin.jvm.internal.Ref$IntRef) r1
            java.lang.Object r4 = r6.L$0
            androidx.datastore.core.FileWriteScope r4 = (androidx.datastore.core.FileWriteScope) r4
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4d
        L26:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.L$0
            androidx.datastore.core.FileWriteScope r7 = (androidx.datastore.core.FileWriteScope) r7
            kotlin.jvm.internal.Ref$IntRef r1 = r6.$newVersion
            androidx.datastore.core.DataStoreImpl r5 = r6.this$0
            androidx.datastore.core.SingleProcessCoordinator r5 = r5.getCoordinator()
            r6.L$0 = r7
            r6.L$1 = r1
            r6.label = r4
            androidx.datastore.core.AtomicInt r4 = r5.version
            java.util.concurrent.atomic.AtomicInteger r4 = r4.delegate
            int r4 = r4.incrementAndGet()
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r4)
            if (r5 != r0) goto L4b
            goto L77
        L4b:
            r4 = r7
            r7 = r5
        L4d:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r1.element = r7
            java.lang.Object r7 = r6.$newData
            r1 = 0
            r6.L$0 = r1
            r6.L$1 = r1
            r6.label = r3
            java.util.concurrent.atomic.AtomicBoolean r3 = r4.closed
            boolean r3 = r3.get()
            if (r3 != 0) goto L97
            java.io.File r3 = r4.file
            androidx.datastore.core.FileWriteScope$writeData$2 r5 = new androidx.datastore.core.FileWriteScope$writeData$2
            r5.<init>(r4, r7, r1)
            java.lang.Object r7 = androidx.datastore.core.FileStorageKt.access$runFileDiagnosticsIfNotCorruption(r3, r5, r6)
            if (r7 != r0) goto L74
            goto L75
        L74:
            r7 = r2
        L75:
            if (r7 != r0) goto L78
        L77:
            return r0
        L78:
            boolean r7 = r6.$updateCache
            if (r7 == 0) goto L96
            androidx.datastore.core.DataStoreImpl r7 = r6.this$0
            androidx.datastore.core.DataStoreInMemoryCache r7 = r7.inMemoryCache
            androidx.datastore.core.Data r0 = new androidx.datastore.core.Data
            java.lang.Object r1 = r6.$newData
            if (r1 == 0) goto L8b
            int r3 = r1.hashCode()
            goto L8c
        L8b:
            r3 = 0
        L8c:
            kotlin.jvm.internal.Ref$IntRef r6 = r6.$newVersion
            int r6 = r6.element
            r0.<init>(r3, r6, r1)
            r7.tryUpdate(r0)
        L96:
            return r2
        L97:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "This scope has already been closed."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$writeData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
