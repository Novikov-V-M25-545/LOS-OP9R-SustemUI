package kotlin.coroutines.jvm.internal;

import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor$Key;
import kotlin.coroutines.CoroutineContext;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.DispatchedContinuationKt;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ContinuationImpl extends BaseContinuationImpl {
    private final CoroutineContext _context;
    private transient Continuation intercepted;

    public ContinuationImpl(Continuation continuation, CoroutineContext coroutineContext) {
        super(continuation);
        this._context = coroutineContext;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        CoroutineContext coroutineContext = this._context;
        coroutineContext.getClass();
        return coroutineContext;
    }

    public final Continuation intercepted() {
        Continuation continuation;
        Continuation continuation2 = this.intercepted;
        if (continuation2 != null) {
            return continuation2;
        }
        CoroutineDispatcher coroutineDispatcher = (CoroutineDispatcher) getContext().get(ContinuationInterceptor$Key.$$INSTANCE);
        if (coroutineDispatcher != null) {
            DispatchedContinuation dispatchedContinuation = new DispatchedContinuation(-1);
            dispatchedContinuation.dispatcher = coroutineDispatcher;
            dispatchedContinuation.continuation = this;
            dispatchedContinuation._state = DispatchedContinuationKt.UNDEFINED;
            dispatchedContinuation.countOrElement = ThreadContextKt.threadContextElements(getContext());
            dispatchedContinuation._reusableCancellableContinuation = AtomicFU.atomic((Object) null);
            VarHandle.storeStoreFence();
            continuation = dispatchedContinuation;
        } else {
            continuation = this;
        }
        this.intercepted = continuation;
        return continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public void releaseIntercepted() {
        Continuation continuation = this.intercepted;
        if (continuation != null && continuation != this) {
            CoroutineContext.Element element = getContext().get(ContinuationInterceptor$Key.$$INSTANCE);
            element.getClass();
            DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
            while (dispatchedContinuation._reusableCancellableContinuation.value == DispatchedContinuationKt.REUSABLE_CLAIMED) {
            }
            Object obj = dispatchedContinuation._reusableCancellableContinuation.value;
            CancellableContinuationImpl cancellableContinuationImpl = obj instanceof CancellableContinuationImpl ? (CancellableContinuationImpl) obj : null;
            if (cancellableContinuationImpl != null) {
                cancellableContinuationImpl.detachChild$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
            }
        }
        this.intercepted = CompletedContinuation.INSTANCE;
    }

    public ContinuationImpl(Continuation continuation) {
        this(continuation, continuation != null ? continuation.getContext() : null);
    }
}
