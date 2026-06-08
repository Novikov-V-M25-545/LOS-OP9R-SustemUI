package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DispatchedContinuationKt {
    public static final Symbol UNDEFINED = new Symbol("UNDEFINED");
    public static final Symbol REUSABLE_CLAIMED = new Symbol("REUSABLE_CLAIMED");

    /* JADX WARN: Removed duplicated region for block: B:32:0x0094 A[Catch: all -> 0x006f, DONT_GENERATE, TryCatch #2 {all -> 0x006f, blocks: (B:16:0x004d, B:18:0x005d, B:20:0x0063, B:33:0x0097, B:23:0x0071, B:25:0x0081, B:30:0x008e, B:32:0x0094, B:38:0x00a4, B:41:0x00ad, B:40:0x00aa, B:28:0x0087), top: B:54:0x004d, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void resumeCancellableWith(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof kotlinx.coroutines.internal.DispatchedContinuation
            if (r0 == 0) goto Lb8
            kotlinx.coroutines.internal.DispatchedContinuation r8 = (kotlinx.coroutines.internal.DispatchedContinuation) r8
            java.lang.Throwable r0 = kotlin.Result.m2649exceptionOrNullimpl(r7)
            if (r0 != 0) goto Le
            r1 = r7
            goto L14
        Le:
            kotlinx.coroutines.CompletedExceptionally r1 = new kotlinx.coroutines.CompletedExceptionally
            r2 = 0
            r1.<init>(r0, r2)
        L14:
            kotlinx.coroutines.CoroutineDispatcher r0 = r8.dispatcher
            kotlin.coroutines.jvm.internal.ContinuationImpl r2 = r8.continuation
            kotlin.coroutines.CoroutineContext r2 = r2.getContext()
            boolean r0 = safeIsDispatchNeeded(r0, r2)
            r2 = 1
            if (r0 == 0) goto L33
            r8._state = r1
            r8.resumeMode = r2
            kotlinx.coroutines.CoroutineDispatcher r7 = r8.dispatcher
            kotlin.coroutines.jvm.internal.ContinuationImpl r0 = r8.continuation
            kotlin.coroutines.CoroutineContext r0 = r0.getContext()
            safeDispatch(r7, r0, r8)
            return
        L33:
            kotlinx.coroutines.EventLoopImplBase r0 = kotlinx.coroutines.ThreadLocalEventLoop.getEventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()
            long r3 = r0.useCount
            r5 = 4294967296(0x100000000, double:2.121995791E-314)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 < 0) goto L4a
            r8._state = r1
            r8.resumeMode = r2
            r0.dispatchUnconfined(r8)
            goto Lb2
        L4a:
            r0.incrementUseCount(r2)
            kotlin.coroutines.jvm.internal.ContinuationImpl r1 = r8.continuation     // Catch: java.lang.Throwable -> L6f
            kotlin.coroutines.CoroutineContext r1 = r1.getContext()     // Catch: java.lang.Throwable -> L6f
            kotlinx.coroutines.Job$Key r3 = kotlinx.coroutines.Job.Key.$$INSTANCE     // Catch: java.lang.Throwable -> L6f
            kotlin.coroutines.CoroutineContext$Element r1 = r1.get(r3)     // Catch: java.lang.Throwable -> L6f
            kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1     // Catch: java.lang.Throwable -> L6f
            if (r1 == 0) goto L71
            boolean r3 = r1.isActive()     // Catch: java.lang.Throwable -> L6f
            if (r3 != 0) goto L71
            java.util.concurrent.CancellationException r7 = r1.getCancellationException()     // Catch: java.lang.Throwable -> L6f
            kotlin.Result$Failure r7 = kotlin.ResultKt.createFailure(r7)     // Catch: java.lang.Throwable -> L6f
            r8.resumeWith(r7)     // Catch: java.lang.Throwable -> L6f
            goto L97
        L6f:
            r7 = move-exception
            goto Lae
        L71:
            kotlin.coroutines.jvm.internal.ContinuationImpl r1 = r8.continuation     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r3 = r8.countOrElement     // Catch: java.lang.Throwable -> L6f
            kotlin.coroutines.CoroutineContext r4 = r1.getContext()     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r3 = kotlinx.coroutines.internal.ThreadContextKt.updateThreadContext(r4, r3)     // Catch: java.lang.Throwable -> L6f
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.internal.ThreadContextKt.NO_THREAD_ELEMENTS     // Catch: java.lang.Throwable -> L6f
            if (r3 == r5) goto L86
            kotlinx.coroutines.UndispatchedCoroutine r1 = kotlinx.coroutines.CoroutineContextKt.updateUndispatchedCompletion(r1, r4, r3)     // Catch: java.lang.Throwable -> L6f
            goto L87
        L86:
            r1 = 0
        L87:
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = r8.continuation     // Catch: java.lang.Throwable -> La1
            r5.resumeWith(r7)     // Catch: java.lang.Throwable -> La1
            if (r1 == 0) goto L94
            boolean r7 = r1.clearThreadContext()     // Catch: java.lang.Throwable -> L6f
            if (r7 == 0) goto L97
        L94:
            kotlinx.coroutines.internal.ThreadContextKt.restoreThreadContext(r4, r3)     // Catch: java.lang.Throwable -> L6f
        L97:
            boolean r7 = r0.processUnconfinedEvent()     // Catch: java.lang.Throwable -> L6f
            if (r7 != 0) goto L97
        L9d:
            r0.decrementUseCount(r2)
            goto Lb2
        La1:
            r7 = move-exception
            if (r1 == 0) goto Laa
            boolean r1 = r1.clearThreadContext()     // Catch: java.lang.Throwable -> L6f
            if (r1 == 0) goto Lad
        Laa:
            kotlinx.coroutines.internal.ThreadContextKt.restoreThreadContext(r4, r3)     // Catch: java.lang.Throwable -> L6f
        Lad:
            throw r7     // Catch: java.lang.Throwable -> L6f
        Lae:
            r8.handleFatalException$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(r7)     // Catch: java.lang.Throwable -> Lb3
            goto L9d
        Lb2:
            return
        Lb3:
            r7 = move-exception
            r0.decrementUseCount(r2)
            throw r7
        Lb8:
            r8.resumeWith(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.DispatchedContinuationKt.resumeCancellableWith(java.lang.Object, kotlin.coroutines.Continuation):void");
    }

    public static final void safeDispatch(CoroutineDispatcher coroutineDispatcher, CoroutineContext coroutineContext, Runnable runnable) {
        try {
            coroutineDispatcher.dispatch(coroutineContext, runnable);
        } catch (Throwable th) {
            throw new DispatchException(th, coroutineDispatcher, coroutineContext);
        }
    }

    public static final boolean safeIsDispatchNeeded(CoroutineDispatcher coroutineDispatcher, CoroutineContext coroutineContext) throws DispatchException {
        try {
            return coroutineDispatcher.isDispatchNeeded(coroutineContext);
        } catch (Throwable th) {
            throw new DispatchException(th, coroutineDispatcher, coroutineContext);
        }
    }
}
