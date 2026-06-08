package kotlinx.coroutines;

import java.lang.invoke.VarHandle;
import java.util.concurrent.locks.LockSupport;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor$Key;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.coroutines.internal.DispatchedContinuationKt;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BuildersKt {
    public static final DeferredCoroutine async(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2) {
        DeferredCoroutine deferredCoroutine;
        CoroutineContext coroutineContextNewCoroutineContext = CoroutineContextKt.newCoroutineContext(coroutineScope, coroutineContext);
        coroutineStart.getClass();
        if (coroutineStart == CoroutineStart.LAZY) {
            LazyDeferredCoroutine lazyDeferredCoroutine = new LazyDeferredCoroutine(coroutineContextNewCoroutineContext, false);
            lazyDeferredCoroutine.continuation = IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted(lazyDeferredCoroutine, lazyDeferredCoroutine, function2);
            VarHandle.storeStoreFence();
            deferredCoroutine = lazyDeferredCoroutine;
        } else {
            deferredCoroutine = new DeferredCoroutine(coroutineContextNewCoroutineContext, true);
        }
        deferredCoroutine.start(coroutineStart, deferredCoroutine, function2);
        return deferredCoroutine;
    }

    public static final StandaloneCoroutine launch(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2) {
        StandaloneCoroutine standaloneCoroutine;
        CoroutineContext coroutineContextNewCoroutineContext = CoroutineContextKt.newCoroutineContext(coroutineScope, coroutineContext);
        coroutineStart.getClass();
        if (coroutineStart == CoroutineStart.LAZY) {
            LazyStandaloneCoroutine lazyStandaloneCoroutine = new LazyStandaloneCoroutine(coroutineContextNewCoroutineContext, false);
            lazyStandaloneCoroutine.continuation = IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted(lazyStandaloneCoroutine, lazyStandaloneCoroutine, function2);
            VarHandle.storeStoreFence();
            standaloneCoroutine = lazyStandaloneCoroutine;
        } else {
            standaloneCoroutine = new StandaloneCoroutine(coroutineContextNewCoroutineContext, true);
        }
        standaloneCoroutine.start(coroutineStart, standaloneCoroutine, function2);
        return standaloneCoroutine;
    }

    public static /* synthetic */ StandaloneCoroutine launch$default(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return launch(coroutineScope, coroutineContext, coroutineStart, function2);
    }

    public static final Object runBlocking(CoroutineContext coroutineContext, Function2 function2) throws Throwable {
        EventLoopImplBase eventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host;
        CoroutineContext coroutineContextFoldCopies;
        Thread threadCurrentThread = Thread.currentThread();
        CoroutineContext.Key key = ContinuationInterceptor$Key.$$INSTANCE;
        CoroutineDispatcher coroutineDispatcher = (CoroutineDispatcher) coroutineContext.get(key);
        if (coroutineDispatcher == null) {
            eventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = ThreadLocalEventLoop.getEventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
            coroutineContextFoldCopies = CoroutineContextKt.foldCopies(EmptyCoroutineContext.INSTANCE, coroutineContext.plus(eventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host), true);
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            if (coroutineContextFoldCopies != defaultScheduler && coroutineContextFoldCopies.get(key) == null) {
                coroutineContextFoldCopies = coroutineContextFoldCopies.plus(defaultScheduler);
            }
        } else {
            if (coroutineDispatcher instanceof EventLoopImplBase) {
            }
            eventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = (EventLoopImplBase) ThreadLocalEventLoop.ref.get();
            coroutineContextFoldCopies = CoroutineContextKt.foldCopies(EmptyCoroutineContext.INSTANCE, coroutineContext, true);
            DefaultScheduler defaultScheduler2 = Dispatchers.Default;
            if (coroutineContextFoldCopies != defaultScheduler2 && coroutineContextFoldCopies.get(key) == null) {
                coroutineContextFoldCopies = coroutineContextFoldCopies.plus(defaultScheduler2);
            }
        }
        threadCurrentThread.getClass();
        BlockingCoroutine blockingCoroutine = new BlockingCoroutine(coroutineContextFoldCopies, true);
        blockingCoroutine.blockedThread = threadCurrentThread;
        blockingCoroutine.eventLoop = eventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host;
        VarHandle.storeStoreFence();
        blockingCoroutine.start(CoroutineStart.DEFAULT, blockingCoroutine, function2);
        if (eventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host != null) {
            int i = EventLoopImplBase.$r8$clinit;
            eventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host.incrementUseCount(false);
        }
        while (!Thread.interrupted()) {
            try {
                EventLoopImplBase eventLoopImplBase = blockingCoroutine.eventLoop;
                long jProcessNextEvent = eventLoopImplBase != null ? eventLoopImplBase.processNextEvent() : Long.MAX_VALUE;
                if (blockingCoroutine.isCompleted()) {
                    EventLoopImplBase eventLoopImplBase2 = blockingCoroutine.eventLoop;
                    if (eventLoopImplBase2 != null) {
                        int i2 = EventLoopImplBase.$r8$clinit;
                        eventLoopImplBase2.decrementUseCount(false);
                    }
                    Object objUnboxState = JobSupportKt.unboxState(blockingCoroutine._state.value);
                    CompletedExceptionally completedExceptionally = objUnboxState instanceof CompletedExceptionally ? (CompletedExceptionally) objUnboxState : null;
                    if (completedExceptionally == null) {
                        return objUnboxState;
                    }
                    throw completedExceptionally.cause;
                }
                LockSupport.parkNanos(blockingCoroutine, jProcessNextEvent);
            } catch (Throwable th) {
                EventLoopImplBase eventLoopImplBase3 = blockingCoroutine.eventLoop;
                if (eventLoopImplBase3 != null) {
                    int i3 = EventLoopImplBase.$r8$clinit;
                    eventLoopImplBase3.decrementUseCount(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        blockingCoroutine.cancelImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(interruptedException);
        throw interruptedException;
    }

    public static final Object withContext(CoroutineContext coroutineContext, Function2 function2, Continuation continuation) throws Throwable {
        Object objUnboxState;
        CoroutineContext context = continuation.getContext();
        CoroutineContext coroutineContextPlus = !((Boolean) coroutineContext.fold(Boolean.FALSE, new CoroutineContextKt$$ExternalSyntheticLambda0(0))).booleanValue() ? context.plus(coroutineContext) : CoroutineContextKt.foldCopies(context, coroutineContext, false);
        JobKt.ensureActive(coroutineContextPlus);
        if (coroutineContextPlus == context) {
            ScopeCoroutine scopeCoroutine = new ScopeCoroutine(continuation, coroutineContextPlus);
            objUnboxState = UndispatchedKt.startUndispatchedOrReturn(scopeCoroutine, scopeCoroutine, function2);
        } else {
            ContinuationInterceptor$Key continuationInterceptor$Key = ContinuationInterceptor$Key.$$INSTANCE;
            if (Intrinsics.areEqual(coroutineContextPlus.get(continuationInterceptor$Key), context.get(continuationInterceptor$Key))) {
                UndispatchedMarker undispatchedMarker = UndispatchedMarker.INSTANCE;
                UndispatchedCoroutine undispatchedCoroutine = new UndispatchedCoroutine(continuation, coroutineContextPlus.get(undispatchedMarker) == null ? coroutineContextPlus.plus(undispatchedMarker) : coroutineContextPlus);
                undispatchedCoroutine.threadStateToRecover = new ThreadLocal();
                if (!(continuation.getContext().get(continuationInterceptor$Key) instanceof CoroutineDispatcher)) {
                    Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(coroutineContextPlus, null);
                    ThreadContextKt.restoreThreadContext(coroutineContextPlus, objUpdateThreadContext);
                    undispatchedCoroutine.saveThreadContext(coroutineContextPlus, objUpdateThreadContext);
                }
                VarHandle.storeStoreFence();
                CoroutineContext coroutineContext2 = undispatchedCoroutine.context;
                Object objUpdateThreadContext2 = ThreadContextKt.updateThreadContext(coroutineContext2, null);
                try {
                    Object objStartUndispatchedOrReturn = UndispatchedKt.startUndispatchedOrReturn(undispatchedCoroutine, undispatchedCoroutine, function2);
                    ThreadContextKt.restoreThreadContext(coroutineContext2, objUpdateThreadContext2);
                    objUnboxState = objStartUndispatchedOrReturn;
                } catch (Throwable th) {
                    ThreadContextKt.restoreThreadContext(coroutineContext2, objUpdateThreadContext2);
                    throw th;
                }
            } else {
                DispatchedCoroutine dispatchedCoroutine = new DispatchedCoroutine(continuation, coroutineContextPlus);
                AtomicInt atomicIntAtomic = AtomicFU.atomic(0);
                dispatchedCoroutine._decision = atomicIntAtomic;
                VarHandle.storeStoreFence();
                try {
                    DispatchedContinuationKt.resumeCancellableWith(Unit.INSTANCE, IntrinsicsKt__IntrinsicsJvmKt.intercepted(IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted(dispatchedCoroutine, dispatchedCoroutine, function2)));
                    while (true) {
                        int i = atomicIntAtomic.value;
                        if (i == 0) {
                            AtomicInt atomicInt = dispatchedCoroutine._decision;
                            atomicInt.getClass();
                            if (AtomicInt.FU.compareAndSet(atomicInt, 0, 1)) {
                                objUnboxState = CoroutineSingletons.COROUTINE_SUSPENDED;
                                break;
                            }
                        } else {
                            if (i != 2) {
                                throw new IllegalStateException("Already suspended");
                            }
                            objUnboxState = JobSupportKt.unboxState(dispatchedCoroutine._state.value);
                            if (objUnboxState instanceof CompletedExceptionally) {
                                throw ((CompletedExceptionally) objUnboxState).cause;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (th instanceof DispatchException) {
                        th = ((DispatchException) th).getCause();
                    }
                    dispatchedCoroutine.resumeWith(ResultKt.createFailure(th));
                    throw th;
                }
            }
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objUnboxState;
    }
}
