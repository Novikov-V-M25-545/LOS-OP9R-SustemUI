package androidx.datastore.core;

import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DataStoreImpl implements DataStore {
    public int collectorCounter;
    public StandaloneCoroutine collectorJob;
    public MutexImpl collectorMutex;
    public Lazy coordinator$delegate;
    public ReplaceFileCorruptionHandler corruptionHandler;
    public SafeFlow data;
    public DataStoreInMemoryCache inMemoryCache;
    public InitDataStore readAndInit;
    public CoroutineScope scope;
    public FileStorage storage;
    public Lazy storageConnectionDelegate;
    public SimpleActor writeActor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InitDataStore extends RunOnce {
        public List initTasks;
        public /* synthetic */ DataStoreImpl this$0;

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
        
            if (r7 == r2) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
        
            if (r7 == r2) goto L27;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // androidx.datastore.core.RunOnce
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object doRun(kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws androidx.datastore.core.CorruptionException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
            /*
                r6 = this;
                androidx.datastore.core.DataStoreImpl r0 = r6.this$0
                boolean r1 = r7 instanceof androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1
                if (r1 == 0) goto L15
                r1 = r7
                androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1 r1 = (androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1 r1 = new androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1
                r1.<init>(r6, r7)
            L1a:
                java.lang.Object r7 = r1.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r3 = r1.label
                r4 = 2
                r5 = 1
                if (r3 == 0) goto L38
                if (r3 == r5) goto L34
                if (r3 != r4) goto L2c
                kotlin.ResultKt.throwOnFailure(r7)
                goto L59
            L2c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L34:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L66
            L38:
                kotlin.ResultKt.throwOnFailure(r7)
                java.util.List r7 = r6.initTasks
                if (r7 == 0) goto L5c
                boolean r7 = r7.isEmpty()
                if (r7 == 0) goto L46
                goto L5c
            L46:
                androidx.datastore.core.SingleProcessCoordinator r7 = r0.getCoordinator()
                androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1 r3 = new androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1
                r5 = 0
                r3.<init>(r0, r6, r5)
                r1.label = r4
                java.lang.Object r7 = r7.lock(r3, r1)
                if (r7 != r2) goto L59
                goto L65
            L59:
                androidx.datastore.core.Data r7 = (androidx.datastore.core.Data) r7
                goto L68
            L5c:
                r1.label = r5
                r6 = 0
                java.lang.Object r7 = androidx.datastore.core.DataStoreImpl.access$readDataOrHandleCorruption(r0, r6, r1)
                if (r7 != r2) goto L66
            L65:
                return r2
            L66:
                androidx.datastore.core.Data r7 = (androidx.datastore.core.Data) r7
            L68:
                androidx.datastore.core.DataStoreInMemoryCache r6 = r0.inMemoryCache
                r6.tryUpdate(r7)
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.InitDataStore.doRun(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$updateData$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $transform;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$transform = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = DataStoreImpl.this.new AnonymousClass2(this.$transform, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CompletableDeferredImpl completableDeferredImplCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default();
            State currentState = DataStoreImpl.this.inMemoryCache.getCurrentState();
            Function2 function2 = this.$transform;
            CoroutineContext coroutineContext = coroutineScope.getCoroutineContext();
            Message$Update message$Update = new Message$Update();
            message$Update.transform = function2;
            message$Update.ack = completableDeferredImplCompletableDeferred$default;
            message$Update.lastState = currentState;
            message$Update.callerContext = coroutineContext;
            VarHandle.storeStoreFence();
            SimpleActor simpleActor = DataStoreImpl.this.writeActor;
            Object objMo2676trySendJP2dKIU = simpleActor.messageQueue.mo2676trySendJP2dKIU(message$Update);
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Closed) {
                Throwable thM2678exceptionOrNullimpl = ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU);
                if (thM2678exceptionOrNullimpl == null) {
                    throw new ClosedSendChannelException("Channel was closed normally");
                }
                throw thM2678exceptionOrNullimpl;
            }
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                throw new IllegalStateException("Check failed.");
            }
            if (simpleActor.remainingMessages.delegate.getAndIncrement() == 0) {
                BuildersKt.launch$default(simpleActor.scope, null, null, new SimpleActor$offer$2(simpleActor, null), 3);
            }
            this.label = 1;
            Object objAwaitInternal = completableDeferredImplCompletableDeferred$default.awaitInternal(this);
            return objAwaitInternal == coroutineSingletons ? coroutineSingletons : objAwaitInternal;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$decrementCollector(androidx.datastore.core.DataStoreImpl r4, kotlin.coroutines.jvm.internal.ContinuationImpl r5) {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof androidx.datastore.core.DataStoreImpl$decrementCollector$1
            if (r0 == 0) goto L16
            r0 = r5
            androidx.datastore.core.DataStoreImpl$decrementCollector$1 r0 = (androidx.datastore.core.DataStoreImpl$decrementCollector$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.datastore.core.DataStoreImpl$decrementCollector$1 r0 = new androidx.datastore.core.DataStoreImpl$decrementCollector$1
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L47
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.sync.MutexImpl r5 = r4.collectorMutex
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r0 = r5.lock(r0)
            if (r0 != r1) goto L46
            return r1
        L46:
            r0 = r5
        L47:
            r5 = 0
            int r1 = r4.collectorCounter     // Catch: java.lang.Throwable -> L58
            int r1 = r1 + (-1)
            r4.collectorCounter = r1     // Catch: java.lang.Throwable -> L58
            if (r1 != 0) goto L5c
            kotlinx.coroutines.StandaloneCoroutine r1 = r4.collectorJob     // Catch: java.lang.Throwable -> L58
            if (r1 == 0) goto L5a
            r1.cancel(r5)     // Catch: java.lang.Throwable -> L58
            goto L5a
        L58:
            r4 = move-exception
            goto L62
        L5a:
            r4.collectorJob = r5     // Catch: java.lang.Throwable -> L58
        L5c:
            r0.unlock(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L62:
            r0.unlock(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.access$decrementCollector(androidx.datastore.core.DataStoreImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$handleUpdate(androidx.datastore.core.DataStoreImpl r7, androidx.datastore.core.Message$Update r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7.getClass()
            boolean r0 = r9 instanceof androidx.datastore.core.DataStoreImpl$handleUpdate$1
            if (r0 == 0) goto L16
            r0 = r9
            androidx.datastore.core.DataStoreImpl$handleUpdate$1 r0 = (androidx.datastore.core.DataStoreImpl$handleUpdate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.datastore.core.DataStoreImpl$handleUpdate$1 r0 = new androidx.datastore.core.DataStoreImpl$handleUpdate$1
            r0.<init>(r7, r9)
        L1b:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r7 = r0.L$0
            kotlinx.coroutines.CompletableDeferred r7 = (kotlinx.coroutines.CompletableDeferred) r7
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L2e
            goto L62
        L2e:
            r8 = move-exception
            goto L5e
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.CompletableDeferredImpl r9 = r8.ack
            kotlin.coroutines.CoroutineContext r2 = r8.callerContext     // Catch: java.lang.Throwable -> L5c
            kotlin.coroutines.CoroutineContext r4 = r0.getContext()     // Catch: java.lang.Throwable -> L5c
            kotlin.coroutines.CoroutineContext r2 = r2.plus(r4)     // Catch: java.lang.Throwable -> L5c
            androidx.datastore.core.DataStoreImpl$handleUpdate$2$1 r4 = new androidx.datastore.core.DataStoreImpl$handleUpdate$2$1     // Catch: java.lang.Throwable -> L5c
            r5 = 0
            r4.<init>(r7, r8, r5)     // Catch: java.lang.Throwable -> L5c
            r0.L$0 = r9     // Catch: java.lang.Throwable -> L5c
            r0.label = r3     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)     // Catch: java.lang.Throwable -> L5c
            if (r7 != r1) goto L58
            return r1
        L58:
            r6 = r9
            r9 = r7
            r7 = r6
            goto L62
        L5c:
            r8 = move-exception
            r7 = r9
        L5e:
            kotlin.Result$Failure r9 = kotlin.ResultKt.createFailure(r8)
        L62:
            java.lang.Throwable r8 = kotlin.Result.m2649exceptionOrNullimpl(r9)
            kotlinx.coroutines.CompletableDeferredImpl r7 = (kotlinx.coroutines.CompletableDeferredImpl) r7
            if (r8 != 0) goto L6e
            r7.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(r9)
            goto L71
        L6e:
            r7.completeExceptionally(r8)
        L71:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.access$handleUpdate(androidx.datastore.core.DataStoreImpl, androidx.datastore.core.Message$Update, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$incrementCollector(androidx.datastore.core.DataStoreImpl r4, kotlin.coroutines.jvm.internal.ContinuationImpl r5) {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof androidx.datastore.core.DataStoreImpl$incrementCollector$1
            if (r0 == 0) goto L16
            r0 = r5
            androidx.datastore.core.DataStoreImpl$incrementCollector$1 r0 = (androidx.datastore.core.DataStoreImpl$incrementCollector$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.datastore.core.DataStoreImpl$incrementCollector$1 r0 = new androidx.datastore.core.DataStoreImpl$incrementCollector$1
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L47
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.sync.MutexImpl r5 = r4.collectorMutex
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r0 = r5.lock(r0)
            if (r0 != r1) goto L46
            return r1
        L46:
            r0 = r5
        L47:
            r5 = 0
            int r1 = r4.collectorCounter     // Catch: java.lang.Throwable -> L5e
            int r1 = r1 + r3
            r4.collectorCounter = r1     // Catch: java.lang.Throwable -> L5e
            if (r1 != r3) goto L60
            kotlinx.coroutines.CoroutineScope r1 = r4.scope     // Catch: java.lang.Throwable -> L5e
            androidx.datastore.core.DataStoreImpl$incrementCollector$2$1 r2 = new androidx.datastore.core.DataStoreImpl$incrementCollector$2$1     // Catch: java.lang.Throwable -> L5e
            r2.<init>(r4, r5)     // Catch: java.lang.Throwable -> L5e
            r3 = 3
            kotlinx.coroutines.StandaloneCoroutine r1 = kotlinx.coroutines.BuildersKt.launch$default(r1, r5, r5, r2, r3)     // Catch: java.lang.Throwable -> L5e
            r4.collectorJob = r1     // Catch: java.lang.Throwable -> L5e
            goto L60
        L5e:
            r4 = move-exception
            goto L66
        L60:
            r0.unlock(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L66:
            r0.unlock(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.access$incrementCollector(androidx.datastore.core.DataStoreImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if (r2.runIfNeeded(r0) == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$readAndInitOrPropagateAndThrowFailure(androidx.datastore.core.DataStoreImpl r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws java.lang.Throwable {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1
            if (r0 == 0) goto L16
            r0 = r7
            androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1 r0 = (androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1 r0 = new androidx.datastore.core.DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            int r0 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L2f
            goto L60
        L2f:
            r7 = move-exception
            goto L67
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4d
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.datastore.core.SingleProcessCoordinator r7 = r6.getCoordinator()
            r0.label = r4
            java.lang.Object r7 = r7.getVersion()
            if (r7 != r1) goto L4d
            goto L5f
        L4d:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            androidx.datastore.core.DataStoreImpl$InitDataStore r2 = r6.readAndInit     // Catch: java.lang.Throwable -> L63
            r0.I$0 = r7     // Catch: java.lang.Throwable -> L63
            r0.label = r3     // Catch: java.lang.Throwable -> L63
            java.lang.Object r6 = r2.runIfNeeded(r0)     // Catch: java.lang.Throwable -> L63
            if (r6 != r1) goto L60
        L5f:
            return r1
        L60:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L63:
            r0 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L67:
            androidx.datastore.core.DataStoreInMemoryCache r6 = r6.inMemoryCache
            androidx.datastore.core.ReadException r1 = new androidx.datastore.core.ReadException
            r1.<init>(r7, r0)
            r6.tryUpdate(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.access$readAndInitOrPropagateAndThrowFailure(androidx.datastore.core.DataStoreImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
    
        if (r10 == r2) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a3, code lost:
    
        if (r10 == r2) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$readDataAndUpdateCache(androidx.datastore.core.DataStoreImpl r8, boolean r9, kotlin.coroutines.Continuation r10) {
        /*
            androidx.datastore.core.DataStoreInMemoryCache r0 = r8.inMemoryCache
            boolean r1 = r10 instanceof androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$1
            if (r1 == 0) goto L15
            r1 = r10
            androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$1 r1 = (androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$1 r1 = new androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$1
            r1.<init>(r8, r10)
        L1a:
            java.lang.Object r10 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 3
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L46
            if (r3 == r6) goto L3c
            if (r3 == r5) goto L38
            if (r3 != r4) goto L30
            kotlin.ResultKt.throwOnFailure(r10)
            goto La6
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L8f
        L3c:
            boolean r9 = r1.Z$0
            java.lang.Object r3 = r1.L$0
            androidx.datastore.core.State r3 = (androidx.datastore.core.State) r3
            kotlin.ResultKt.throwOnFailure(r10)
            goto L62
        L46:
            kotlin.ResultKt.throwOnFailure(r10)
            androidx.datastore.core.State r3 = r0.getCurrentState()
            boolean r10 = r3 instanceof androidx.datastore.core.UnInitialized
            if (r10 != 0) goto Lbe
            androidx.datastore.core.SingleProcessCoordinator r10 = r8.getCoordinator()
            r1.L$0 = r3
            r1.Z$0 = r9
            r1.label = r6
            java.lang.Object r10 = r10.getVersion()
            if (r10 != r2) goto L62
            goto La5
        L62:
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            boolean r6 = r3 instanceof androidx.datastore.core.Data
            if (r6 == 0) goto L72
            r7 = r3
            androidx.datastore.core.Data r7 = (androidx.datastore.core.Data) r7
            int r7 = r7.version
            goto L73
        L72:
            r7 = -1
        L73:
            if (r6 == 0) goto L78
            if (r10 != r7) goto L78
            return r3
        L78:
            r10 = 0
            if (r9 == 0) goto L92
            androidx.datastore.core.SingleProcessCoordinator r9 = r8.getCoordinator()
            androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3 r3 = new androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3
            r3.<init>(r8, r10)
            r1.L$0 = r10
            r1.label = r5
            java.lang.Object r10 = r9.lock(r3, r1)
            if (r10 != r2) goto L8f
            goto La5
        L8f:
            kotlin.Pair r10 = (kotlin.Pair) r10
            goto La8
        L92:
            androidx.datastore.core.SingleProcessCoordinator r9 = r8.getCoordinator()
            androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4 r3 = new androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4
            r3.<init>(r8, r7, r10)
            r1.L$0 = r10
            r1.label = r4
            java.lang.Object r10 = r9.tryLock(r3, r1)
            if (r10 != r2) goto La6
        La5:
            return r2
        La6:
            kotlin.Pair r10 = (kotlin.Pair) r10
        La8:
            java.lang.Object r8 = r10.component1()
            androidx.datastore.core.State r8 = (androidx.datastore.core.State) r8
            java.lang.Object r9 = r10.component2()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Lbd
            r0.tryUpdate(r8)
        Lbd:
            return r8
        Lbe:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.access$readDataAndUpdateCache(androidx.datastore.core.DataStoreImpl, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0091 A[Catch: CorruptionException -> 0x005f, TryCatch #2 {CorruptionException -> 0x005f, blocks: (B:19:0x005a, B:54:0x00ea, B:24:0x0064, B:51:0x00cf, B:32:0x0079, B:40:0x0091, B:42:0x0097, B:36:0x0082, B:48:0x00be), top: B:81:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0122 A[Catch: all -> 0x014b, TryCatch #1 {all -> 0x014b, blocks: (B:61:0x0112, B:63:0x0122, B:64:0x0127), top: B:80:0x0112 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0127 A[Catch: all -> 0x014b, TRY_LEAVE, TryCatch #1 {all -> 0x014b, blocks: (B:61:0x0112, B:63:0x0122, B:64:0x0127), top: B:80:0x0112 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$readDataOrHandleCorruption(androidx.datastore.core.DataStoreImpl r9, boolean r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) throws androidx.datastore.core.CorruptionException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.access$readDataOrHandleCorruption(androidx.datastore.core.DataStoreImpl, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final SingleProcessCoordinator getCoordinator() {
        return (SingleProcessCoordinator) this.coordinator$delegate.getValue();
    }

    @Override // androidx.datastore.core.DataStore
    public final Flow getData() {
        return this.data;
    }

    public final Object readDataFromFileOrDefault(ContinuationImpl continuationImpl) {
        return ((FileStorageConnection) this.storageConnectionDelegate.getValue()).readScope(new StorageConnectionKt$readData$2(3, null), continuationImpl);
    }

    @Override // androidx.datastore.core.DataStore
    public final Object updateData(Continuation continuation, Function2 function2) {
        UpdatingDataContextElement updatingDataContextElement = (UpdatingDataContextElement) continuation.getContext().get(UpdatingDataContextElement$Companion$Key.INSTANCE);
        if (updatingDataContextElement != null) {
            updatingDataContextElement.checkNotUpdating(this);
        }
        UpdatingDataContextElement updatingDataContextElement2 = new UpdatingDataContextElement();
        updatingDataContextElement2.parent = updatingDataContextElement;
        updatingDataContextElement2.instance = this;
        VarHandle.storeStoreFence();
        return BuildersKt.withContext(updatingDataContextElement2, new AnonymousClass2(function2, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object writeData$datastore_core(java.lang.Object r11, boolean r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof androidx.datastore.core.DataStoreImpl$writeData$1
            if (r0 == 0) goto L13
            r0 = r13
            androidx.datastore.core.DataStoreImpl$writeData$1 r0 = (androidx.datastore.core.DataStoreImpl$writeData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.core.DataStoreImpl$writeData$1 r0 = new androidx.datastore.core.DataStoreImpl$writeData$1
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r10 = r0.L$0
            kotlin.jvm.internal.Ref$IntRef r10 = (kotlin.jvm.internal.Ref$IntRef) r10
            kotlin.ResultKt.throwOnFailure(r13)
            goto L58
        L2b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L33:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef
            r5.<init>()
            kotlin.Lazy r13 = r10.storageConnectionDelegate
            java.lang.Object r13 = r13.getValue()
            androidx.datastore.core.FileStorageConnection r13 = (androidx.datastore.core.FileStorageConnection) r13
            androidx.datastore.core.DataStoreImpl$writeData$2 r4 = new androidx.datastore.core.DataStoreImpl$writeData$2
            r9 = 0
            r6 = r10
            r7 = r11
            r8 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r10 = r13.writeScope(r4, r0)
            if (r10 != r1) goto L57
            return r1
        L57:
            r10 = r5
        L58:
            int r10 = r10.element
            java.lang.Integer r11 = new java.lang.Integer
            r11.<init>(r10)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl.writeData$datastore_core(java.lang.Object, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
