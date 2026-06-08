package kotlinx.coroutines;

import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.CancelHandler;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.DispatchedContinuationKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class CancellableContinuationImpl extends DispatchedTask implements CancellableContinuation, CoroutineStackFrame, Waiter {
    public final AtomicInt _decisionAndIndex;
    public final AtomicRef _parentHandle;
    public final AtomicRef _state;
    public final CoroutineContext context;
    public final Continuation delegate;

    public CancellableContinuationImpl(int i, Continuation continuation) {
        super(i);
        this.delegate = continuation;
        this.context = continuation.getContext();
        this._decisionAndIndex = AtomicFU.atomic(536870911);
        this._state = AtomicFU.atomic(Active.INSTANCE);
        this._parentHandle = AtomicFU.atomic((Object) null);
    }

    public static void multipleHandlersError(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public static Object resumedState(NotCompleted notCompleted, Object obj, int i, Function3 function3) {
        if (obj instanceof CompletedExceptionally) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (function3 != null || (notCompleted instanceof CancelHandler)) {
            return new CompletedContinuation(obj, notCompleted instanceof CancelHandler ? (CancelHandler) notCompleted : null, function3, (Throwable) null, 16);
        }
        return obj;
    }

    public final void callCancelHandler(CancelHandler cancelHandler, Throwable th) {
        try {
            cancelHandler.invoke(th);
        } catch (Throwable th2) {
            CoroutineExceptionHandlerKt.handleCoroutineException(new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2), this.context);
        }
    }

    public final void callOnCancellation(Function3 function3, Throwable th, Object obj) {
        try {
            function3.invoke(th, obj, this.context);
        } catch (Throwable th2) {
            CoroutineExceptionHandlerKt.handleCoroutineException(new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2), this.context);
        }
    }

    public final void callSegmentOnCancellation(Segment segment, Throwable th) {
        int i = this._decisionAndIndex.value & 536870911;
        if (i == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            segment.onCancellation(i, this.context);
        } catch (Throwable th2) {
            CoroutineExceptionHandlerKt.handleCoroutineException(new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2), this.context);
        }
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final boolean cancel(Throwable th) {
        Object obj;
        CancelledContinuation cancelledContinuation;
        Throwable cancellationException;
        AtomicRef atomicRef;
        AtomicRef atomicRef2 = this._state;
        do {
            obj = atomicRef2.value;
            if (!(obj instanceof NotCompleted)) {
                return false;
            }
            boolean z = (obj instanceof CancelHandler) || (obj instanceof Segment);
            if (th == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th;
            }
            cancelledContinuation = new CancelledContinuation(cancellationException, z);
            cancelledContinuation._resumed = AtomicFU.atomic(false);
            VarHandle.storeStoreFence();
            atomicRef = this._state;
            atomicRef.getClass();
        } while (!AtomicRef.FU.compareAndSet(atomicRef, obj, cancelledContinuation));
        NotCompleted notCompleted = (NotCompleted) obj;
        if (notCompleted instanceof CancelHandler) {
            callCancelHandler((CancelHandler) obj, th);
        } else if (notCompleted instanceof Segment) {
            callSegmentOnCancellation((Segment) obj, th);
        }
        detachChildIfNonReusable();
        dispatchResume(this.resumeMode);
        return true;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final void cancelCompletedResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Throwable th) {
        Throwable th2;
        AtomicRef atomicRef = this._state;
        while (true) {
            Object obj = atomicRef.value;
            if (obj instanceof NotCompleted) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof CompletedExceptionally) {
                return;
            }
            if (obj instanceof CompletedContinuation) {
                CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                if (completedContinuation.cancelCause != null) {
                    throw new IllegalStateException("Must be called at most once");
                }
                CompletedContinuation completedContinuationCopy$default = CompletedContinuation.copy$default(completedContinuation, null, th, 15);
                AtomicRef atomicRef2 = this._state;
                atomicRef2.getClass();
                if (AtomicRef.FU.compareAndSet(atomicRef2, obj, completedContinuationCopy$default)) {
                    CancelHandler cancelHandler = completedContinuation.cancelHandler;
                    if (cancelHandler != null) {
                        callCancelHandler(cancelHandler, th);
                    }
                    Function3 function3 = completedContinuation.onCancellation;
                    if (function3 != null) {
                        callOnCancellation(function3, th, completedContinuation.result);
                        return;
                    }
                    return;
                }
                th2 = th;
            } else {
                AtomicRef atomicRef3 = this._state;
                th2 = th;
                CompletedContinuation completedContinuation2 = new CompletedContinuation(obj, (CancelHandler) null, (Function3) null, th2, 14);
                atomicRef3.getClass();
                if (AtomicRef.FU.compareAndSet(atomicRef3, obj, completedContinuation2)) {
                    return;
                }
            }
            th = th2;
        }
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final void completeResume(Object obj) {
        dispatchResume(this.resumeMode);
    }

    public final void detachChild$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        DisposableHandle disposableHandle = (DisposableHandle) this._parentHandle.value;
        if (disposableHandle == null) {
            return;
        }
        disposableHandle.dispose();
        this._parentHandle.value = NonDisposableHandle.INSTANCE;
    }

    public final void detachChildIfNonReusable() {
        if (isReusable()) {
            return;
        }
        detachChild$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
    }

    public final void dispatchResume(int i) {
        int i2;
        AtomicInt atomicInt;
        int i3;
        AtomicInt atomicInt2 = this._decisionAndIndex;
        do {
            i2 = atomicInt2.value;
            int i4 = i2 >> 29;
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                Continuation continuation = this.delegate;
                boolean z = i == 4;
                if (!z && (continuation instanceof DispatchedContinuation)) {
                    boolean z2 = i == 1 || i == 2;
                    int i5 = this.resumeMode;
                    if (z2 == (i5 == 1 || i5 == 2)) {
                        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
                        CoroutineDispatcher coroutineDispatcher = dispatchedContinuation.dispatcher;
                        CoroutineContext context = dispatchedContinuation.continuation.getContext();
                        if (DispatchedContinuationKt.safeIsDispatchNeeded(coroutineDispatcher, context)) {
                            DispatchedContinuationKt.safeDispatch(coroutineDispatcher, context, this);
                            return;
                        }
                        EventLoopImplBase eventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = ThreadLocalEventLoop.getEventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
                        if (eventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host.useCount >= 4294967296L) {
                            eventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host.dispatchUnconfined(this);
                            return;
                        }
                        eventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host.incrementUseCount(true);
                        try {
                            DispatchedTaskKt.resume(this, this.delegate, true);
                            do {
                            } while (eventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host.processUnconfinedEvent());
                        } finally {
                            try {
                            } finally {
                            }
                        }
                        return;
                    }
                }
                DispatchedTaskKt.resume(this, continuation, z);
                return;
            }
            atomicInt = this._decisionAndIndex;
            i3 = 1073741824 + (536870911 & i2);
            atomicInt.getClass();
        } while (!AtomicInt.FU.compareAndSet(atomicInt, i2, i3));
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.delegate;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.context;
    }

    public Throwable getContinuationCancellationCause(JobSupport jobSupport) {
        return jobSupport.getCancellationException();
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final Continuation getDelegate$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        return this.delegate;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final Throwable getExceptionalResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Object obj) {
        Throwable exceptionalResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = super.getExceptionalResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(obj);
        if (exceptionalResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host != null) {
            return exceptionalResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host;
        }
        return null;
    }

    public final Object getResult() {
        int i;
        Job job;
        AtomicInt atomicInt;
        int i2;
        boolean zIsReusable = isReusable();
        AtomicInt atomicInt2 = this._decisionAndIndex;
        do {
            i = atomicInt2.value;
            int i3 = i >> 29;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zIsReusable) {
                    releaseClaimedReusableContinuation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
                }
                Object obj = this._state.value;
                if (obj instanceof CompletedExceptionally) {
                    throw ((CompletedExceptionally) obj).cause;
                }
                int i4 = this.resumeMode;
                if ((i4 != 1 && i4 != 2) || (job = (Job) this.context.get(Job.Key.$$INSTANCE)) == null || job.isActive()) {
                    return getSuccessfulResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(obj);
                }
                CancellationException cancellationException = job.getCancellationException();
                cancelCompletedResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(cancellationException);
                throw cancellationException;
            }
            atomicInt = this._decisionAndIndex;
            i2 = 536870912 + (536870911 & i);
            atomicInt.getClass();
        } while (!AtomicInt.FU.compareAndSet(atomicInt, i, i2));
        if (((DisposableHandle) this._parentHandle.value) == null) {
            installParentHandle();
        }
        if (zIsReusable) {
            releaseClaimedReusableContinuation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
        }
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final Object getSuccessfulResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Object obj) {
        return obj instanceof CompletedContinuation ? ((CompletedContinuation) obj).result : obj;
    }

    public final void initCancellability() {
        DisposableHandle disposableHandleInstallParentHandle = installParentHandle();
        if (disposableHandleInstallParentHandle != null && isCompleted()) {
            disposableHandleInstallParentHandle.dispose();
            this._parentHandle.value = NonDisposableHandle.INSTANCE;
        }
    }

    public final DisposableHandle installParentHandle() {
        Job job = (Job) this.context.get(Job.Key.$$INSTANCE);
        if (job == null) {
            return null;
        }
        ChildContinuation childContinuation = new ChildContinuation();
        childContinuation.child = this;
        VarHandle.storeStoreFence();
        DisposableHandle disposableHandleInvokeOnCompletion = JobKt.invokeOnCompletion(job, true, childContinuation);
        this._parentHandle.compareAndSet(null, disposableHandleInvokeOnCompletion);
        return disposableHandleInvokeOnCompletion;
    }

    @Override // kotlinx.coroutines.Waiter
    public final void invokeOnCancellation(Segment segment, int i) {
        int i2;
        AtomicInt atomicInt = this._decisionAndIndex;
        do {
            i2 = atomicInt.value;
            if ((i2 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!AtomicInt.FU.compareAndSet(atomicInt, i2, ((i2 >> 29) << 29) + i));
        invokeOnCancellationImpl(segment);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x009b, code lost:
    
        multipleHandlersError(r8, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x009e, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void invokeOnCancellationImpl(kotlinx.coroutines.NotCompleted r8) {
        /*
            r7 = this;
            kotlinx.atomicfu.AtomicRef r0 = r7._state
        L2:
            java.lang.Object r2 = r0.value
            boolean r1 = r2 instanceof kotlinx.coroutines.Active
            if (r1 == 0) goto L17
            kotlinx.atomicfu.AtomicRef r1 = r7._state
            r1.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = kotlinx.atomicfu.AtomicRef.FU
            boolean r1 = r3.compareAndSet(r1, r2, r8)
            if (r1 == 0) goto L2
            goto L9a
        L17:
            boolean r1 = r2 instanceof kotlinx.coroutines.CancelHandler
            r3 = 0
            if (r1 != 0) goto L9b
            boolean r1 = r2 instanceof kotlinx.coroutines.internal.Segment
            if (r1 != 0) goto L9b
            boolean r1 = r2 instanceof kotlinx.coroutines.CompletedExceptionally
            if (r1 == 0) goto L49
            r0 = r2
            kotlinx.coroutines.CompletedExceptionally r0 = (kotlinx.coroutines.CompletedExceptionally) r0
            kotlinx.atomicfu.AtomicBoolean r1 = r0._handled
            boolean r1 = r1.compareAndSet()
            if (r1 == 0) goto L45
            boolean r1 = r2 instanceof kotlinx.coroutines.CancelledContinuation
            if (r1 == 0) goto L9a
            java.lang.Throwable r0 = r0.cause
            boolean r1 = r8 instanceof kotlinx.coroutines.CancelHandler
            if (r1 == 0) goto L3f
            kotlinx.coroutines.CancelHandler r8 = (kotlinx.coroutines.CancelHandler) r8
            r7.callCancelHandler(r8, r0)
            return
        L3f:
            kotlinx.coroutines.internal.Segment r8 = (kotlinx.coroutines.internal.Segment) r8
            r7.callSegmentOnCancellation(r8, r0)
            return
        L45:
            multipleHandlersError(r8, r2)
            throw r3
        L49:
            boolean r1 = r2 instanceof kotlinx.coroutines.CompletedContinuation
            if (r1 == 0) goto L7c
            r1 = r2
            kotlinx.coroutines.CompletedContinuation r1 = (kotlinx.coroutines.CompletedContinuation) r1
            kotlinx.coroutines.CancelHandler r4 = r1.cancelHandler
            if (r4 != 0) goto L78
            boolean r4 = r8 instanceof kotlinx.coroutines.internal.Segment
            if (r4 == 0) goto L59
            return
        L59:
            r4 = r8
            kotlinx.coroutines.CancelHandler r4 = (kotlinx.coroutines.CancelHandler) r4
            java.lang.Throwable r5 = r1.cancelCause
            if (r5 == 0) goto L64
            r7.callCancelHandler(r4, r5)
            return
        L64:
            r5 = 29
            kotlinx.coroutines.CompletedContinuation r1 = kotlinx.coroutines.CompletedContinuation.copy$default(r1, r4, r3, r5)
            kotlinx.atomicfu.AtomicRef r3 = r7._state
            r3.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = kotlinx.atomicfu.AtomicRef.FU
            boolean r1 = r4.compareAndSet(r3, r2, r1)
            if (r1 == 0) goto L2
            goto L9a
        L78:
            multipleHandlersError(r8, r2)
            throw r3
        L7c:
            boolean r1 = r8 instanceof kotlinx.coroutines.internal.Segment
            if (r1 == 0) goto L81
            return
        L81:
            r3 = r8
            kotlinx.coroutines.CancelHandler r3 = (kotlinx.coroutines.CancelHandler) r3
            kotlinx.coroutines.CompletedContinuation r1 = new kotlinx.coroutines.CompletedContinuation
            r5 = 0
            r6 = 28
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            kotlinx.atomicfu.AtomicRef r3 = r7._state
            r3.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = kotlinx.atomicfu.AtomicRef.FU
            boolean r1 = r4.compareAndSet(r3, r2, r1)
            if (r1 == 0) goto L2
        L9a:
            return
        L9b:
            multipleHandlersError(r8, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.CancellableContinuationImpl.invokeOnCancellationImpl(kotlinx.coroutines.NotCompleted):void");
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final boolean isActive() {
        return this._state.value instanceof NotCompleted;
    }

    public final boolean isCancelled$1() {
        return this._state.value instanceof CancelledContinuation;
    }

    public final boolean isCompleted() {
        return !(this._state.value instanceof NotCompleted);
    }

    public final boolean isReusable() {
        return this.resumeMode == 2 && ((DispatchedContinuation) this.delegate)._reusableCancellableContinuation.value != null;
    }

    public String nameString() {
        return "CancellableContinuation";
    }

    public final void releaseClaimedReusableContinuation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        Continuation continuation = this.delegate;
        Throwable th = null;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        if (dispatchedContinuation != null) {
            AtomicRef atomicRef = dispatchedContinuation._reusableCancellableContinuation;
            while (true) {
                Object obj = atomicRef.value;
                Symbol symbol = DispatchedContinuationKt.REUSABLE_CLAIMED;
                if (obj == symbol) {
                    AtomicRef atomicRef2 = dispatchedContinuation._reusableCancellableContinuation;
                    atomicRef2.getClass();
                    if (AtomicRef.FU.compareAndSet(atomicRef2, symbol, this)) {
                        break;
                    }
                } else {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    AtomicRef atomicRef3 = dispatchedContinuation._reusableCancellableContinuation;
                    atomicRef3.getClass();
                    if (!AtomicRef.FU.compareAndSet(atomicRef3, obj, null)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    th = (Throwable) obj;
                }
            }
            if (th == null) {
                return;
            }
            detachChild$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
            cancel(th);
        }
    }

    public final void resume(Function1 function1) {
        CancellableContinuationImpl$$ExternalSyntheticLambda0 cancellableContinuationImpl$$ExternalSyntheticLambda0;
        int i = this.resumeMode;
        if (function1 != null) {
            cancellableContinuationImpl$$ExternalSyntheticLambda0 = new CancellableContinuationImpl$$ExternalSyntheticLambda0();
            cancellableContinuationImpl$$ExternalSyntheticLambda0.f$0 = function1;
            VarHandle.storeStoreFence();
        } else {
            cancellableContinuationImpl$$ExternalSyntheticLambda0 = null;
        }
        resumeImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Unit.INSTANCE, i, cancellableContinuationImpl$$ExternalSyntheticLambda0);
    }

    public final void resumeImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Object obj, int i, Function3 function3) {
        Object obj2;
        Object objResumedState;
        AtomicRef atomicRef;
        AtomicRef atomicRef2 = this._state;
        do {
            obj2 = atomicRef2.value;
            if (!(obj2 instanceof NotCompleted)) {
                if (obj2 instanceof CancelledContinuation) {
                    CancelledContinuation cancelledContinuation = (CancelledContinuation) obj2;
                    if (cancelledContinuation._resumed.compareAndSet()) {
                        if (function3 != null) {
                            callOnCancellation(function3, cancelledContinuation.cause, obj);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            objResumedState = resumedState((NotCompleted) obj2, obj, i, function3);
            atomicRef = this._state;
            atomicRef.getClass();
        } while (!AtomicRef.FU.compareAndSet(atomicRef, obj2, objResumedState));
        detachChildIfNonReusable();
        dispatchResume(i);
    }

    public final void resumeUndispatched(CoroutineDispatcher coroutineDispatcher) {
        Continuation continuation = this.delegate;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        resumeImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Unit.INSTANCE, (dispatchedContinuation != null ? dispatchedContinuation.dispatcher : null) == coroutineDispatcher ? 4 : this.resumeMode, null);
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thM2649exceptionOrNullimpl = Result.m2649exceptionOrNullimpl(obj);
        if (thM2649exceptionOrNullimpl != null) {
            obj = new CompletedExceptionally(thM2649exceptionOrNullimpl, false);
        }
        resumeImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(obj, this.resumeMode, null);
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final Object takeState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        return this._state.value;
    }

    public final String toString() {
        String strNameString = nameString();
        String debugString = DebugStringsKt.toDebugString(this.delegate);
        Object obj = this._state.value;
        String str = obj instanceof NotCompleted ? "Active" : obj instanceof CancelledContinuation ? "Cancelled" : "Completed";
        String hexAddress = DebugStringsKt.getHexAddress(this);
        StringBuilder sb = new StringBuilder();
        sb.append(strNameString);
        sb.append("(");
        sb.append(debugString);
        sb.append("){");
        sb.append(str);
        return MediaType$$ExternalSyntheticOutline0.m(sb, "}@", hexAddress);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final Symbol tryResume(Object obj, Function3 function3) {
        return tryResumeImpl(obj, function3);
    }

    public final Symbol tryResumeImpl(Object obj, Function3 function3) {
        Object obj2;
        Object objResumedState;
        AtomicRef atomicRef;
        Symbol symbol = CancellableContinuationImplKt.RESUME_TOKEN;
        AtomicRef atomicRef2 = this._state;
        do {
            obj2 = atomicRef2.value;
            if (!(obj2 instanceof NotCompleted)) {
                return null;
            }
            objResumedState = resumedState((NotCompleted) obj2, obj, this.resumeMode, function3);
            atomicRef = this._state;
            atomicRef.getClass();
        } while (!AtomicRef.FU.compareAndSet(atomicRef, obj2, objResumedState));
        detachChildIfNonReusable();
        return symbol;
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final void resume(Object obj, Function3 function3) {
        resumeImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(obj, this.resumeMode, function3);
    }

    public final void invokeOnCancellation(Function1 function1) {
        CancelHandler.UserSupplied userSupplied = new CancelHandler.UserSupplied();
        userSupplied.handler = function1;
        VarHandle.storeStoreFence();
        invokeOnCancellationImpl(userSupplied);
    }
}
