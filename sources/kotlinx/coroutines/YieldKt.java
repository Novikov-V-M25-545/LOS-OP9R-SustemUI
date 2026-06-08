package kotlinx.coroutines;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class YieldKt {
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object yield(kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            kotlin.coroutines.CoroutineContext r0 = r8.getContext()
            kotlinx.coroutines.JobKt.ensureActive(r0)
            kotlin.coroutines.Continuation r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r8)
            boolean r1 = r8 instanceof kotlinx.coroutines.internal.DispatchedContinuation
            if (r1 == 0) goto L12
            kotlinx.coroutines.internal.DispatchedContinuation r8 = (kotlinx.coroutines.internal.DispatchedContinuation) r8
            goto L13
        L12:
            r8 = 0
        L13:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            if (r8 != 0) goto L1a
        L17:
            r8 = r1
            goto L8c
        L1a:
            kotlinx.coroutines.CoroutineDispatcher r2 = r8.dispatcher
            boolean r2 = kotlinx.coroutines.internal.DispatchedContinuationKt.safeIsDispatchNeeded(r2, r0)
            r3 = 1
            if (r2 == 0) goto L2d
            r8._state = r1
            r8.resumeMode = r3
            kotlinx.coroutines.CoroutineDispatcher r2 = r8.dispatcher
            r2.dispatchYield(r0, r8)
            goto L8a
        L2d:
            kotlinx.coroutines.YieldContext r2 = new kotlinx.coroutines.YieldContext
            kotlinx.coroutines.YieldContext$Key r4 = kotlinx.coroutines.YieldContext.Key
            r2.<init>(r4)
            kotlin.coroutines.CoroutineContext r0 = r0.plus(r2)
            r8._state = r1
            r8.resumeMode = r3
            kotlinx.coroutines.CoroutineDispatcher r4 = r8.dispatcher
            r4.dispatchYield(r0, r8)
            boolean r0 = r2.dispatcherWasUnconfined
            if (r0 == 0) goto L8a
            kotlinx.coroutines.EventLoopImplBase r0 = kotlinx.coroutines.ThreadLocalEventLoop.getEventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()
            kotlin.collections.ArrayDeque r2 = r0.unconfinedQueue
            if (r2 == 0) goto L52
            boolean r2 = r2.isEmpty()
            goto L53
        L52:
            r2 = r3
        L53:
            if (r2 == 0) goto L56
            goto L17
        L56:
            long r4 = r0.useCount
            r6 = 4294967296(0x100000000, double:2.121995791E-314)
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L63
            r2 = r3
            goto L64
        L63:
            r2 = 0
        L64:
            if (r2 == 0) goto L70
            r8._state = r1
            r8.resumeMode = r3
            r0.dispatchUnconfined(r8)
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            goto L8c
        L70:
            r0.incrementUseCount(r3)
            r8.run()     // Catch: java.lang.Throwable -> L80
        L76:
            boolean r2 = r0.processUnconfinedEvent()     // Catch: java.lang.Throwable -> L80
            if (r2 != 0) goto L76
        L7c:
            r0.decrementUseCount(r3)
            goto L17
        L80:
            r2 = move-exception
            r8.handleFatalException$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(r2)     // Catch: java.lang.Throwable -> L85
            goto L7c
        L85:
            r8 = move-exception
            r0.decrementUseCount(r3)
            throw r8
        L8a:
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
        L8c:
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r8 != r0) goto L91
            return r8
        L91:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.YieldKt.yield(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
